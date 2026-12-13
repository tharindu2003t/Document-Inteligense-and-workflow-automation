package com.documind.common;

import java.util.Map;
import org.springframework.web.bind.annotation.*;

/** Let a browser or deployment check that the API is running without logging in. */
@RestController
public class HealthController {
    /** Report the service name and database type. */
    @GetMapping("/api/health")
    public Map<String, String> health() {
        // 1. Keep this public response free of credentials and hostnames.
        return Map.of("status", "UP", "service", "documind-nova", "database", "mongodb");
    }
}
