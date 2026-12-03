package com.documind.enterprise.dto.db;

import com.documind.enterprise.domain.AuditOutcome;
import com.documind.enterprise.domain.Department;
import com.documind.enterprise.domain.UserRole;

import java.time.Instant;
import java.util.Map;

/**
 * Projection DTO for audit history and CSV export.
 */
public record AuditLogDto(
        String eventId,
        Instant timestamp,
        String actorId,
        UserRole actorRole,
        Department department,
        String action,
        String targetEntity,
        String targetId,
        AuditOutcome outcome,
        String requestId,
        Map<String, String> safeMetadata
) {
}
