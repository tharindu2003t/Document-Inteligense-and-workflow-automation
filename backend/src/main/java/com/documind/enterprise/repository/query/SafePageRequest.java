package com.documind.enterprise.repository.query;

import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

/**
 * Builds bounded {@link Pageable} values for repository queries.
 *
 * <p>The numeric limits are internal engineering development defaults recorded for owner review
 * (T-003B); they are not approved production business policy.
 */
public final class SafePageRequest {

    /** Page size used when the caller supplies none. */
    public static final int DEFAULT_PAGE_SIZE = 20;
    /** Largest accepted page size. */
    public static final int MAX_PAGE_SIZE = 100;
    /** Largest accepted zero-based page index (deep-pagination guard). */
    public static final int MAX_PAGE_INDEX = 10_000;

    private SafePageRequest() {
    }

    /**
     * @param policy    sort allowlist of the target collection
     * @param page      zero-based page index, {@code null} means 0
     * @param size      page size, {@code null} means {@link #DEFAULT_PAGE_SIZE}
     * @param sortField requested sort property, {@code null} means the policy default
     * @param direction requested direction, {@code null} means the policy default
     * @throws IllegalArgumentException on negative or excessive page index, non-positive or excessive
     *                                  size, or a sort field outside the allowlist
     */
    public static Pageable of(SortPolicy policy, Integer page, Integer size, String sortField,
                              Sort.Direction direction) {
        int effectivePage = page == null ? 0 : page;
        int effectiveSize = size == null ? DEFAULT_PAGE_SIZE : size;
        if (effectivePage < 0 || effectivePage > MAX_PAGE_INDEX) {
            throw new IllegalArgumentException("page must be between 0 and " + MAX_PAGE_INDEX);
        }
        if (effectiveSize < 1 || effectiveSize > MAX_PAGE_SIZE) {
            throw new IllegalArgumentException("size must be between 1 and " + MAX_PAGE_SIZE);
        }
        return PageRequest.of(effectivePage, effectiveSize, policy.resolve(sortField, direction));
    }

    /** First page with default size and the policy's default sort. */
    public static Pageable defaults(SortPolicy policy) {
        return of(policy, null, null, null, null);
    }
}
