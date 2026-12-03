package com.documind.enterprise.repository;

import com.documind.enterprise.model.AuditLogEntity;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Slice;
import org.springframework.data.repository.Repository;

import java.time.Instant;
import java.util.Optional;

/**
 * Data-access contract for the append-oriented {@code audit_logs} collection (T-003B).
 *
 * <p>Deliberately exposes no delete, no findAll and no bulk operations. {@code save} is exposed for
 * future insertion; note that Spring Data {@code save} on an existing id performs an update, so this
 * interface does NOT make records immutable. Immutability needs database permissions, insert-only
 * adapter and retention rules (future work). Reading audit data requires future role/department checks.
 */
public interface AuditLogRepository extends Repository<AuditLogEntity, String> {

    <S extends AuditLogEntity> S save(S auditLog);

    Optional<AuditLogEntity> findById(String id);

    /** Public event identifier (unique index declared, not yet created). */
    Optional<AuditLogEntity> findByEventId(String eventId);

    /**
     * Preferred over a bare targetId lookup because targetId is unique only within a target entity type.
     * Uses idx_audit_target_ts (targetId, timestamp desc) with targetEntity as residual filter.
     */
    Slice<AuditLogEntity> findByTargetEntityAndTargetId(String targetEntity, String targetId, Pageable pageable);

    /** Uses idx_audit_actor_ts (actorId, timestamp desc). */
    Slice<AuditLogEntity> findByActorId(String actorId, Pageable pageable);

    /** Range semantics: {@code fromInclusive <= timestamp < toExclusive}; uses the single-field timestamp index. */
    Slice<AuditLogEntity> findByTimestampGreaterThanEqualAndTimestampLessThan(
            Instant fromInclusive, Instant toExclusive, Pageable pageable);

    Slice<AuditLogEntity> findByActorIdAndTimestampGreaterThanEqualAndTimestampLessThan(
            String actorId, Instant fromInclusive, Instant toExclusive, Pageable pageable);
}
