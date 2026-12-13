package com.documind.common;

/** Expose only the department fields used by the frontend. */
public record DepartmentDto(
        String id, String code, String name,
        String mailboxEmail, boolean active) {
    /** Copy public values so new database fields stay private by default. */
    public static DepartmentDto from(Department source) {
        // 1. Build an independent response for this request.
        return new DepartmentDto(
                source.getId(), source.getCode(), source.getName(),
                source.getMailboxEmail(), source.isActive());
    }
}
