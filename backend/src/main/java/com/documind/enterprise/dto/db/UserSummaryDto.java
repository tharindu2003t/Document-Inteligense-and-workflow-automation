package com.documind.enterprise.dto.db;

import com.documind.enterprise.domain.Department;
import com.documind.enterprise.domain.UserRole;

import java.util.Set;

/**
 * Public-safe user projection DTO. Never includes passwordHash.
 */
public record UserSummaryDto(
        String id,
        String staffId,
        String email,
        String fullName,
        Department department,
        Set<UserRole> roles,
        boolean enabled
) {
}
