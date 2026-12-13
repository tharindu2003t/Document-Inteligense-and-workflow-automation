package com.documind.common;

public enum Role {
    SUPER_ADMIN, SENIOR_MANAGEMENT, DEPT_MANAGER, DEPT_OFFICER, INTERNAL_AUDITOR;

    public boolean global() {
        return this != DEPT_MANAGER && this != DEPT_OFFICER;
    }
}
