# 10 — SECURITY AND LIFECYCLE FINDINGS (T-002C-FINAL)

1. **Spring Boot `3.3.11` OSS EOL (`EDL-008`)**: Official `spring.io` lifecycle confirms `3.3.x` OSS support ended June 30, 2025. `4.0.x` (OSS to Dec 31, 2026) and `4.1.x` (OSS to July 31, 2027) are currently OSS-supported with Java 21. Upgrade requires explicit approval.
2. **Vulnerability Scan**: `NOT_VERIFIED` (`trivy`, `grype`, `dependency-check` unavailable locally). `PS/2022/219` will integrate automated scanning in `.github/workflows/ci.yml`.
3. **Pending Security Controls**: Phase 04 JWT (`jjwt`) & department RBAC isolation required before public exposure.
4. **ATS Academic Approval (`EDL-007`)**: `PENDING_ACADEMIC_APPROVAL` (project owner approved; module coordinator approval not yet recorded).
