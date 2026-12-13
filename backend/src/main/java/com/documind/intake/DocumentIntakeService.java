package com.documind.intake;

import com.documind.common.*;
import com.documind.document.*;
import com.documind.audit.AuditService;
import com.documind.notification.NotificationService;
import static com.documind.notification.NotificationStage.*;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import jakarta.validation.constraints.*;
import java.io.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import static org.springframework.http.HttpStatus.*;

/** Run the same checks for uploads and mail so both sources follow the same rules. */
@Service
@RequiredArgsConstructor
public class DocumentIntakeService {
    private final DepartmentRepository departments;
    private final CategoryRepository categories;
    private final DocumentRepository documents;
    private final AttachmentGuardService guard;
    private final PureJavaOcrService ocr;
    private final SmileClassifierService classifier;
    private final ObjectMapper mapper;
    private final TrackingNumbers tracking;
    private final AuditService audit;
    private final NotificationService notifications;

    /** Refuse unknown or inactive departments before saving any bytes. */
    private Department department(String code) {
        // 1. Require an active destination.
        return departments.findByCode(code).filter(Department::isActive)
                .orElseThrow(() -> new ResponseStatusException(BAD_REQUEST, "Invalid department"));
    }

    /** Keep the original and classify only attachments that pass the guard. */
    @Transactional(rollbackFor = IOException.class)
    public DocumentRecord intake(String code, String sender, String subject, String name,
                                 String mime, byte[] bytes) throws IOException {
        // 1. Check the metadata and strip any directory sent with the filename.
        Department dept = department(code);
        if (name == null || bytes.length == 0 || bytes.length > AttachmentGuardService.LIMIT
                || sender == null || sender.length() > 255 || subject == null || subject.length() > 1000) {
            throw new ResponseStatusException(BAD_REQUEST, "Invalid attachment or mail details");
        }
        name = name.substring(1 + Math.max(name.lastIndexOf('/'), name.lastIndexOf('\\')));
        if (name.isBlank() || name.length() > 255 || name.chars().anyMatch(Character::isISOControl)) {
            throw new ResponseStatusException(BAD_REQUEST, "Invalid filename");
        }
        DocumentRecord doc = new DocumentRecord();
        doc.setDepartmentCode(code);
        doc.setSenderEmail(sender);
        doc.setSubject(subject);
        doc.setOriginalFileName(name);
        doc.setMimeType(mime == null || mime.length() > 255 ? "application/octet-stream" : mime);
        doc.setFileSize(bytes.length);
        // 2. Record the fingerprint and isolate dangerous files before extraction.
        boolean blocked = guard.blocked(name);
        guard.save(doc, bytes);
        if (blocked) {
            doc.setStatus(DocumentStatus.QUARANTINED);
            doc.setSign(ClassificationSign.RED);
            doc.setCategoryName("General");
            doc.setExtractedFieldsJson("{}");
        } else {
            // 3. Only route to categories that still exist and are enabled.
            doc.setStatus(DocumentStatus.PENDING);
            doc.setExtractedText(ocr.extract(guard.extension(name), bytes));
            classifier.classify(doc);
            if (categories.findByDepartmentCodeAndNameIgnoreCase(dept.getCode(), doc.getCategoryName())
                    .filter(Category::isActive).isEmpty()) {
                doc.setCategoryName("General");
                doc.setSign(ClassificationSign.AMBER);
                doc.setConfidence(0);
            }
        }
        // 4. Save first so every related row has the same tracking number.
        doc.setTrackingId(tracking.next());
        documents.insert(doc);
        audit.recordEvent(doc, blocked ? "DOCUMENT_QUARANTINED" : "DOCUMENT_INGESTED",
                blocked ? "Blocked attachment extension" : "Filed in " + doc.getCategoryName());
        // 5. Acknowledge only documents accepted for review.
        if (!blocked) {
            notifications.queue(doc.getTrackingId(), code, sender, STAGE_1_INTAKE_ACK,
                    "Document received " + doc.getTrackingId(),
                    "We received your document for review. Your tracking number is " + doc.getTrackingId() + ".");
        }
        return doc;
    }

    /** Use a clear error when a document no longer exists. */
    public DocumentRecord get(String id) {
        // 1. Look up the record once.
        return documents.findById(id).orElseThrow(() -> new ResponseStatusException(NOT_FOUND, "Document not found"));
    }

    /** Stop blocked files from being downloaded or approved. */
    public DocumentRecord accessible(String id) {
        // 1. Keep investigation details visible but lock the original.
        DocumentRecord doc = get(id);
        if (doc.getStatus() == DocumentStatus.QUARANTINED) {
            throw new ResponseStatusException(FORBIDDEN, "Attachment quarantined");
        }
        return doc;
    }

    /** Require a reason for each decision and accept optional field corrections. */
    public record Review(@NotNull DocumentStatus status, @NotBlank @Size(max=4000) String remarks,
                         String categoryName, ObjectNode extractedFields) {}

    /** Apply a review in one transaction so a failed validation cannot leave partial edits. */
    @Transactional(rollbackFor = IOException.class)
    public DocumentRecord review(String id, Review request) throws IOException {
        // 1. Accept a single final decision on a pending document.
        DocumentRecord doc = accessible(id);
        if (doc.getStatus() != DocumentStatus.PENDING) throw new ResponseStatusException(CONFLICT, "Already reviewed");
        if (request.status() != DocumentStatus.APPROVED && request.status() != DocumentStatus.REJECTED) {
            throw new ResponseStatusException(BAD_REQUEST, "Choose APPROVED or REJECTED");
        }
        // 2. A correction must belong to this department.
        if (request.categoryName() != null) {
            Category category = categories.findByDepartmentCodeAndNameIgnoreCase(
                    department(doc.getDepartmentCode()).getCode(), request.categoryName().strip())
                    .filter(Category::isActive)
                    .orElseThrow(() -> new ResponseStatusException(BAD_REQUEST, "Invalid category"));
            if (!category.getName().equals(doc.getCategoryName())) {
                audit.recordEvent(doc, "CATEGORY_REASSIGNED", doc.getCategoryName() + " to " + category.getName());
                doc.setCategoryName(category.getName());
            }
        }
        // 3. Merge corrected values and keep the original classification score.
        if (request.extractedFields() != null) {
            ObjectNode fields = (ObjectNode) mapper.readTree(doc.getExtractedFieldsJson());
            fields.setAll(request.extractedFields());
            doc.setExtractedFieldsJson(fields.toString());
        }
        doc.setRemarks(request.remarks().strip());
        doc.setStatus(request.status());
        // 4. Keep the decision, its reason and the outgoing message together.
        documents.save(doc);
        audit.recordEvent(doc, "DOCUMENT_" + doc.getStatus(), doc.getRemarks());
        notifications.decision(doc);
        return doc;
    }

    /** Remove a document from the queue while retaining its history and original file. */
    @Transactional
    public void delete(String id) {
        // 1. Approved documents are permanent.
        DocumentRecord doc = get(id);
        if (doc.getStatus() == DocumentStatus.APPROVED) {
            throw new ResponseStatusException(CONFLICT, "Approved documents cannot be deleted");
        }
        // 2. The version check prevents deletion after a concurrent approval.
        documents.delete(doc);
        audit.recordEvent(doc, "DOCUMENT_DELETED", "Removed from " + doc.getCategoryName());
    }
}
