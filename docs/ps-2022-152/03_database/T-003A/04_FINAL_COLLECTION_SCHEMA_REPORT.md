# 04 — FINAL COLLECTION SCHEMA REPORT (`T-003A`)

- **Approved Architecture (`EDL-010`)**: Exactly **4 MongoDB collections** (`users`, `documents`, `workflow_logs`, `audit_logs`). No `job_roles` collection (`EDL-007`).

| # | Collection | Entity Class | `@Id` | `@Version` | Key Embedded / Bounded Structures |
|---|---|---|---|---|---|
| 1 | `users` | `UserEntity` | `id` | No | `roles` (`Set<UserRole>`, 1..7) |
| 2 | `documents` | `DocumentEntity` | `id` | `version` | `OcrData` (`extractedText <= 200,000`, `extractedFields <= 50`), `ApprovalState` (`stages <= 5`, `decisions <= 5`) |
| 3 | `workflow_logs` | `WorkflowLogEntity` | `id` | `version` (`T-003A-FIX`) | `steps` (`List<WorkflowStep>`, 1..10) |
| 4 | `audit_logs` | `AuditLogEntity` | `id` | No (append-oriented) | `safeMetadata` (`Map<String, String>`, <= 20 entries, key <= 64, val <= 512) |

## Schema Integrity Notes
- All collections store UTF-8 text and `Instant` (UTC) timestamps.
- Binary files are **never** stored in MongoDB (protecting the `16 MiB` BSON limit and `512 MiB` Atlas M0 quota); `DocumentEntity.storageRef` points to controlled local storage.
