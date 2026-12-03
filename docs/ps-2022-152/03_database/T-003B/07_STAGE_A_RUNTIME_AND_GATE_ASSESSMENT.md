# 07 — Stage A Runtime and Gate Assessment

## 1. Baseline runtime (`CURRENTLY_REVERIFIED`, baseline jar built 18:12:59, port 18083)
Evidence: `evidence/baseline_runtime_http_evidence.txt`, script `evidence/runtime_check.ps1`.
| Probe | Result |
|---|---|
| `GET /api/v1/health` | 200, `{"status":"UP","service":"documind-enterprise","apiBasePath":"/api/v1",…}` |
| `GET /actuator/health` | 200 (status UP) |
| `GET /actuator/env` | 401 (protected) |
| `GET /api/v1/documents` | 401 — *no document controller exists*; this is the security default for unmatched paths |
| Process after stop | not alive (task-owned process only) |
| App log mentions `27017` / Mongo client / exceptions | False / False / 0 |

Historical port-18082 results (200/200/401/401) are `HISTORICAL_REPORTED` and are consistent with the above.

## 2. Stage A gates A01–A17
Column H = historical claim; E = strength of supporting evidence now.

| Gate | H | Current evidence | E |
|---|---|---|---|
| A01 Source workspace identified | PASS | Path in prompt; folder exists | REPORTED + existence |
| A02 Destination safe, outside sync | PASS | `C:\Projects\DocuMind` not in OneDrive; clean build works | REVERIFIED |
| A03 Original preserved | PASS | Folder exists; unchanged state not inspected | REPORTED; content NOT_VERIFIED |
| A04 Git history preserved | PASS | log, branches, fsck 0 | REVERIFIED |
| A05 Branch/HEAD preserved | PASS | `PS-2022-152` @ `d54e217` | REVERIFIED |
| A06 Staged preserved | PASS | none present at checkpoint | REPORTED |
| A07 Unstaged preserved | PASS | none present | REPORTED |
| A08 Untracked preserved | PASS | none present | REPORTED |
| A09 Source/config integrity | PASS | 44/0 reported; current manifest of 335 files | REPORTED + baseline manifest |
| A10 Docs/UI refs preserved | PASS | V4 HTML, proposal PDF, docs tree present | REVERIFIED |
| A11 Git repo healthy | PASS | `git fsck --full` 0 | REVERIFIED |
| A12 Clean build | PASS | 32/32 SUCCESS | REVERIFIED |
| A13 Tests preserved | PASS | 6 classes / 32 tests | REVERIFIED |
| A14 Runtime baseline | PASS | table above | REVERIFIED |
| A15 No unintended DB connection | PASS | log inspection, no 27017 | REVERIFIED (log-based) |
| A16 No destructive ops | PASS | none in this task; migration ops REPORTED | REPORTED |
| A17 Ready for development | PASS | all above | REVERIFIED |

**Reconciled status:** historical claim 17/17 PASS preserved. Independently reverified now: A02, A04, A05, A10–A15, A17. Remaining gates rest on `HISTORICAL_REPORTED` evidence with no raw logs (`NOT_VERIFIED` provenance). No migration repeat was warranted.
