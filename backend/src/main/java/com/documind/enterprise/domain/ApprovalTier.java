package com.documind.enterprise.domain;

/**
 * Multi-tier Gatekeeper and SpEL approval routing tiers.
 */
public enum ApprovalTier {
    TIER_0_AUTO_REJECT,
    TIER_1_OCR_REVIEW,
    TIER_2_SINGLE_LEVEL,
    TIER_3_TWO_LEVEL,
    TIER_4_EXECUTIVE_BOARD
}
