package com.documind.enterprise.repository;

import com.documind.enterprise.domain.Department;
import com.documind.enterprise.domain.DocumentCategory;
import com.documind.enterprise.domain.DocumentStatus;
import com.documind.enterprise.domain.SupportedLanguage;
import com.documind.enterprise.model.DocumentEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.repository.Repository;

import java.time.Instant;
import java.util.Optional;

/**
 * Data-access contract for the {@code documents} collection (T-003B).
 *
 * <p>Every multi-result query is paged; build {@link Pageable} via
 * {@link com.documind.enterprise.repository.query.SafePageRequest}. A successful lookup does NOT
 * authorise access to the returned document; service-layer role and department checks remain mandatory.
 * No delete operations are exposed. Not active while the Mongo auto-configuration exclusions remain.
 */
public interface DocumentRepository extends Repository<DocumentEntity, String> {

    <S extends DocumentEntity> S save(S document);

    Optional<DocumentEntity> findById(String id);

    /** Public business identifier (unique index declared, not yet created). */
    Optional<DocumentEntity> findByDocumentCode(String documentCode);

    /**
     * Duplicate-detection lookup by lowercase SHA-256 hex digest. An existence check does not prevent
     * concurrent duplicate ingestion; a unique index plus DuplicateKeyException handling is required (T-003C).
     */
    Optional<DocumentEntity> findByFileHash(String fileHash);

    boolean existsByDocumentCode(String documentCode);

    boolean existsByFileHash(String fileHash);

    Page<DocumentEntity> findByDepartment(Department department, Pageable pageable);

    Page<DocumentEntity> findByDepartmentAndStatus(Department department, DocumentStatus status, Pageable pageable);

    Page<DocumentEntity> findByDepartmentAndDetectedLanguage(Department department, SupportedLanguage language,
                                                             Pageable pageable);

    Page<DocumentEntity> findByDepartmentAndCategory(Department department, DocumentCategory category,
                                                     Pageable pageable);

    /** Range semantics: {@code fromInclusive <= createdAt < toExclusive} (UTC instants). */
    Page<DocumentEntity> findByDepartmentAndCreatedAtGreaterThanEqualAndCreatedAtLessThan(
            Department department, Instant fromInclusive, Instant toExclusive, Pageable pageable);

    /** Cross-department by status; used only by {@link #findManualTriageQueue}. */
    Page<DocumentEntity> findByStatus(DocumentStatus status, Pageable pageable);

    /**
     * Documents awaiting authorized manual triage (EDL-003): status {@code NEEDS_ROUTING}.
     * Processing failures ({@code PROCESSING_FAILED}) and rejections ({@code REJECTED},
     * {@code AUTO_REJECTED}) are deliberately excluded. No confidence threshold is applied here.
     * Reviewer authorization is a future service responsibility.
     */
    default Page<DocumentEntity> findManualTriageQueue(Pageable pageable) {
        return findByStatus(DocumentStatus.NEEDS_ROUTING, pageable);
    }
}
