package com.documind.enterprise.dto.db;

import com.documind.enterprise.domain.Department;
import com.documind.enterprise.domain.IntakeChannel;
import com.documind.enterprise.domain.SupportedLanguage;
import com.documind.enterprise.domain.WorkflowStatus;

import java.time.Instant;
import java.util.List;

/**
 * Projection DTO for cross-department workflow logs.
 */
public record WorkflowLogDto(
        String id,
        String wfCode,
        String documentId,
        String documentCode,
        String documentTitle,
        SupportedLanguage language,
        IntakeChannel sourceChannel,
        Department fromDepartment,
        Department toDepartment,
        String summary,
        WorkflowStatus status,
        List<WorkflowStepDto> steps,
        Instant updatedAt
) {
    public record WorkflowStepDto(
            String title,
            String description,
            String state,
            Instant completedAt
    ) {
    }
}
