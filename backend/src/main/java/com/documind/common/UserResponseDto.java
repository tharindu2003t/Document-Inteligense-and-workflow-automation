package com.documind.common;

/** Expose only the user fields used by the frontend. */
public record UserResponseDto(
        String id, String empId, String fullName,
        String email, Role role, String departmentCode,
        boolean active) {
    /** Copy public values so new database fields stay private by default. */
    public static UserResponseDto from(User source) {
        // 1. Build an independent response for this request.
        return new UserResponseDto(
                source.getId(), source.getEmpId(), source.getFullName(),
                source.getEmail(), source.getRole(), source.getDepartmentCode(),
                source.isActive());
    }
}
