package com.documind.enterprise.repository;

import com.documind.enterprise.domain.Department;
import com.documind.enterprise.domain.WorkflowStatus;
import com.documind.enterprise.model.WorkflowLogEntity;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Slice;
import org.springframework.data.repository.Repository;

import java.time.Instant;
import java.util.Optional;

/**
 * Data-access contract for the {@code workflow_logs} collection (T-003B).
 *
 * <p>Multi-result queries return {@link Slice} (no count query) because logs grow continuously.
 * A document may have several workflow logs; no one-to-one invariant is assumed.
 * Workflow execution, retries and transitions are not implemented here.
 */
public interface WorkflowLogRepository extends Repository<WorkflowLogEntity, String> {

    <S extends WorkflowLogEntity> S save(S workflowLog);

    Optional<WorkflowLogEntity> findById(String id);

    /** Public business identifier (unique index declared, not yet created). */
    Optional<WorkflowLogEntity> findByWfCode(String wfCode);

    boolean existsByWfCode(String wfCode);

    /** Uses idx_wf_doc_updated (documentId, updatedAt desc). */
    Slice<WorkflowLogEntity> findByDocumentId(String documentId, Pageable pageable);

    /** Uses idx_wf_status_updated (status, updatedAt desc). */
    Slice<WorkflowLogEntity> findByStatus(WorkflowStatus status, Pageable pageable);

    /** Department inbox: handoffs targeting a department in a given status. Index proposed for T-003C. */
    Slice<WorkflowLogEntity> findByToDepartmentAndStatus(Department toDepartment, WorkflowStatus status,
                                                         Pageable pageable);

    /** Range semantics: {@code fromInclusive <= updatedAt < toExclusive}. */
    Slice<WorkflowLogEntity> findByStatusAndUpdatedAtGreaterThanEqualAndUpdatedAtLessThan(
            WorkflowStatus status, Instant fromInclusive, Instant toExclusive, Pageable pageable);
}
