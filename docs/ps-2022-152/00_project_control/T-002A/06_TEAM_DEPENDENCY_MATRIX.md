# 06 — TEAM DEPENDENCY MATRIX (T-002A)

| Dep ID | Provider | Receiver | Required Interface | Expected Output | Acceptance Criteria | Readiness | Blockers | Earliest Handover |
|---|---|---|---|---|---|---|---|---|
| **DEP-01** | 152 | 219 | `GET /api/v1/health` + `ApiErrorResponse` | `200 OK` JSON / structured errors | `200 UP` & `401` JSON verified | `IMPLEMENTATION_READY` | `T-002B` Git push | Now (after `T-002B`) |
| **DEP-02** | 152 | 219 | `backend/mvnw`, `pom.xml` | Working Maven build | `./mvnw clean verify` passes in CI | `IMPLEMENTATION_READY` | `T-002B` Git push | Now (after `T-002B`) |
| **DEP-03** | 152 | 046 | `DocumentIngestionService`, `@Audited`, `domain/*` | Shared Java interfaces & enums | Compiles cleanly with `046` skeletons | `IMPLEMENTATION_READY` | `T-002B` Git push | Now (after `T-002B`) |
| **DEP-04** | 152 | 046 | `DocumentRepository`, `AuditLogRepository`, unique `fileHash` index | MongoDB Atlas persistence + `DuplicateKeyException` | `409 Conflict` on duplicate; `AuditLog` saved | `CONTRACT_READY` | Phase 03 (`T-003`) | Phase 03 |
| **DEP-05** | 152 | 219 | `/api/v1/auth/dept-signin`, `/admin-signin` | Signed JWT with `department` & `roles` | `200` JWT, `401`/`403` isolation | `CONTRACT_READY` | Phase 04 | Phase 04 |
| **DEP-06** | 152 | 219 | `OcrBoundingBox` in Document DTO | Extracted fields + 1-based page coords | Studio highlights dynamic regions | `CONTRACT_READY` | Phase 05 | Phase 05 |
| **DEP-07** | 152 | 046 | Gatekeeper Tier 0 + `DocumentIngestionServiceImpl` | End-to-end ingestion pipeline | Tier 0 rejects `<30%` / `UNCLASSIFIED` | `CONTRACT_READY` | Phase 05–06 | Phase 06 |
| **DEP-08** | 152 | 219 | `/api/v1/documents/**`, `/workflows/**` | Live approvals & cross-dept routing | End-to-end UI workflow passes | `CONTRACT_READY` | Phase 08–09 | Phase 08–09 |
