# 10 — Document Repository Implementation Report

Source: [DocumentRepository.java](file:///C:/Projects/DocuMind/backend/src/main/java/com/documind/enterprise/repository/DocumentRepository.java) · `Repository<DocumentEntity, String>`.

| Method (line) | Returns | Filter | Index |
|---|---|---|---|
| `save` 25, `findById` 27 | — | — | `_id` |
| `findByDocumentCode` 30 | `Optional` | `{documentCode}` | unique `documentCode` (declared) |
| `findByFileHash` 36 | `Optional` | `{fileHash}` | unique `fileHash` (declared) |
| `existsByDocumentCode` 38 / `existsByFileHash` 40 | `boolean` | same | same |
| `findByDepartment` 42 | `Page` | `{department}` | prefix of `idx_docs_dept_status_created` |
| `findByDepartmentAndStatus` 44 | `Page` | `{department,status}` | `idx_docs_dept_status_created` (sort `createdAt` desc ideal) |
| `findByDepartmentAndDetectedLanguage` 46 | `Page` | `{department,detectedLanguage}` | proposed `{department:1, detectedLanguage:1, createdAt:-1}` |
| `findByDepartmentAndCategory` 49 | `Page` | `{department,category}` | proposed `{department:1, category:1, createdAt:-1}` |
| `findByDepartmentAndCreatedAtGreaterThanEqualAndCreatedAtLessThan` 53 | `Page` | `{department, createdAt:{$gte,$lt}}` | `idx_docs_dept_status_created` (department prefix, `status` skipped → partial); proposed `{department:1, createdAt:-1}` |
| `findByStatus` 57 | `Page` | `{status}` | proposed `{status:1, createdAt:-1}` |
| `findManualTriageQueue` 65 | `Page` (default method) | `findByStatus(NEEDS_ROUTING)` | same |

## Lookup distinctions
Internal id (`findById`) vs public `documentCode` vs `fileHash`. Future users: download/detail services (id or code), ingestion duplicate check (hash). **A successful lookup never authorises access**; services must check role + department.

## fileHash / duplicates
Entity enforces `^[a-f0-9]{64}$` (lowercase); callers must lowercase before querying. `existsByFileHash` is a *check-then-act* helper and cannot stop two concurrent ingestions: T-003C must create the unique index; the ingestion service must catch `DuplicateKeyException` → HTTP 409 + audit event. No hashing or rejection code was written.

## Deliberately deferred
- `uploadedBy` listing and `originalFilename` search (no supporting index; wildcard/regex search rejected per §29).
- `DocumentFilterCriteria.query` free-text field has **no repository support yet** — see report 14.
- Date-range with status; department + document code (redundant with unique lookup).
