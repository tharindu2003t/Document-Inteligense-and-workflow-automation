package com.documind.analytics;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

/** Supply the executive dashboard with organization or department totals. */
@RestController
@RequiredArgsConstructor
public class DashboardController {
    private final DashboardService service;

    /** Use the selected department when the viewer supplies one. */
    @GetMapping("/api/dashboard/summary")
    public DashboardSummaryResponse summary(@RequestParam(required = false) String departmentCode) {
        // 1. Ask for one consistent set of totals.
        return service.summary(departmentCode);
    }
}
