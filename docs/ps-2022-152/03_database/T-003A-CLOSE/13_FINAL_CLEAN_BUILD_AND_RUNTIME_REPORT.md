# 13 — FINAL CLEAN BUILD AND RUNTIME REPORT (`T-003A-CLOSE`)

- **Original Workspace (`.\mvnw.cmd verify`)**: Exit Code `0`, `Tests run: 32, Failures: 0, Errors: 0, Skipped: 0`, `BUILD SUCCESS` (`13.629 s`).
- **Isolated Workspace (`C:\Users\banda\Projects\DocuMind_Verification\t003a_close_verify\backend`)**:
  - SHA-256 Source Equivalence: `43/43` files identical (`EQUIVALENCE_DIFF_COUNT=0`).
  - `.\mvnw.cmd clean verify`: Exit Code `0`, `Tests run: 32, Failures: 0, Errors: 0, Skipped: 0`, **`BUILD SUCCESS`** (`16.589 s`).
- **Runtime Verification (`--server.port=18081`, newly built JAR)**:
  - `Started DocuMindApplication in 3.995 seconds`; zero `MongoClient` / `localhost:27017` connections.
  - `GET /api/v1/health` -> `200` | `GET /actuator/health` -> `200` | `GET /actuator/env` -> `401` | `GET /api/v1/documents` -> `401`.
  - Test process exited cleanly (`PROCESS_EXITED=True`).
