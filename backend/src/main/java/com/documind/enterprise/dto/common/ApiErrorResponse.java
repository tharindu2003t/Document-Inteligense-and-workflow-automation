package com.documind.enterprise.dto.common;

import com.fasterxml.jackson.annotation.JsonInclude;

import java.time.Instant;
import java.util.Map;

/**
 * Standardized API error response payload across all /api/v1/** endpoints.
 * Never exposes stack traces, file paths, or credentials.
 */
@JsonInclude(JsonInclude.Include.NON_EMPTY)
public record ApiErrorResponse(
        Instant timestamp,
        int status,
        String errorCode,
        String message,
        String path,
        String requestId,
        Map<String, String> validationErrors
) {
}
