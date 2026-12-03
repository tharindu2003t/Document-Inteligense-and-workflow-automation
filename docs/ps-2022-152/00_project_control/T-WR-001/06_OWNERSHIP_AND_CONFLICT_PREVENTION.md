# 06 — OWNERSHIP AND CONFLICT PREVENTION (T-WR-001)

To prevent Git merge conflicts across `PS-2022-152`, `PS-2022-219`, and `PS-2022-046`, each member owns strictly separated paths:

| Path / Package | Exclusive Owner | Read/Use Only (No Direct Edits Without Approval) |
|---|---|---|
| `backend/pom.xml`, `config/`, `security/`, `exception/`, `domain/`, `dto/common/`, `controller/HealthController.java` | **PS/2022/152** | `PS/2022/219`, `PS/2022/046` |
| `backend/.../model/`, `repository/`, `dto/db/`, `controller/HrJobController.java`, `ocr/`, `gatekeeper/`, `ats/`, `approval/`, `workflow/` | **PS/2022/152** | `PS/2022/046` (uses interfaces), `PS/2022/219` (consumes REST) |
| `backend/.../deduplication/`, `ingestion/` (`SharedFolderWatcher`, `ImapEmailWatcher`), `audit/AuditAspect.java`, `controller/AuditExportController.java` | **PS/2022/046** | `PS/2022/152` (owns `Audited.java` & `DocumentIngestionService.java` contracts) |
| `documind_enterprise_document_intelligence_governance_suite.html`, `frontend/`, `.github/workflows/ci.yml` | **PS/2022/219** | `PS/2022/152`, `PS/2022/046` |
| `docs/ps-2022-152/**` | **PS/2022/152** | `PS/2022/219`, `PS/2022/046` |

## Concurrency & Security Guardrails
1. **Duplicate Upload Race Prevention**: `PS/2022/046` computes SHA-256 and performs pre-check, while `PS/2022/152`'s MongoDB `@Indexed(unique = true)` on `fileHash` guarantees atomic `DuplicateKeyException` → `409 Conflict` under concurrent requests.
2. **CI/CD Secret Safety**: `PS/2022/219` must use GitHub Actions `${{ secrets.* }}` only and never modify `backend/src/**` business logic without `PS/2022/152` approval.
