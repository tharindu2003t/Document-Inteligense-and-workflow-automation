package com.documind.enterprise.domain;

/**
 * Canonical document lifecycle statuses aligned with Gatekeeper, ATS, and SpEL Approval rules.
 */
public enum DocumentStatus {
    INGESTED,
    EXTRACTED,
    AUTO_REJECTED,
    PENDING_VERIFICATION,
    PENDING_APPROVAL,
    APPROVED,
    REJECTED,
    HR_SHORTLISTED,
    ATS_REJECTED
}
