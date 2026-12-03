# 09 — TRANSACTION AND CONSISTENCY PLAN (T-003-PRE)

- **Task ID**: `T-003-PRE` | **Owner**: `PS/2022/152` | **Status**: `PLANNED`

## 1. Single-Document Atomicity vs Multi-Document `@Transactional`
- **Single-Document Atomic**: User creation, single document metadata insert (protected by unique `fileHash` index), OCR field verification lock (`@Version` optimistic locking).
- **Multi-Document `@Transactional` (`MongoTransactionManager`)**:
  1. `POST /api/v1/documents/bulk` — All documents in batch persist atomically or roll back together.
  2. `PATCH /api/v1/documents/{id}/approve` — Updates `documents` (`currentStageIndex`, `status`, `@Version`) + inserts/updates `workflow_logs` atomically.
- **Atlas Requirement**: Atlas M0 runs a 3-node replica set, supporting multi-document ACID transactions.
- **Concurrency & Idempotency**: `@Version` prevents concurrent double-approval (`OptimisticLockingFailureException` → `409 Conflict`); unique `fileHash` index prevents concurrent duplicate uploads (`DuplicateKeyException` → `409 Conflict`).
- **Local File Consistency**: Write file to controlled storage before DB commit; if DB transaction rolls back, delete the newly written orphan file in a compensating cleanup hook.
