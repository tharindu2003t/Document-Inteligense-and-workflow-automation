# 10 — PHASE 03 DATABASE READINESS PLAN (T-002A)

- **Owner**: `PS/2022/152` (Exclusive Database Owner) | **Status**: `PLANNING_ONLY` (No DB provisioned)

## 1. Approved Collections (`4` Core Collections — `job_roles` Excluded)
1. **`users`**:
   - Fields: `id`, `staffId` (unique), `email` (`@Indexed(unique=true)`), `passwordHash` (BCrypt), `fullName`, `department` (`Department` enum), `roles` (`Set<UserRole>`), `enabled`, `createdAt`.
2. **`documents`**:
   - Fields: `id`, `documentCode` (`@Indexed(unique=true)`), `title`, `fileHash` (`@Indexed(unique=true)`, 64-char SHA-256), `department` (`@Indexed`), `channel` (`IntakeChannel`), `detectedLanguage` (`SupportedLanguage`), `ocrConfidence`, `extractedText`, `extractedFields` (with `OcrBoundingBox`), `totalAmount` (`BigDecimal`), `approvalTier`, `approvalStages`, `currentStageIndex`, `status` (`DocumentStatus` — `HR_SHORTLISTED`/`ATS_REJECTED` to be removed on approval), `uploadedBy`, `@Version` (optimistic locking), `createdAt`, `updatedAt`.
3. **`workflow_logs`**:
   - Fields: `id`, `wfCode`, `documentId` (`@Indexed`), `documentTitle`, `language`, `sourceChannel`, `fromDept`, `toDept`, `summary`, `status`, `steps` (`List<WorkflowStep>`), `updatedAt`.
4. **`audit_logs`**:
   - Fields: `id`, `timestamp` (`@Indexed`), `actorId`, `actorRole`, `department`, `action`, `targetEntity`, `targetId`, `details`, `requestId` (append-only).

## 2. Transactions, Constraints, Security & Free-Tier Limits
- **Transactions**: `MongoTransactionManager` wrapping multi-document bulk upload (`POST /api/v1/documents/bulk`) and approval handoff (`PATCH /api/v1/documents/{id}/approve`) updating `documents` + `workflow_logs` atomically.
- **Duplicate Detection Integration**: `PS/2022/152` provides `DocumentRepository.findByFileHash(String)` and `@Indexed(unique=true)` on `fileHash`; `PS/2022/046` handles `DuplicateKeyException` → `409 Conflict`.
- **Schema Validation & Access Control**: Bean Validation + MongoDB `$jsonSchema` where applicable; TLS-encrypted Atlas connection via `${MONGODB_URI}` env var; least-privilege DB user.
- **Free-Tier Constraints (MongoDB Atlas M0 — 512 MB)**: Store extracted text/metadata & bounding boxes in MongoDB, NOT raw multi-MB binary PDFs; cap `audit_logs` / `extractedText` sizes and use compound indexes judiciously.
- **Backup & Recovery**: Automated `mongodump` / Atlas snapshot export script & restore verification plan in Phase 03.
