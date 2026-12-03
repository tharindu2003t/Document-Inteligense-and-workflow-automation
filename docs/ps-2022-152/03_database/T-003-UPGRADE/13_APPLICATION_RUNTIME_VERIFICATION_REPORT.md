# 13 — APPLICATION RUNTIME VERIFICATION REPORT (T-003-UPGRADE)

- **Startup**: `DocuMindApplication` started on port `8080` (`PID=22652`) in `4.694 s` — `Running with Spring Boot v4.1.3, Spring v7.0.11`, `Java 21.0.13.1` (no MongoDB connection required).
- **Live HTTP Results**:
  - `GET /api/v1/health` → `200` (`{"status":"UP","service":"documind-enterprise","apiBasePath":"/api/v1","timestamp":"2026-12-03T06:47:49.493062100Z"}`)
  - `GET /actuator/health` → `200` (`{"groups":["liveness","readiness"],"status":"UP"}`)
  - `GET /actuator/env` → `401` (`UNAUTHORIZED`)
  - `GET /api/v1/documents` → `401` (`UNAUTHORIZED`)
- **Cleanup**: Started Java process stopped cleanly after verification.
- **Status**: `PASSED`
