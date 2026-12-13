package com.documind.document;

/** Track the review decision separately from the classifier's prediction. */
public enum DocumentStatus {
    PENDING, APPROVED, REJECTED, QUARANTINED
}
