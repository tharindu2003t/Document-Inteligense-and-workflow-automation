package com.documind.enterprise.ingestion;

import com.documind.enterprise.domain.Department;
import com.documind.enterprise.domain.DocumentStatus;
import com.documind.enterprise.domain.SupportedLanguage;

/**
 * Shared ingestion result contract returned after deduplication, OCR, and gatekeeper evaluation.
 */
public record DocumentIngestionResult(
        String documentId,
        String documentCode,
        String fileHash,
        DocumentStatus status,
        Department assignedDepartment,
        SupportedLanguage detectedLanguage,
        double ocrConfidence
) {
}
