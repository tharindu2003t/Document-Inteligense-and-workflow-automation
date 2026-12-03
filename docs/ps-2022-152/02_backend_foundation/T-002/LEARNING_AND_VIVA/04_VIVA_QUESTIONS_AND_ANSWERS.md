# 04 — VIVA QUESTIONS AND ANSWERS (T-002)

### Q1: Why did Phase 02 NOT include MongoDB credentials or `permitAll()` on `/api/v1/**`?
**Answer**: Phase 02 is the shared backend foundation. It must compile, pass tests, and start cleanly without external database credentials. Security follows deny-by-default (`anyRequest().authenticated()`), permitting only `/api/v1/health` and `/actuator/health` until Phase 04 JWT authentication is added.

### Q2: How does `GlobalExceptionHandler` prevent sensitive data leakage?
**Answer**: It catches `Exception.class` and returns a fixed generic message (`"An unexpected internal error occurred"`) with a `requestId` UUID, while `server.error.include-stacktrace=never` and `include-message=never` ensure stack traces, class names, and internal paths are never serialized to clients.

### Q3: Why did you use Java `record` types for `OcrBoundingBox`, `ApiErrorResponse`, and `DocumentIngestionCommand`?
**Answer**: Java 21 `record` classes provide concise, immutable data carriers with built-in `equals`, `hashCode`, `toString`, and seamless Jackson JSON serialization and Jakarta Bean Validation support.
