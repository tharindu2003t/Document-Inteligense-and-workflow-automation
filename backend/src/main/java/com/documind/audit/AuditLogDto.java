package com.documind.audit;

import java.time.Instant;

/** Expose only the audit log fields used by the frontend. */
public record AuditLogDto(
        String id, String trackingId, String departmentCode,
        String actorEmail, String actorRole, String action,
        String details, Instant createdAt) {
    /** Copy public values so new database fields stay private by default. */
    public static AuditLogDto from(AuditLog source) {
        // 1. Build an independent response for this request.
        return new AuditLogDto(
                source.getId(), source.getTrackingId(), source.getDepartmentCode(),
                source.getActorEmail(), source.getActorRole(), source.getAction(),
                source.getDetails(), source.getCreatedAt());
    }
}
