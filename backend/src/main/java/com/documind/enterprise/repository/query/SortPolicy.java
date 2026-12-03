package com.documind.enterprise.repository.query;

import org.springframework.data.domain.Sort;

import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/**
 * Allowlist of sortable entity properties for one collection.
 *
 * <p>External callers never supply raw property paths: {@link #resolve} accepts only fields in the
 * allowlist and always appends the {@code id} property as a deterministic tie-breaker so that
 * pagination order is stable.
 */
public final class SortPolicy {

    /** Stable tie-breaker property present on every approved entity. */
    public static final String TIE_BREAKER = "id";

    public static final SortPolicy DOCUMENT = new SortPolicy("documents",
            List.of("documentCode", "createdAt", "updatedAt", "status", "originalFilename"),
            "createdAt", Sort.Direction.DESC);

    public static final SortPolicy WORKFLOW_LOG = new SortPolicy("workflow_logs",
            List.of("createdAt", "updatedAt", "status"),
            "updatedAt", Sort.Direction.DESC);

    public static final SortPolicy AUDIT_LOG = new SortPolicy("audit_logs",
            List.of("timestamp", "eventId"),
            "timestamp", Sort.Direction.DESC);

    public static final SortPolicy USER = new SortPolicy("users",
            List.of("staffId", "createdAt"),
            "staffId", Sort.Direction.ASC);

    private final String collection;
    private final Set<String> allowedFields;
    private final String defaultField;
    private final Sort.Direction defaultDirection;

    private SortPolicy(String collection, List<String> allowedFields, String defaultField,
                       Sort.Direction defaultDirection) {
        this.collection = collection;
        this.allowedFields = Set.copyOf(new LinkedHashSet<>(allowedFields));
        this.defaultField = defaultField;
        this.defaultDirection = defaultDirection;
    }

    public String collection() {
        return collection;
    }

    public Set<String> allowedFields() {
        return allowedFields;
    }

    /**
     * Resolves a caller-supplied sort request into a safe {@link Sort}.
     *
     * @param field     requested property, or {@code null} for the policy default
     * @param direction requested direction, or {@code null} for the policy default
     * @throws IllegalArgumentException when {@code field} is not in the allowlist
     */
    public Sort resolve(String field, Sort.Direction direction) {
        String effectiveField = defaultField;
        if (field != null) {
            if (!allowedFields.contains(field)) {
                throw new IllegalArgumentException("Unsupported sort field for " + collection);
            }
            effectiveField = field;
        }
        Sort.Direction effectiveDirection = direction != null ? direction : defaultDirection;
        Sort primary = Sort.by(effectiveDirection, effectiveField);
        return TIE_BREAKER.equals(effectiveField) ? primary : primary.and(Sort.by(effectiveDirection, TIE_BREAKER));
    }
}
