# 11 — Workflow Log Repository Implementation Report

Source: [WorkflowLogRepository.java](file:///C:/Projects/DocuMind/backend/src/main/java/com/documind/enterprise/repository/WorkflowLogRepository.java) · `Repository<WorkflowLogEntity, String>`.

| Method (line) | Returns | Filter | Index |
|---|---|---|---|
| `save` 22, `findById` 24 | — | — | `_id` |
| `findByWfCode` 27, `existsByWfCode` 29 | `Optional`, `boolean` | `{wfCode}` | unique `wfCode` (declared) |
| `findByDocumentId` 32 | `Slice` | `{documentId}` | `idx_wf_doc_updated` ✔ |
| `findByStatus` 35 | `Slice` | `{status}` | `idx_wf_status_updated` ✔ |
| `findByToDepartmentAndStatus` 38 | `Slice` | `{toDepartment,status}` | proposed `{toDepartment:1, status:1, updatedAt:-1}` |
| `findByStatusAndUpdatedAtGreaterThanEqualAndUpdatedAtLessThan` 42 | `Slice` | `{status, updatedAt:{$gte,$lt}}` | `idx_wf_status_updated` ✔ |

## Decisions
- **Slice, not Page**: logs grow continuously; skipping the `count` query avoids an O(n) scan per request.
- **No one-document-one-workflow assumption**: `findByDocumentId` returns many; fixtures include two logs for the same document.
- `documentId` is the document's internal id; `documentCode` is also stored and could support a code-based query later (not added).
- Default sort `updatedAt desc, id desc` matches the declared compound indexes.
- Not implemented: execution, retries, transitions, transactions, per-step queries (steps are embedded, max 10).
