# 07 — SECURITY REVIEW (T-002)

- **Task ID**: `T-002` | **Branch**: `PS-2022-152` | **Student**: `PS/2022/152`

## 1. Controls Verified
1. **Deny-by-Default**: Only `GET /api/v1/health` and `GET /actuator/health` are permitted; all other endpoints return `401 Unauthorized` JSON.
2. **No Default Credentials**: `UserDetailsServiceAutoConfiguration` excluded; `httpBasic` and `formLogin` disabled.
3. **CORS Safety**: Explicit allowed origins from `CorsProperties`, `allowCredentials=false` (never wildcard with credentials).
4. **Actuator Hardening**: Only `health` exposed (`show-details=never`); `/actuator/env` returns `401`.
5. **Error Redaction**: `server.error.include-*=never` and `GlobalExceptionHandler` strips stack traces, exception types, and internal messages.

## 2. Temporary Phase 02 Limitations
- CSRF is disabled for stateless REST API; JWT signature verification (`jjwt`) and `@PreAuthorize` department isolation will be implemented in Phase 04 (`PROMPT 004`).
- Automated CVE scanner (OWASP/Trivy) not yet run (Phase 10 CI/CD).
