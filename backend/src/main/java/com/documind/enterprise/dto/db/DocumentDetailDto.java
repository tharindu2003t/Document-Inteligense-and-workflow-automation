package com.documind.enterprise.dto.db;

import com.documind.enterprise.domain.ApprovalDecision;
import com.documind.enterprise.domain.ApprovalTier;
import com.documind.enterprise.domain.Department;
import com.documind.enterprise.domain.DocumentCategory;
import com.documind.enterprise.domain.DocumentStatus;
import com.documind.enterprise.domain.IntakeChannel;
import com.documind.enterprise.domain.SupportedLanguage;
import com.documind.enterprise.dto.common.OcrBoundingBox;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import java.util.Map;

/**
 * Detailed document projection for Dual-Pane Verification Studio & Slide-Over Inspector.
 */
public record DocumentDetailDto(
        String id,
        String documentCode,
        String originalFilename,
        String mimeType,
        long fileSizeBytes,
        String fileHash,
        IntakeChannel channel,
        Department department,
        DocumentCategory category,
        DocumentStatus status,
        SupportedLanguage detectedLanguage,
        Double ocrConfidence,
        String displaySummary,
        boolean fieldsVerified,
        String verifiedBy,
        Instant verifiedAt,
        Map<String, ExtractedFieldDto> extractedFields,
        ApprovalTier approvalTier,
        BigDecimal totalAmount,
        List<String> approvalStages,
        int currentStageIndex,
        List<ApprovalDecisionDto> decisions,
        String uploadedBy,
        Instant createdAt,
        Instant updatedAt
) {
    public record ExtractedFieldDto(
            String label,
            String originalValue,
            String verifiedValue,
            Double confidence,
            OcrBoundingBox boundingBox
    ) {
    }

    public record ApprovalDecisionDto(
            String stageName,
            ApprovalDecision decision,
            String actorId,
            String comment,
            Instant decidedAt
    ) {
    }
}
