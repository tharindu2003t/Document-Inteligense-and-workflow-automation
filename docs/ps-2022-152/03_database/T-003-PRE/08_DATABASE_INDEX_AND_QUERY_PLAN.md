# 08 — DATABASE INDEX AND QUERY PLAN (T-003-PRE)

- **Task ID**: `T-003-PRE` | **Owner**: `PS/2022/152` | **Status**: `PLANNED`

| Collection | Index Name | Fields & Order | Unique | Supported Query |
|---|---|---|---|---|
| `users` | `idx_users_email_uq` | `{ email: 1 }` | **Yes** | Dept/Admin sign-in lookup |
| `users` | `idx_users_staff_uq` | `{ staffId: 1 }` | **Yes** | Staff/member ID lookup (`PS/2022/152`) |
| `documents` | `idx_docs_hash_uq` | `{ fileHash: 1 }` | **Yes** | Global SHA-256 deduplication (`409 Conflict`) |
| `documents` | `idx_docs_code_uq` | `{ documentCode: 1 }` | **Yes** | Direct `DOC-xxxx` inspector lookup |
| `documents` | `idx_docs_dept_status_created` | `{ department: 1, status: 1, createdAt: -1 }` | No | Paginated department queue & status filters |
| `workflow_logs` | `idx_wf_doc_updated` | `{ documentId: 1, updatedAt: -1 }` | No | Document workflow history |
| `workflow_logs` | `idx_wf_status_updated` | `{ status: 1, updatedAt: -1 }` | No | Admin active handoffs queue |
| `audit_logs` | `idx_audit_target_ts` | `{ targetId: 1, timestamp: -1 }` | No | Per-document audit trail |
| `audit_logs` | `idx_audit_actor_ts` | `{ actorId: 1, timestamp: -1 }` | No | Actor audit export & pagination |

- **Pagination**: All list endpoints must use Spring Data `Pageable` (`PageRequest.of(page, size)`); unbounded `findAll()` queries are prohibited.
