# 04 — TEAM DEPENDENCY MATRIX (T-WR-001)

| Consumer | Task | Required Upstream Deliverable | Provider | Current Status |
|---|---|---|---|---|
| **PS/2022/046** | SHA-256 Duplicate Detection | `DocumentRepository.findByFileHash`, `@Indexed(unique=true)` on `fileHash`, `DuplicateDocumentException` (`409`) | PS/2022/152 (Phase 03) | `CONTRACT_READY` (Blocked on Phase 03) |
| **PS/2022/046** | `AuditAspect` Persistence | `AuditLog` entity & `AuditLogRepository` | PS/2022/152 (Phase 03) | `CONTRACT_READY` (AOP `@Audited` ready; DB blocked on Phase 03) |
| **PS/2022/046** | CSV Audit Export | `AuditLogRepository` / `DocumentRepository` query methods | PS/2022/152 (Phase 03) | `CONTRACT_READY` (Blocked on Phase 03) |
| **PS/2022/046** | Folder & IMAP Watchers | `DocumentIngestionService` interface (Ready) + implementation (Phases 05–09) | PS/2022/152 | `IMPLEMENTATION_READY` (Interface) |
| **PS/2022/219** | GitHub Actions CI/CD | `backend/mvnw`, `backend/pom.xml`, passing `.\mvnw.cmd clean verify` | PS/2022/152 (Phase 02) | `IMPLEMENTATION_READY` (Once pushed to Git) |
| **PS/2022/219** | Health & `apiClient.js` | `GET /api/v1/health`, `ApiErrorResponse` | PS/2022/152 (Phase 02) | `IMPLEMENTATION_READY` (Once pushed to Git) |
| **PS/2022/219** | HR Job Roles UI | `GET/POST/PUT/DELETE /api/v1/hr/jobs` | **PS/2022/152** (Phase 03) | `CONTRACT_READY` (Blocked on Phase 03) |
| **PS/2022/219** | Login, OCR, Dedup, ATS, Approvals, Workflow UI | Live endpoints from Phases 04–09 | PS/2022/152 & PS/2022/046 | `CONTRACT_READY` |
