# 06 — COLLECTION SCHEMA DESIGN (T-003-PRE)

- **Task ID**: `T-003-PRE` | **Owner**: `PS/2022/152` | **Status**: `PLANNED`

## 1. `users`
- **Purpose**: Corporate staff & system admin accounts. **Primary ID**: `id` (`ObjectId` / UUID string).
- **Required**: `staffId` (unique), `email` (unique, `@Email`), `passwordHash` (BCrypt), `fullName`, `department` (`Department`), `roles` (`Set<UserRole>`), `enabled` (`boolean`, default `true`), `createdAt`, `updatedAt`.
- **Example**: `{"staffId":"EMP-1001","email":"finance.mgr@example.com","passwordHash":"$2a$12$...","fullName":"Kamal Silva","department":"FINANCE","roles":["DEPT_MANAGER"],"enabled":true}`

## 2. `documents`
- **Purpose**: Core document metadata, storage pointer, OCR data, routing, and approval state.
- **Required**: `documentCode` (unique, `DOC-xxxx`), `fileHash` (unique, 64-char hex SHA-256), `originalFilename`, `mimeType`, `fileSizeBytes`, `storageRef`, `channel` (`IntakeChannel`), `department` (`Department`), `status` (`DocumentStatus`), `uploadedBy`, `version` (`@Version` `Long`), `createdAt`, `updatedAt`.
- **Embedded (`1:1` bounded)**: `ocrData` (`detectedLanguage`, `overallConfidence`, `extractedText` capped/UTF-8, `extractedFields` map with `originalValue`, `verifiedValue`, `confidence`, `OcrBoundingBox`), `approvalState` (`tier`, `totalAmount`, `stages`, `currentStageIndex`, `decisions` bounded list).
- **Note**: Never expose internal `@Document` entities directly in REST responses; map to response DTOs.

## 3. `workflow_logs`
- **Purpose**: Cross-department transfer & step history (referenced by `documentId`, preventing unbounded arrays in `documents`).
- **Required**: `wfCode` (unique), `documentId` (indexed), `documentCode`, `fromDept`, `toDept`, `summary`, `status`, `steps` (bounded list), `createdAt`, `updatedAt`.

## 4. `audit_logs`
- **Purpose**: Append-oriented security & compliance events (referenced by `targetId`, `actorId`).
- **Required**: `eventId`, `timestamp` (indexed), `actorId`, `actorRole`, `department`, `action`, `targetEntity`, `targetId`, `outcome`, `requestId`, `safeMetadata` (no passwords/tokens/raw CV PII).
