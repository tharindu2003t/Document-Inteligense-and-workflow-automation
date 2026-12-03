# 21 — Final Clean Build and Runtime Report

## Build (`evidence/final_build.log`, `final_build_meta.txt`)
| Field | Value |
|---|---|
| Command | `.\mvnw.cmd clean verify -B` (online resolution succeeded; no offline fallback) |
| Directory | `C:\Projects\DocuMind\backend` |
| Start / end | 2026-12-03T18:21:30+05:30 / 18:21:54+05:30 |
| Exit code | 0 — **BUILD SUCCESS**, 21.240 s |
| Tests | 64 run / 0 failed / 0 errors / 0 skipped |
| Artifact | `backend/target/documind-enterprise-0.1.0-SNAPSHOT.jar`, written 18:21:54 (the runtime test used this fresh jar; `jar_lastwrite` recorded in evidence) |
| Surefire XML | 10 files in `evidence/surefire/` |

Comparison to baseline (32/32, 18.443 s): +32 tests, 0 regressions; no test disabled, deleted or weakened. (An intermediate build during development also passed 64/64; its log was discarded in favour of this final one.)

## Runtime (`evidence/final_runtime_http_evidence.txt`, port 18084, task-owned process PID 19204)
| Probe | Result |
|---|---|
| `GET /api/v1/health` | 200 `{"status":"UP","service":"documind-enterprise","apiBasePath":"/api/v1"…}` |
| `GET /actuator/health` | 200 |
| `GET /actuator/env` | 401 |
| `GET /api/v1/documents` | 401 (no controller exists; default-deny) |
| Startup exceptions in app log | 0 |
| Mentions of `27017` / Mongo client | False / False |
| Credential exposure | none observed in responses/logs |
| Database writes | none possible — no `MongoClient` exists (context test + log) |
| Cleanup | process stopped, `process_alive_after_stop=False`; no other process touched |

Raw app logs `final_runtime_app*.log` are git-ignored (`*.log`) but present locally in `evidence/`.

## Conclusion
Clean regression build and runtime verification pass; foundation-only startup preserved.
