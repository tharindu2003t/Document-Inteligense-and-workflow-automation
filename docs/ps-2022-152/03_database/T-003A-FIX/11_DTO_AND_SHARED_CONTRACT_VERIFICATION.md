# 11 — DTO AND SHARED CONTRACT VERIFICATION (`T-003A-FIX`)

- **Preserved Contracts**: `DocumentIngestionService`, `DocumentIngestionCommand`, `DocumentIngestionResult`, `ApiErrorResponse`, `HealthResponse`, `OcrBoundingBox`, `Audited` — zero breaking signature changes.
- **DB DTOs Verified**: `UserSummaryDto` (no `passwordHash`), `DocumentSummaryDto` & `DocumentDetailDto` (no `storageRef`, no raw `extractedText`), `DocumentFilterCriteria` (`@Size(max=100) query`), `WorkflowLogDto`, `AuditLogDto`.
- **Search & Filter Protections Planned for `T-003B`**: Pagination (`Pageable` max page size), escaped regex / text index (no raw user regex), department-scoped query enforcement, and whitelisted sort fields.
