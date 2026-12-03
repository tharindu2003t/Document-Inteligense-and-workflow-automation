# 12 — SHARED CONTRACT AND DTO REPORT (`T-003A`)

## 1. Preserved Shared Contracts
- `DocumentIngestionService`, `DocumentIngestionCommand`, `DocumentIngestionResult` (`com.documind.enterprise.ingestion`)
- `ApiErrorResponse`, `HealthResponse`, `OcrBoundingBox` (`com.documind.enterprise.dto.common`)
- `Audited` (`com.documind.enterprise.audit`)

## 2. DB/API Projection DTOs (`com.documind.enterprise.dto.db`)
| DTO | Purpose | Sensitive Data Excluded |
|---|---|---|
| `UserSummaryDto` | User profile & role/dept projection | `passwordHash` |
| `DocumentSummaryDto` | Queue, records search, CSV export | `storageRef`, raw `ocrData` |
| `DocumentDetailDto` | Verification Studio & Inspector | `storageRef`, raw `extractedText` |
| `DocumentFilterCriteria` | Department, language, status, `@Size(max=100) query` | N/A (input filter) |
| `WorkflowLogDto` | Cross-department workflow handoffs | Internal DB metadata |
| `AuditLogDto` | Audit history & CSV export | Internal DB `id` |
