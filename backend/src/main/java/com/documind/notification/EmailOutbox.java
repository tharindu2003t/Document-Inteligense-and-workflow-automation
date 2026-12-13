package com.documind.notification;

import org.springframework.data.annotation.*;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.index.*;
import java.time.Instant;
import lombok.*;

/** Store a copy of each message so staff can see its delivery result. */
@Document(collection = "smtp_outbox")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class EmailOutbox {
    /** Keep delivery results separate from the business stage. */
    public enum DeliveryStatus { QUEUED, SENT, FAILED_LOGGED, SUPPRESSED_NO_REPLY }

    @Id
    private String id;
    @Indexed
    private String trackingId;
    @Indexed
    private String departmentCode;
    private String recipientEmail;
    private String subject;
    private String body;
    private NotificationStage stage;
    private DeliveryStatus deliveryStatus = DeliveryStatus.QUEUED;
    private String errorMessage;
    @CreatedDate
    @Indexed
    private Instant createdAt;

    /** Prepare a message before the mail server is contacted. */
    EmailOutbox(String trackingId, String departmentCode, String recipient, NotificationStage stage,
                String subject, String body) {
        // 1. Save exactly what the sender will use.
        this.trackingId = trackingId;
        this.departmentCode = departmentCode;
        this.recipientEmail = recipient;
        this.stage = stage;
        this.subject = subject;
        this.body = body;
    }

    /** Keep the message visible to staff without attempting delivery. */
    void suppressNoReply() {
        // 1. Distinguish a deliberate skip from a mail server failure.
        deliveryStatus = DeliveryStatus.SUPPRESSED_NO_REPLY;
    }

    /** Record the result without changing the original message. */
    void finish(String error) {
        // 1. An empty error reference means the mail server accepted the message.
        deliveryStatus = error == null ? DeliveryStatus.SENT : DeliveryStatus.FAILED_LOGGED;
        errorMessage = error;
    }
}
