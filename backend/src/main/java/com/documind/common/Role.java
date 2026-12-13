package com.documind.common;

/** Define the five access levels and identify global staff. */
public enum Role {
    SUPER_ADMIN, SENIOR_MANAGEMENT, DEPT_MANAGER, DEPT_OFFICER, INTERNAL_AUDITOR;

    /** Identify governance roles. */
    public boolean global() {
        // 1. Exclude the two roles tied to one department.
        return this != DEPT_MANAGER && this != DEPT_OFFICER;
    }
}
