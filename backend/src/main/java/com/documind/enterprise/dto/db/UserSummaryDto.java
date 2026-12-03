package com.documind.enterprise.dto.db;

import com.documind.enterprise.domain.Department;
import com.documind.enterprise.domain.UserRole;

/**
 * Public-safe user projection DTO. Never includes passwordHash.
 * Aligned with EDL-011 (single role per user).
 */
public record UserSummaryDto(
        String id,
        String staffId,
        String email,
        String fullName,
        Department department,
        UserRole role,
        boolean enabled
) {
}
