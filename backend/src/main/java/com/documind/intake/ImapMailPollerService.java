package com.documind.intake;

import com.documind.common.*;
import jakarta.mail.*;
import jakarta.mail.internet.*;
import jakarta.mail.search.FlagTerm;
import java.io.*;
import java.util.Properties;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.core.env.Environment;
import org.springframework.scheduling.annotation.*;
import org.springframework.stereotype.Service;

/** Collect department mail automatically when the team enables IMAP. */
@Service
@EnableScheduling
@ConditionalOnProperty(name = "documind.imap.enabled", havingValue = "true")
@RequiredArgsConstructor
@Slf4j
public class ImapMailPollerService {
    private final DepartmentRepository departments;
    private final DocumentIntakeService intake;
    private final Environment environment;

    /** Poll only configured mailboxes so a missing password does not stop the others. */
    @Scheduled(fixedDelayString = "${documind.imap.delay-ms:60000}")
    public void poll() {
        // 1. Set DOCUMIND_IMAP_HOST and one password such as DOCUMIND_IMAP_PASSWORD_FINANCE.
        String host = environment.getRequiredProperty("documind.imap.host");
        for (Department dept : departments.findAll()) {
            String password = environment.getProperty("documind.imap.password." + dept.getCode());
            if (!dept.isActive() || password == null || password.isBlank()) continue;
            // 2. Use a separate connection for each department.
            try {
                readInbox(host, dept, password);
            } catch (MessagingException ex) {
                log.warn("Could not poll {}", dept.getCode());
            }
        }
    }

    /** Read unread mail over TLS and mark it seen only after successful processing. */
    private void readInbox(String host, Department dept, String password) throws MessagingException {
        // 1. Keep the unread flag while fetching and limit network waits.
        Properties settings = new Properties();
        settings.setProperty("mail.imaps.peek", "true");
        settings.setProperty("mail.imaps.ssl.checkserveridentity", "true");
        settings.setProperty("mail.imaps.connectiontimeout", "10000");
        settings.setProperty("mail.imaps.timeout", "30000");
        try (Store store = Session.getInstance(settings).getStore("imaps")) {
            store.connect(host, dept.getMailboxEmail(), password);
            Folder inbox = store.getFolder("INBOX");
            inbox.open(Folder.READ_WRITE);
            try {
                // 2. Leave failed messages unread for the next poll.
                for (Message mail : inbox.search(new FlagTerm(new Flags(Flags.Flag.SEEN), false))) {
                    try {
                        Address[] from = mail.getFrom();
                        if (from == null || from.length == 0) continue;
                        String sender = from[0] instanceof InternetAddress a ? a.getAddress() : from[0].toString();
                        String subject = mail.getSubject();
                        if (collect(mail, dept.getCode(), sender, subject == null ? "" : subject)) {
                            mail.setFlag(Flags.Flag.SEEN, true);
                        }
                    } catch (IOException | MessagingException | RuntimeException failure) {
                        log.warn("Mail intake failed for {}", dept.getCode());
                    }
                }
            } finally {
                // 3. Close without deleting messages marked by other mail clients.
                inbox.close(false);
            }
        }
    }

    /** Walk nested mail parts so attachments inside a forwarded multipart body are found. */
    private boolean collect(Part part, String code, String sender, String subject)
            throws MessagingException, IOException {
        // 1. Check every child, including siblings after the first attachment.
        if (part.isMimeType("multipart/*")) {
            Multipart body = (Multipart) part.getContent();
            boolean found = false;
            for (int i = 0; i < body.getCount(); i++) {
                found |= collect(body.getBodyPart(i), code, sender, subject);
            }
            return found;
        }
        // 2. Skip ordinary message text and send named files through the same guard as uploads.
        String name = part.getFileName();
        if (name == null) return false;
        try (InputStream input = part.getInputStream()) {
            intake.intake(code, sender, subject, MimeUtility.decodeText(name),
                    new ContentType(part.getContentType()).getBaseType(),
                    input.readNBytes(AttachmentGuardService.LIMIT + 1));
            return true;
        }
    }
}
