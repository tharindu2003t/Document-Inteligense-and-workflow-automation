package com.documind.common;

/** Expose only the category fields used by the frontend. */
public record CategoryDto(
        String id, String name, String departmentCode,
        boolean protectedBucket, boolean active) {
    /** Copy public values so new database fields stay private by default. */
    public static CategoryDto from(Category source) {
        // 1. Build an independent response for this request.
        return new CategoryDto(
                source.getId(), source.getName(), source.getDepartmentCode(),
                source.isProtectedBucket(), source.isActive());
    }
}
