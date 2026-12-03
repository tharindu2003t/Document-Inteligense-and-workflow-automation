package com.documind.enterprise.domain;

/**
 * Canonical document lifecycle statuses aligned with Gatekeeper, OCR Verification,
 * SpEL Approval rules, and DocuMind V4 UI states.
 */
public enum DocumentStatus {
    INGESTED,
    EXTRACTED,
    RECEIVED,
    IN_REVIEW,
    VERIFIED,
    PENDING_VERIFICATION,
    PENDING_APPROVAL,
    NEEDS_ROUTING,
    APPROVED,
    REJECTED,
    AUTO_REJECTED,
    PROCESSING_FAILED,

    /**
     * @deprecated Excluded from active scope per EDL-007 (PROPOSED_SCOPE_REMOVAL);
     *             retained until formal academic approval is recorded.
     */
    @Deprecated(forRemoval = true)
    HR_SHORTLISTED,

    /**
     * @deprecated Excluded from active scope per EDL-007 (PROPOSED_SCOPE_REMOVAL);
     *             retained until formal academic approval is recorded.
     */
    @Deprecated(forRemoval = true)
    ATS_REJECTED;

    /**
     * Returns true if this status belongs to the deprecated ATS scope (EDL-007)
     * and must not be assigned in new active document workflows.
     */
    public boolean isDeprecatedAtsStatus() {
        return this == HR_SHORTLISTED || this == ATS_REJECTED;
    }
}
