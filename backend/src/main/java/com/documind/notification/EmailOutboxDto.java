package com.documind.notification;

import java.time.Instant;

/** Expose only the email outbox fields used by the frontend. */
public record EmailOutboxDto(
        String id, String trackingId, String departmentCode,
        String recipientEmail, String subject, String body,
        NotificationStage stage, EmailOutbox.DeliveryStatus deliveryStatus, String errorMessage,
        Instant createdAt) {
    /** Copy public values so new database fields stay private by default. */
    public static EmailOutboxDto from(EmailOutbox source) {
        // 1. Build an independent response for this request.
        return new EmailOutboxDto(
                source.getId(), source.getTrackingId(), source.getDepartmentCode(),
                source.getRecipientEmail(), source.getSubject(), source.getBody(),
                source.getStage(), source.getDeliveryStatus(), source.getErrorMessage(),
                source.getCreatedAt());
    }
}
