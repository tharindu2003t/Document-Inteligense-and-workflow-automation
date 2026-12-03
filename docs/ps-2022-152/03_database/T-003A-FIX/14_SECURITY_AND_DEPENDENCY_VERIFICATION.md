# 14 — SECURITY AND DEPENDENCY VERIFICATION (`T-003A-FIX`)

- **Threat Review & Mitigations**: `passwordHash` `@JsonIgnore` + `toString()` exclusion, `storageRef` strict UUID regex blocking path traversal, `AuditLogEntity.isSafeMetadataClean()` blocking credential/token/raw-OCR keys, `DocumentFilterCriteria.query` capped at 100 chars, `application.yml` MongoDB auto-connect guard.
- **Dependency Tree**: Spring Boot `4.1.3`, Spring Data MongoDB `5.1.3`, MongoDB Driver `5.8.1`, Spring Security `7.1.3`, Jakarta Validation `3.1.1`, Jackson `3.1.8`, Lombok `1.18.48`.
- **Vulnerability Scanner**: `trivy`, `grype`, `dependency-check` not installed -> **`NOT_VERIFIED`**.
- **Maven Wrapper Integrity**: `maven-wrapper.properties` lacks `distributionSha256Sum` -> **`NOT_VERIFIED`**.
