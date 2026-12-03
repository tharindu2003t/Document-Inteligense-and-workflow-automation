package com.documind.enterprise.dto.common;

import java.time.Instant;

/**
 * Minimal health response for GET /api/v1/health.
 */
public record HealthResponse(
        String status,
        String service,
        String apiBasePath,
        Instant timestamp
) {
}
