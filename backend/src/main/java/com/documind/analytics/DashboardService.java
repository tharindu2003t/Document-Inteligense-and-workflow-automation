package com.documind.analytics;

import com.documind.document.DocumentRepository;
import java.util.TreeMap;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

/** Convert grouped database counts into the separate totals shown on screen. */
@Service
@RequiredArgsConstructor
public class DashboardService {
    private final DocumentRepository documents;

    /** Include quarantined files and keep the original colour after a human review. */
    public DashboardSummaryResponse summary(String departmentCode) {
        // 1. Start at zero so empty departments get a complete response.
        long total = 0, green = 0, amber = 0, red = 0;
        long pending = 0, approved = 0, rejected = 0, quarantined = 0;
        var departments = new TreeMap<String, Long>();
        // 2. Count each group once by department, colour and status.
        for (var row : documents.summary(departmentCode)) {
            long count = row.amount();
            total += count;
            departments.merge(row.department(), count, Long::sum);
            switch (row.sign()) {
                case GREEN -> green += count;
                case AMBER -> amber += count;
                case RED -> red += count;
            }
            switch (row.status()) {
                case PENDING -> pending += count;
                case APPROVED -> approved += count;
                case REJECTED -> rejected += count;
                case QUARANTINED -> quarantined += count;
            }
        }
        // 3. Return totals without exposing individual documents.
        return new DashboardSummaryResponse(total, green, amber, red, pending, approved, rejected,
                quarantined, departments);
    }
}
