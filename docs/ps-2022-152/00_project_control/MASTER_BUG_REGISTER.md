# MASTER BUG REGISTER — DOCUMIND ENTERPRISE

| Bug ID | Discovered | Severity | Component | Description | Status | Resolution |
|---|---|---|---|---|---|---|
| BUG-001 | 2026-12-03 | Medium | Repository | Missing `.gitignore` file; untracked PDF and HTML files in workspace root. | RESOLVED (T-002) | `.gitignore` created and verified (`backend/target/` excluded). |
| BUG-002 | 2026-12-03 | High | Environment | `java`, `mvn`, `tesseract`, and `eng`/`sin`/`tam` `traineddata` are missing from `PATH`; `JAVA_HOME` points to JDK 24 instead of JDK 21. | PARTIALLY_RESOLVED (T-001B) | Temurin JDK 21.0.13.1+2 & Maven 3.9.16 installed in `C:\Users\banda\tools\` and User `JAVA_HOME`/`PATH` updated (IDE restart needed). Tesseract/Tessdata (Phase 05) & Atlas URI (Phase 03) deferred. |
| BUG-003 | 2026-12-03 | Low | Frontend Prototype | Intake channel card (line 2274) displays `POST /api/v2/ingest/webhook` while proposal specifies `/api/v1/`. | OPEN | Align during `PS/2022/219` REST integration phase (pending EDL-002 approval). |
| BUG-004 | 2026-12-03 | Medium | Frontend / Spec | Frontend `DOC-9001` uses `dept: "UNASSIGNED"` (`64%` OCR) while Proposal Tier 0 SpEL checks `#doc.dept == 'UNCLASSIFIED'`. | OPEN | Clarify rule per EDL-003 before Gatekeeper implementation. |
| BUG-005 | 2026-12-03 | Medium | Architecture Contract | Minor inconsistencies in `04_BACKEND_ARCHITECTURE_PLAN.md` & `06_TEAM_INTEGRATION_CONTRACT.md` (`staffId` vs `memberId`, missing `DEPT_REVIEWER` role, `ApiErrorResponse` schema, status enums). | OPEN (Documented) | Corrections proposed in `T-001A/05_CONTRACT_CONSISTENCY_REPORT.md` for Phase 02. |
| BUG-008 | 2026-12-03 | Low | Build / Windows OneDrive | `maven-clean-plugin` intermittently fails to delete `backend/target/maven-archiver` when OneDrive sync holds a lock. | OPEN (Workaround) | Run `.\mvnw.cmd verify` or pause OneDrive sync during `clean`. |
