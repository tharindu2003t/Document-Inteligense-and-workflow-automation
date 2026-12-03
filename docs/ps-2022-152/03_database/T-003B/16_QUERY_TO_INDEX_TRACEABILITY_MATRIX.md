# 16 — Query-to-Index Traceability Matrix

No index was created and `auto-index-creation=false` is preserved. "Declared" = present as annotation metadata (created only when auto-index is enabled or by a future explicit task). "Proposed" = recommendation for T-003C. Measured performance: **NOT_VERIFIED** (no database).

Index principle: equality fields first, then sort field, then range (ESR). Existing compound indexes already cover some queries.

## documents
| Method | Equality | Range | Sort (default) | Existing | Proposed | Risk |
|---|---|---|---|---|---|---|
| findByDocumentCode / existsByDocumentCode | documentCode | — | — | unique `documentCode` (declared) | — | uniqueness only enforced once created |
| findByFileHash / existsByFileHash | fileHash | — | — | unique `fileHash` (declared) | — | concurrent-ingestion race → DuplicateKey |
| findByDepartment | department | — | createdAt↓ | `idx_docs_dept_status_created` prefix | — | sort by `createdAt` w/o status → index not fully ordered for sort; consider `{department:1, createdAt:-1}` |
| findByDepartmentAndStatus | department,status | — | createdAt↓ | `idx_docs_dept_status_created` ✔ | — | none expected |
| findByDepartmentAndDetectedLanguage | department,detectedLanguage | — | createdAt↓ | prefix only | `{department:1, detectedLanguage:1, createdAt:-1}` | low-cardinality language (3 values) |
| findByDepartmentAndCategory | department,category | — | createdAt↓ | prefix only | `{department:1, category:1, createdAt:-1}` | |
| findByDepartmentAndCreatedAt range | department | createdAt | createdAt↓ | prefix only | `{department:1, createdAt:-1}` (covers also plain dept list) | |
| findByStatus / findManualTriageQueue | status | — | createdAt↓ | none | `{status:1, createdAt:-1}` | low cardinality but queue is small |
| any, sorted by documentCode/status/originalFilename/updatedAt | — | — | non-default | none | on demand | in-memory sort limit (100 MB) risk on large sets |

## users
| Method | Equality | Existing | Proposed | Risk |
|---|---|---|---|---|
| findByStaffId / existsByStaffId | staffId | unique (declared) | — | |
| findByEmailIgnoreCase / existsByEmailIgnoreCase | email (regex /i) | unique case-sensitive (declared) | collation `{locale:'en', strength:2}` unique index **or** lowercase-normalised field | regex+`i` scans; duplicates differing by case possible |
| findByDepartment, findByDepartmentAndEnabled | department(,enabled) | none | `{department:1, staffId:1}` | small collection |
| findByRole | role | none | optional `{role:1}` | small collection |

## workflow_logs
| Method | Existing | Proposed |
|---|---|---|
| findByWfCode / exists | unique `wfCode` (declared) | — |
| findByDocumentId | `idx_wf_doc_updated` ✔ | — |
| findByStatus | `idx_wf_status_updated` ✔ | — |
| findByStatus…UpdatedAt range | `idx_wf_status_updated` ✔ | — |
| findByToDepartmentAndStatus | none | `{toDepartment:1, status:1, updatedAt:-1}` |

## audit_logs
| Method | Existing | Proposed | Risk |
|---|---|---|---|
| findByEventId | unique `eventId` (declared) | — | |
| findByTargetEntityAndTargetId | `idx_audit_target_ts` (targetId prefix) | optionally `{targetEntity:1,targetId:1,timestamp:-1}` | `targetEntity` is residual filter |
| findByActorId (+range) | `idx_audit_actor_ts` ✔ | — | |
| findByTimestamp range | single-field `timestamp` (declared) | — | sort `timestamp desc` uses the index backwards; `eventId` tie-breaker is not indexed |

Redundancy notes: `{department:1,createdAt:-1}` makes the plain `department` prefix scan unnecessary; do not add `{department:1}` separately. Audit collection grows fastest — avoid adding more indexes than listed (write amplification, Atlas M0 512 MiB).
