package com.documind.notification;

import lombok.RequiredArgsConstructor;
import com.documind.document.DocumentRecord;
import com.documind.document.DocumentStatus;
import java.util.Locale;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/** Give all three stages one way to save outgoing messages before delivery. */
@Service
@RequiredArgsConstructor
public class NotificationService {
    private final EmailOutboxRepository outbox;
    private final ApplicationEventPublisher events;

    /** Pass only the saved ID to the mail sender. */
    record Queued(String id) {}

    /** Join the caller's transaction so cancelled changes cannot send messages. */
    @Transactional
    public void queue(String trackingId, String departmentCode, String recipient, NotificationStage stage,
                      String subject, String body) {
        // 1. Intake acknowledgments and HR updates follow the normal delivery path.
        save(new EmailOutbox(trackingId, departmentCode, recipient, stage, subject, body));
    }

    /** Use the recorded decision to suppress approval replies to automated mailboxes. */
    @Transactional
    public void decision(DocumentRecord doc) {
        // 1. Build the same decision message for the outbox even when delivery is suppressed.
        String tracking = doc.getTrackingId();
        var row = new EmailOutbox(tracking, doc.getDepartmentCode(), doc.getSenderEmail(),
                NotificationStage.STAGE_2_VERIFICATION_DECISION, "Verification decision " + tracking,
                "The review decision for " + tracking + " is " + doc.getStatus() + ".");
        // 2. Match the entire mailbox name without relying on capital letters.
        String recipient = doc.getSenderEmail().toLowerCase(Locale.ROOT);
        if (doc.getStatus() == DocumentStatus.APPROVED
                && (recipient.startsWith("noreply@") || recipient.startsWith("no-reply@"))) {
            row.suppressNoReply();
        }
        save(row);
    }

    /** Save every message, but send only queued messages to the SMTP listener. */
    private void save(EmailOutbox row) {
        // 1. Save the final delivery state before publishing an event.
        outbox.save(row);
        if (row.getDeliveryStatus() == EmailOutbox.DeliveryStatus.QUEUED) {
            events.publishEvent(new Queued(row.getId()));
        }
    }
}
