package com.documind.notification;

import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

/** Let the outbox screen show all stages and delivery results. */
@RestController
@RequiredArgsConstructor
public class NotificationController {
    private final EmailOutboxRepository outbox;

    /** Return all messages or just those for the selected department. */
    @GetMapping("/api/notifications/outbox")
    public List<EmailOutboxDto> messages(@RequestParam(required = false) String departmentCode) {
        // 1. Use the same filter for every stage.
        return outbox.messages(departmentCode).stream().map(EmailOutboxDto::from).toList();
    }
}
