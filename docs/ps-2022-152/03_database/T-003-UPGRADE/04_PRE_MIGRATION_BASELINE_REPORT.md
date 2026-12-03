# 04 — PRE-MIGRATION BASELINE REPORT (T-003-UPGRADE)

- **Baseline Spring Boot**: `3.3.11` | **Command**: `.\mvnw.cmd clean verify`
- **Pre-Migration Test Results**: `Tests run: 11, Failures: 0, Errors: 0, Skipped: 0` (`BUILD SUCCESS`)
- **Pre-Migration Live HTTP (Port `8080`)**:
  - `GET /api/v1/health` → `200` (`{"status":"UP","service":"documind-enterprise","apiBasePath":"/api/v1",...}`)
  - `GET /actuator/health` → `200` (`{"status":"UP"}`)
  - `GET /api/v1/documents` → `401` (`UNAUTHORIZED`)
- **Status**: `PASSED`
