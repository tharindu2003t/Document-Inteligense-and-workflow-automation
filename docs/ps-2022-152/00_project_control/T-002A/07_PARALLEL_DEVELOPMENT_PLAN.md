# 07 — PARALLEL DEVELOPMENT PLAN (T-002A)

1. **Immediate (No Wait / Only `T-002B` Git Push)**:
   - `PS/2022/219`: Health API integration (`GET /api/v1/health`), `apiClient.js`, `ApiErrorResponse` handler, mock fixtures (excluding ATS), Trilingual UI & non-ATS dashboard planning, frontend test setup, GitHub Actions CI (`./mvnw clean verify`).
   - `PS/2022/046`: SHA-256 hashing utility & unit tests, `SharedFolderWatcher` & `ImapEmailWatcher` skeletons, `@Audited` `AuditAspect` skeleton (using mock/in-memory sink), document classification rule design (incl. CV/job application → `HR`), QA test fixtures.
2. **Requires Only Shared Contracts (Already in `T-002`)**:
   - Watcher → `DocumentIngestionService` integration, `@Audited` annotation usage, `OcrBoundingBox` UI overlay component.
3. **Requires Mock Implementations**:
   - `PS/2022/046` classification & dedup tests using mock `DocumentRepository` until Phase 03; `PS/2022/219` dashboard & Studio using mock JSON fixtures until Phases 04–09.
4. **Requires Database Connectivity (Phase 03)**:
   - `PS/2022/046` integration tests for `409 Conflict` unique index & `AuditLog` persistence.
5. **Requires JWT (Phase 04) / OCR (Phase 05) / Gatekeeper (Phase 06) / Workflow (Phase 09)**:
   - `PS/2022/219` progressive live wiring of Login, Studio, Intake, Approvals, and Cross-Dept Workflow.
