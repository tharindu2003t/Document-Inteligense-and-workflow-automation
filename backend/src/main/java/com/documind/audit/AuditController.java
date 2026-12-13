package com.documind.audit;

import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

/** Give the audit screen read access without routes for editing or deleting events. */
@RestController
@RequiredArgsConstructor
public class AuditController {
    private final AuditLogRepository logs;

    /** List events for the requested department or tracking number. */
    @GetMapping("/api/audit")
    public List<AuditLogDto> history(@RequestParam(required = false) String departmentCode,
                                  @RequestParam(required = false) String trackingId) {
        // 1. Let the database filter and sort the timeline.
        return logs.history(departmentCode, trackingId).stream().map(AuditLogDto::from).toList();
    }
}
