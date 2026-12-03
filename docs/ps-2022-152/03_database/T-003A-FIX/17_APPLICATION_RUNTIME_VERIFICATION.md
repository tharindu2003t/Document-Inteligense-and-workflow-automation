# 17 — APPLICATION RUNTIME VERIFICATION (`T-003A-FIX`)

- **Artifact**: `backend/target/documind-enterprise-0.1.0-SNAPSHOT.jar` (`--server.port=18080`, profile `dev`).
- **Startup**: `Started DocuMindApplication in 4.182 seconds` with **zero** `MongoClient` / `localhost:27017` connections and zero startup errors.
- **HTTP Checks**:
  - `GET /api/v1/health` -> `200` (`{"status":"UP","service":"documind-enterprise","apiBasePath":"/api/v1",...}`)
  - `GET /actuator/health` -> `200` (`{"groups":["liveness","readiness"],"status":"UP"}`)
  - `GET /actuator/env` -> `401`
  - `GET /api/v1/documents` -> `401` (protected by `SecurityConfig`, no document controller implemented yet)
- **Cleanup**: Test Java process terminated cleanly (`PROCESS_EXITED=True`).
