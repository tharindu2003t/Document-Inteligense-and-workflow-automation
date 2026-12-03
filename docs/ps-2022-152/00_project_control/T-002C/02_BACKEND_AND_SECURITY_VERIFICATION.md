# 02 — BACKEND AND SECURITY VERIFICATION (T-002C)

- **Command**: `.\mvnw.cmd clean verify -o` (in `backend/`)
- **Result**: `BUILD SUCCESS` — `Tests run: 11, Failures: 0, Errors: 0, Skipped: 0`
  - `DocuMindApplicationTests`: `1/1`
  - `GlobalExceptionHandlerTest`: `4/4`
  - `HealthAndSecurityBaselineTest`: `6/6`
- **Security Baseline**: Deny-by-default (`401 Unauthorized`), `UserDetailsServiceAutoConfiguration` excluded, zero hardcoded secrets, Spring Boot `3.3.11` OSS EOL & missing local CVE scanner (`trivy`/`grype`/`dependency-check`) documented.
