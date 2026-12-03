package com.documind.enterprise.dto.db;

import com.documind.enterprise.domain.ApprovalTier;
import com.documind.enterprise.domain.Department;
import com.documind.enterprise.domain.DocumentCategory;
import com.documind.enterprise.domain.DocumentStatus;
import com.documind.enterprise.domain.IntakeChannel;
import com.documind.enterprise.domain.SupportedLanguage;

import java.time.Instant;
import java.util.List;

/**
 * Document summary DTO for department queues, records search, inspector, and CSV export.
 * Omits internal filesystem storageRef.
 */
public record DocumentSummaryDto(
        String id,
        String documentCode,
        String originalFilename,
        String fileHash,
        IntakeChannel channel,
        Department department,
        DocumentCategory category,
        DocumentStatus status,
        SupportedLanguage detectedLanguage,
        Double ocrConfidence,
        String displaySummary,
        ApprovalTier approvalTier,
        List<String> approvalStages,
        int currentStageIndex,
        String uploadedBy,
        Instant createdAt,
        Instant updatedAt
) {
}
