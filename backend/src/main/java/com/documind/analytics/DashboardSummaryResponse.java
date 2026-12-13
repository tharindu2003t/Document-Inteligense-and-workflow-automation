package com.documind.analytics;

import java.util.Map;

/** Give the dashboard all its counters in a single response. */
public record DashboardSummaryResponse(long totalDocuments, long greenCount, long amberCount, long redCount,
        long pendingCount, long approvedCount, long rejectedCount, long quarantinedCount,
        Map<String, Long> departmentBreakdown) {}
