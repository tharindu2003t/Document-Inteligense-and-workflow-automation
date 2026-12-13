package com.documind.intake;

import com.documind.document.*;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.*;
import jakarta.persistence.criteria.Predicate;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

/** Give the frontend one API for intake, searching and human decisions. */
@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class IntakeAndDocumentController {
    private final DocumentIntakeService service;
    private final DocumentRepository documents;
    private final AttachmentGuardService guard;

    /** Accept a local file in the same format as a mail attachment. */
    @PostMapping(value="/intake/upload", consumes=MediaType.MULTIPART_FORM_DATA_VALUE)
    @ResponseStatus(HttpStatus.CREATED)
    public DocumentRecord upload(@RequestParam MultipartFile file, @RequestParam String departmentCode,
            @RequestParam @NotBlank @Email String senderEmail, @RequestParam String subject) throws IOException {
        // 1. Pass the original bytes and mail details to the shared pipeline.
        return service.intake(departmentCode, senderEmail, subject, file.getOriginalFilename(),
                file.getContentType(), file.getBytes());
    }

    /** Combine all selected filters so reviewers can narrow their queue. */
    @GetMapping("/documents")
    public List<DocumentRecord> list(@RequestParam(required=false) String departmentCode,
            @RequestParam(required=false) String categoryName, @RequestParam(required=false) ClassificationSign sign,
            @RequestParam(required=false) DocumentStatus status) {
        // 1. Add a database condition only when the caller supplied that filter.
        return documents.findAll((root, query, cb) -> {
            List<Predicate> filters = new ArrayList<>();
            if (departmentCode != null) filters.add(cb.equal(root.get("departmentCode"), departmentCode));
            if (categoryName != null) filters.add(cb.equal(root.get("categoryName"), categoryName));
            if (sign != null) filters.add(cb.equal(root.get("sign"), sign));
            if (status != null) filters.add(cb.equal(root.get("status"), status));
            // 2. Require all selected conditions to match.
            return cb.and(filters.toArray(Predicate[]::new));
        });
    }

    /** Show extracted text and fields for one record. */
    @GetMapping("/documents/{id}")
    public DocumentRecord details(@PathVariable Long id) {
        // 1. Find the record or return 404.
        return service.get(id);
    }

    /** Download the original as a file so the browser does not run its contents. */
    @GetMapping("/documents/{id}/attachment")
    public ResponseEntity<byte[]> attachment(@PathVariable Long id) throws IOException {
        // 1. Reject quarantined files before opening the storage path.
        DocumentRecord doc = service.accessible(id);
        // 2. Encode the download name and verify the bytes.
        String header = ContentDisposition.attachment().filename(doc.getOriginalFileName(), StandardCharsets.UTF_8)
                .build().toString();
        return ResponseEntity.ok().contentType(MediaType.APPLICATION_OCTET_STREAM)
                .header(HttpHeaders.CONTENT_DISPOSITION, header).body(guard.read(doc));
    }

    /** Save a reviewer's decision and any corrections. */
    @PatchMapping("/documents/{id}/review")
    public DocumentRecord review(@PathVariable Long id, @Valid @RequestBody DocumentIntakeService.Review request)
            throws IOException {
        // 1. Send the validated decision to the service.
        return service.review(id, request);
    }
}
