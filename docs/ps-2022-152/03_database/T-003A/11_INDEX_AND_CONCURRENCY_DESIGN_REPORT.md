# 11 — INDEX AND CONCURRENCY DESIGN REPORT (`T-003A`)

## 1. Planned Index Metadata (`@Indexed` & `@CompoundIndex`)
| Collection | Index / Annotation | Fields & Order | Purpose |
|---|---|---|---|
| `users` | `@Indexed(unique=true)` | `staffId`, `email` | Unique staff/email lookup |
| `documents` | `@Indexed(unique=true)` | `documentCode`, `fileHash` | Business code & SHA-256 deduplication |
| `documents` | `idx_docs_dept_status_created` | `{'department': 1, 'status': 1, 'createdAt': -1}` | Department queue + status + newest-first sort |
| `workflow_logs` | `@Indexed(unique=true)` | `wfCode` | Workflow code lookup |
| `workflow_logs` | `idx_wf_doc_updated` | `{'documentId': 1, 'updatedAt': -1}` | Per-document workflow timeline |
| `workflow_logs` | `idx_wf_status_updated` | `{'status': 1, 'updatedAt': -1}` | Active/completed handoff filter |
| `audit_logs` | `@Indexed(unique=true)` / `@Indexed` | `eventId` (unique), `timestamp` | Event lookup & chronological export |
| `audit_logs` | `idx_audit_target_ts`, `idx_audit_actor_ts` | `targetId`/`actorId` + `timestamp: -1` | Target & actor audit trails |

## 2. Optimistic Locking (`@Version`)
- `DocumentEntity.version` (`@Version Long`) and `WorkflowLogEntity.version` (`@Version Long`, added in `T-003A-FIX`) detect conflicting concurrent updates when persisted via Spring Data MongoDB.
- **Note**: Actual Atlas index creation (`auto-index-creation: false`) and concurrent persistence verification are deferred to `T-003C` / `T-003E`.
