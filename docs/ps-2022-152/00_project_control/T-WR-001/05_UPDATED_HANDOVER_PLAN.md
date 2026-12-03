# 05 — UPDATED HANDOVER PLAN (T-WR-001)

## 1. PS/2022/219 (`PS-2022-219` — Frontend UX, REST Integration & CI/CD Lead)
- **Ready Now (After Git Push of Phase 02)**:
  1. Create `.github/workflows/ci.yml` running `cd backend && ./mvnw clean verify` on PRs and pushes to `develop` / `PS-*` branches (using GitHub Secrets only for any future env vars; never expose credentials).
  2. Integrate `GET /api/v1/health` and `apiClient.js` with `ApiErrorResponse` handling.
- **Awaiting Upstream**:
  - Phase 03 (`PS/2022/152`) for `/api/v1/hr/jobs`; Phase 04 (`PS/2022/152`) for `/api/v1/auth/**`; Phases 05–09 for OCR/Intake/Approvals/Workflow.

## 2. PS/2022/046 (`PS-2022-046` — Deduplication, Ingestion, AOP Audit, Export & QA Lead)
- **Ready Now (After Git Push of Phase 02)**:
  1. Implement `Sha256DeduplicationService` interface & pure SHA-256 hashing utility + unit tests (calculating 64-char hex digest from `byte[]` / `InputStream`), ready to plug into `PS/2022/152`'s Phase 03 `DocumentRepository` & unique index.
  2. Implement `AuditAspect` skeleton (`@Audited`), `SharedFolderWatcher`, and `ImapEmailWatcher` skeletons against `DocumentIngestionService`.
- **Awaiting Upstream**:
  - Phase 03 (`PS/2022/152`) for MongoDB `DocumentRepository`, `@Indexed(unique=true)` `fileHash` constraint, `AuditLogRepository`, and `MongoTransactionManager` to complete concurrent `409 Conflict` and persistence integration tests.
