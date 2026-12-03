# 14 — REGRESSION AND RUNTIME REPORT (`T-003A`)

- **Build Command (`T-003A-FIX` Final)**: `.\mvnw.cmd verify` -> Exit Code `0`, `Tests run: 31, Failures: 0, Errors: 0, Skipped: 0`, `BUILD SUCCESS` (`11.957 s`).
  - Note: `.\mvnw.cmd clean verify` hit Windows OneDrive file lock (`BUG-008`) on `backend/target/classes/...`.
- **Runtime Verification (`documind-enterprise-0.1.0-SNAPSHOT.jar --server.port=18080`)**:
  - Startup: `Started DocuMindApplication in 4.182 seconds` (no `MongoClient` / `localhost:27017` connection).
  - `GET /api/v1/health` -> `200` (`{"status":"UP","service":"documind-enterprise","apiBasePath":"/api/v1",...}`).
  - `GET /actuator/health` -> `200` (`{"groups":["liveness","readiness"],"status":"UP"}`).
  - `GET /actuator/env` -> `401` (protected).
  - `GET /api/v1/documents` -> `401` (protected).
