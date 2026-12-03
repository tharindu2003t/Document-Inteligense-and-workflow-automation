# SANITIZED EXECUTION EVIDENCE (`T-003A-CLOSE`)

- **Original Workspace `.\mvnw.cmd clean verify`**: Exit Code `1` (`BUG-008`: OneDrive lock on `backend\target\classes\com\documind\enterprise\audit`).
- **Original Workspace `.\mvnw.cmd verify`**: Exit Code `0`, `Tests run: 32, Failures: 0, Errors: 0, Skipped: 0`, `BUILD SUCCESS` (`13.629 s`).
- **Isolated Workspace (`C:\Users\banda\Projects\DocuMind_Verification\t003a_close_verify\backend`)**:
  - Source Equivalence: `EQUIVALENCE_DIFF_COUNT=0`, `FILES_VERIFIED=43` (SHA-256 matched).
  - `.\mvnw.cmd clean verify`: Exit Code `0`, `Tests run: 32, Failures: 0, Errors: 0, Skipped: 0`, `BUILD SUCCESS` (`16.589 s`).
- **Runtime Verification (`--server.port=18081`)**:
  - `Started DocuMindApplication in 3.995 seconds` (zero `MongoClient` / `localhost:27017` connection).
  - `GET /api/v1/health` -> `200` (`{"status":"UP","service":"documind-enterprise","apiBasePath":"/api/v1",...}`)
  - `GET /actuator/health` -> `200` (`{"groups":["liveness","readiness"],"status":"UP"}`)
  - `GET /actuator/env` -> `401`
  - `GET /api/v1/documents` -> `401`
  - `PROCESS_EXITED=True`
- **Maven Wrapper Checksum Check**: `apache-maven-3.9.16-bin.zip.sha512` reachable (`128` chars), `apache-maven-3.9.16-bin.zip.sha256` -> `404 Not Found`.
