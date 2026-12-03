package com.documind.enterprise.repository.query;

import java.time.Duration;
import java.time.Instant;

/**
 * UTC time range with inclusive start and exclusive end ({@code [from, to)}).
 *
 * <p>The maximum span is an internal development default pending owner review.
 */
public record UtcTimeRange(Instant fromInclusive, Instant toExclusive) {

    public static final Duration MAX_SPAN = Duration.ofDays(366);

    public UtcTimeRange {
        if (fromInclusive == null || toExclusive == null) {
            throw new IllegalArgumentException("Both range boundaries are required");
        }
        if (!fromInclusive.isBefore(toExclusive)) {
            throw new IllegalArgumentException("Range start must be before range end");
        }
        if (Duration.between(fromInclusive, toExclusive).compareTo(MAX_SPAN) > 0) {
            throw new IllegalArgumentException("Range must not exceed " + MAX_SPAN.toDays() + " days");
        }
    }
}
