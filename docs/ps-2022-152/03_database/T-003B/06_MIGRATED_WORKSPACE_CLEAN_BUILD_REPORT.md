# 06 — Migrated Workspace Clean Build Report (baseline, before Stage B code)

| Field | Value |
|---|---|
| Command | `.\mvnw.cmd clean verify -B` |
| Directory | `C:\Projects\DocuMind\backend` |
| Start / end | 2026-12-03T18:12:38+05:30 / 18:12:59+05:30 |
| Exit code | 0 |
| Result | **BUILD SUCCESS**, Maven total time 18.443 s |
| Tests | 32 run · 0 failures · 0 errors · 0 skipped |
| Online dependency resolution | Succeeded (offline fallback not needed) |
| Raw log | `evidence/baseline_build.log` (newly generated, `CURRENTLY_REVERIFIED`) |

## Per-class baseline
| Class | Tests |
|---|---|
| DocuMindApplicationTests | 1 |
| GlobalExceptionHandlerTest | 4 |
| HealthAndSecurityBaselineTest | 6 |
| DomainEntityValidationTest | 5 |
| DomainSecurityAndBoundaryTest | 14 |
| MongoMappingVerificationTest | 2 |
| **Total** | **32** |

Comparison with historical report: 32/32 matches `HISTORICAL_REPORTED` (historical duration 16.815 s vs 18.443 s now — machine variance). No discrepancy.

Build-log note: `GlobalExceptionHandlerTest` deliberately logs the string `sensitive-db-secret-do-not-leak` to prove it is *not* returned to HTTP clients; it is a test sentinel, not a real secret.

BUG-008 (OneDrive `clean` lock): `clean` succeeded here, outside OneDrive — operational mitigation (report 22).
