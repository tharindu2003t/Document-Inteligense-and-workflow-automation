# 13 — Pagination and Safe Sorting Report

Sources: [SafePageRequest.java](file:///C:/Projects/DocuMind/backend/src/main/java/com/documind/enterprise/repository/query/SafePageRequest.java), [SortPolicy.java](file:///C:/Projects/DocuMind/backend/src/main/java/com/documind/enterprise/repository/query/SortPolicy.java), [UtcTimeRange.java](file:///C:/Projects/DocuMind/backend/src/main/java/com/documind/enterprise/repository/query/UtcTimeRange.java). Tests: `PaginationSortingAndRangeTest` (14).

> **All numeric limits are internal engineering development defaults for owner review — not approved production policy.**

| Parameter | Value | Behaviour |
|---|---|---|
| Page numbering | zero-based | |
| Default size | 20 | used when `size` null |
| Max size | 100 | > 100 → `IllegalArgumentException` (reject, not clamp) |
| Min size | 1 | 0 / negative rejected |
| Page index | 0 … 10 000 | negative / > 10 000 rejected (deep-pagination guard: skip cost grows with offset) |
| Date range | `[from, to)`, `from < to`, span ≤ 366 days | `UtcTimeRange` validates; nulls rejected |

## Page vs Slice
`Page` (extra `count`) for users and documents (UI needs totals); `Slice` for workflow/audit (growing, count too costly). Deep pagination with `skip` remains O(offset); cursor/range pagination is a future option.

## Sort allowlists (verified against entity properties)
| Collection | Allowed | Default | Tie-breaker |
|---|---|---|---|
| documents | `documentCode, createdAt, updatedAt, status, originalFilename` | `createdAt desc` | `id` |
| workflow_logs | `createdAt, updatedAt, status` | `updatedAt desc` | `id` |
| audit_logs | `timestamp, eventId` | `timestamp desc` | `id` |
| users | `staffId, createdAt` | `staffId asc` | `id` |

Unsupported field → exception (including `passwordHash`, `fileHash`, `storageRef`, `ocrData.extractedText`, `$where`, wrong case). `null` field → documented default. Tests assert sensitive names never appear in an allowlist.

## Limits of the helper
It builds a `Pageable`; repositories themselves still accept any `Pageable` (Spring Data interface contract). Services/controllers **must** construct it via `SafePageRequest`; a controller must never bind `Pageable` directly from the request. No controllers were added. `status` sorts by enum *string* order, not lifecycle order. Sort on a non-indexed field (`originalFilename`, `documentCode` combined with filters) can force in-memory sorts — measured performance is `NOT_VERIFIED` (no database).
