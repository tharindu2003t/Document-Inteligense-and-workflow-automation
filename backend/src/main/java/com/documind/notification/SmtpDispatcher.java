package com.documind.notification;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.*;
import org.springframework.transaction.event.TransactionalEventListener;

/** Send committed messages without making a document decision depend on SMTP. */
@Service
@RequiredArgsConstructor
public class SmtpDispatcher {
    private final EmailOutboxRepository outbox;
    private final ObjectProvider<JavaMailSender> senders;
    @Value("${documind.smtp.enabled:false}")
    private boolean enabled;
    @Value("${spring.mail.host:}")
    private String host;
    @Value("${spring.mail.username:}")
    private String from;

    /** Save the delivery result in its own transaction after the original commit. */
    @TransactionalEventListener(fallbackExecution = true)
    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public void dispatch(NotificationService.Queued event) {
        // 1. Local development needs no mail server. Keep the message queued.
        if (!enabled || host.isBlank()) return;
        EmailOutbox row = outbox.findById(event.id()).orElseThrow();
        if (row.getDeliveryStatus() != EmailOutbox.DeliveryStatus.QUEUED) return;

        // 2. Use only the saved message and the configured sender.
        try {
            var mail = new SimpleMailMessage();
            if (!from.isBlank()) mail.setFrom(from);
            mail.setTo(row.getRecipientEmail());
            mail.setSubject(row.getSubject());
            mail.setText(row.getBody());
            senders.getObject().send(mail);
            row.finish(null);
        } catch (RuntimeException failure) {
            // 3. Keep credentials and private server replies out of the public outbox.
            row.finish("SMTP delivery failed (" + failure.getClass().getSimpleName() + ")");
        }
        // 4. MongoDB needs an explicit save after changing the delivery status.
        outbox.save(row);
    }
}
