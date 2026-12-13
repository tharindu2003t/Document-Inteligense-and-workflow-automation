package com.documind.intake;

import com.documind.document.*;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.*;
import org.springframework.data.domain.*;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.*;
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
    private final MongoTemplate mongo;
    private final AttachmentGuardService guard;

    /** Accept a local file in the same format as a mail attachment. */
    @PostMapping(value="/intake/upload", consumes=MediaType.MULTIPART_FORM_DATA_VALUE)
    @ResponseStatus(HttpStatus.CREATED)
    public DocumentResponseDto upload(@RequestParam MultipartFile file, @RequestParam String departmentCode,
            @RequestParam @NotBlank @Email String senderEmail, @RequestParam String subject) throws IOException {
        // 1. Pass the original bytes and mail details to the shared pipeline.
        return DocumentResponseDto.from(service.intake(departmentCode, senderEmail, subject, file.getOriginalFilename(),
                file.getContentType(), file.getBytes()));
    }

    /** Combine all selected filters so reviewers can narrow their queue. */
    @GetMapping("/documents")
    public List<DocumentResponseDto> list(@RequestParam(required=false) String departmentCode,
            @RequestParam(required=false) String categoryName, @RequestParam(required=false) ClassificationSign sign,
            @RequestParam(required=false) DocumentStatus status) {
        // 1. Add a database condition only when the caller supplied that filter.
        Query query = filters(departmentCode, sign);
        if (categoryName != null) query.addCriteria(Criteria.where("categoryName").is(categoryName));
        if (status != null) query.addCriteria(Criteria.where("status").is(status));
        // 2. Map the results to public fields only.
        return mongo.find(query, DocumentRecord.class).stream().map(DocumentResponseDto::from).toList();
    }

    /** Read just the requested page from MongoDB. */
    @GetMapping("/documents/paged")
    public Page<DocumentResponseDto> paged(Pageable pageable, @RequestParam(required=false) String departmentCode,
                                            @RequestParam(required=false) ClassificationSign sign) {
        // 1. Count matching records before applying the page limit.
        Query query = filters(departmentCode, sign);
        long total = mongo.count(query, DocumentRecord.class);
        // 2. Apply the requested sort and use the ID to break ties.
        query.with(pageable);
        if (pageable.getSort().getOrderFor("id") == null) query.with(Sort.by("id"));
        var items = mongo.find(query, DocumentRecord.class).stream().map(DocumentResponseDto::from).toList();
        return new PageImpl<>(items, pageable, total);
    }

    /** Use identical department and colour filters for both document lists. */
    private Query filters(String departmentCode, ClassificationSign sign) {
        // 1. Add only the supplied values.
        Query query = new Query();
        if (departmentCode != null) query.addCriteria(Criteria.where("departmentCode").is(departmentCode));
        if (sign != null) query.addCriteria(Criteria.where("sign").is(sign));
        return query;
    }

    /** Delete an unapproved document and keep its audit history. */
    @DeleteMapping("/documents/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable String id) {
        // 1. Check the approval status in the service.
        service.delete(id);
    }

    /** Show extracted text and fields for one record. */
    @GetMapping("/documents/{id}")
    public DocumentResponseDto details(@PathVariable String id) {
        // 1. Find the record or return 404.
        return DocumentResponseDto.from(service.get(id));
    }

    /** Download the original as a file so the browser does not run its contents. */
    @GetMapping("/documents/{id}/attachment")
    public ResponseEntity<byte[]> attachment(@PathVariable String id) throws IOException {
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
    public DocumentResponseDto review(@PathVariable String id, @Valid @RequestBody DocumentIntakeService.Review request)
            throws IOException {
        // 1. Send the validated decision to the service.
        return DocumentResponseDto.from(service.review(id, request));
    }
}
