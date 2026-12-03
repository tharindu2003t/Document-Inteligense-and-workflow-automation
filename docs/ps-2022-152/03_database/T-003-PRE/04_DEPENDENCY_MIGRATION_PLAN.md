# 04 — DEPENDENCY MIGRATION PLAN (T-003-PRE)

- **Task ID**: `T-003-PRE` | **Purpose**: Define safe migration, testing, and rollback steps if `Stage 03-UPGRADE` (Spring Boot `3.3.11` → `4.1.x`) is approved.

## 1. Files Requiring Modification (If Approved)
- `backend/pom.xml`: Update `spring-boot-starter-parent` to `4.1.x`; add `springdoc-openapi-starter-webmvc-ui:3.0.2+` (when OpenAPI is added); temporarily attach `spring-boot-properties-migrator` during verification.
- `backend/src/main/java/com/documind/enterprise/security/SecurityConfig.java`: Verify Spring Security 7 DSL compatibility.
- `backend/src/main/resources/application*.yml`: Fix any deprecated property warnings flagged by `spring-boot-properties-migrator`.

## 2. Migration Complexity & Test Plan
- **Estimated Complexity**: **Medium** (small current codebase: 17 main files, 3 test classes).
- **Test Plan**: Run `.\mvnw.cmd clean verify`, verify `GET /api/v1/health` (`200 OK`), `GET /actuator/health` (`200 OK`), `GET /api/v1/documents` (`401`), and `GlobalExceptionHandlerTest` (`400`/`415`/`500`).
- **Rollback Plan**: `git revert <upgrade-commit-sha>` restores `3.3.11` cleanly.

## 3. Build & Scanner Findings
- **Local Scanners (`trivy`, `grype`, `dependency-check`)**: Unavailable (`CommandNotFoundException`); vulnerability scan is **`NOT_VERIFIED`**. Do NOT claim zero vulnerabilities.
- **Maven Wrapper**: `only-script` `3.3.4` pinned to Apache Maven `3.9.16` from `repo.maven.apache.org`.
- **Status**: `PLANNED` (Awaiting human decision `EDL-008`).
