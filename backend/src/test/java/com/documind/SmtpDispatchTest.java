package com.documind;

import com.documind.notification.*;
import com.documind.document.*;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.mail.*;
import org.springframework.mail.javamail.JavaMailSenderImpl;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.transaction.support.TransactionTemplate;
import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

/** Exercise the real commit listener with a fake mail server so no email leaves the test. */
@SpringBootTest(properties = {"documind.smtp.enabled=true",
        "spring.mail.host=mail.invalid", "documind.imap.enabled=false"})
@ActiveProfiles("dev")
@org.springframework.test.annotation.DirtiesContext
class SmtpDispatchTest {
    // Actuator looks for the concrete mail sender when it builds the health endpoint.
    @MockitoBean JavaMailSenderImpl sender;
    @Autowired NotificationService notifications;
    @Autowired EmailOutboxRepository outbox;
    @Autowired TransactionTemplate transactions;

    /** Queue a sample acknowledgment in the caller's transaction. */
    private void queue(String tracking) {
        // 1. Use a test address and a different tracking number for each case.
        notifications.queue(tracking, "HR", "test@company.example",
                NotificationStage.STAGE_1_INTAKE_ACK, "Receipt", "Received");
    }

    /** A failed transaction must never send mail, even if delivery is enabled. */
    @Test
    void dispatchAfterCommit() {
        // 1. Cancel the first message before commit.
        transactions.executeWithoutResult(tx -> {
            queue("CANCELLED");
            tx.setRollbackOnly();
        });
        verifyNoInteractions(sender);
        assertThat(outbox.count()).isZero();

        // 2. Both no-reply spellings must skip the sender even when SMTP is enabled.
        for (String email : java.util.List.of("NOREPLY@example.org", "No-RePlY@example.org")) {
            DocumentRecord doc = new DocumentRecord();
            doc.setTrackingId("DM-1001");
            doc.setDepartmentCode("HR");
            doc.setSenderEmail(email);
            doc.setStatus(DocumentStatus.APPROVED);
            notifications.decision(doc);
            assertThat(outbox.messages("HR").get(0).getDeliveryStatus())
                    .isEqualTo(EmailOutbox.DeliveryStatus.SUPPRESSED_NO_REPLY);
        }
        verifyNoInteractions(sender);

        // 3. Commit a message and check the saved delivery result.
        queue("SUCCESS");
        verify(sender).send(any(SimpleMailMessage.class));
        assertThat(outbox.messages("HR").get(0).getDeliveryStatus()).isEqualTo(EmailOutbox.DeliveryStatus.SENT);

        // 4. Simulate an outage and make sure private server details are hidden.
        doThrow(new MailSendException("private details")).when(sender).send(any(SimpleMailMessage.class));
        queue("FAILURE");
        var failed = outbox.messages("HR").get(0);
        assertThat(failed.getDeliveryStatus()).isEqualTo(EmailOutbox.DeliveryStatus.FAILED_LOGGED);
        assertThat(failed.getErrorMessage()).contains("MailSendException").doesNotContain("private details");
    }
}
