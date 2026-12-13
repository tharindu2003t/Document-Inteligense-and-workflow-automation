package com.documind.document;

import java.time.Instant;

/** Expose only the document record fields used by the frontend. */
public record DocumentResponseDto(
        String id, String trackingId, String departmentCode,
        String categoryName, ClassificationSign sign, double confidence,
        DocumentStatus status, String senderEmail, String subject,
        String originalFileName, String mimeType, long fileSize,
        String sha256Hash, String extractedText, String extractedFieldsJson,
        String remarks, Instant createdAt, Instant updatedAt) {
    /** Copy public values so new database fields stay private by default. */
    public static DocumentResponseDto from(DocumentRecord source) {
        // 1. Build an independent response for this request.
        return new DocumentResponseDto(
                source.getId(), source.getTrackingId(), source.getDepartmentCode(),
                source.getCategoryName(), source.getSign(), source.getConfidence(),
                source.getStatus(), source.getSenderEmail(), source.getSubject(),
                source.getOriginalFileName(), source.getMimeType(), source.getFileSize(),
                source.getSha256Hash(), source.getExtractedText(), source.getExtractedFieldsJson(),
                source.getRemarks(), source.getCreatedAt(), source.getUpdatedAt());
    }
}
