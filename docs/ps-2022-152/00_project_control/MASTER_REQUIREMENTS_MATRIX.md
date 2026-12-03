# MASTER REQUIREMENTS MATRIX — DOCUMIND ENTERPRISE

**Source of Truth**: `DocuMind Enterprise Bilingual Project Proposal (2).pdf` (Pages 1–5)  
**Audit Date**: 2026-12-03  
**Legend**:
- **Category**: `A` Explicit Proposal Requirement | `B` Existing Implementation | `C` Missing Implementation | `D` Recommended Improvement | `E` Assumption Requiring Approval
- **Status**: `NOT_STARTED` | `IN_PROGRESS` | `BLOCKED` | `IMPLEMENTED` | `VERIFIED` | `APPROVED`

| Req ID | Page | Owner | Requirement Summary | Category | Current Status | Notes / Evidence |
|---|---|---|---|---|---|---|
| REQ-001 | P1 | ALL | Java 21, Spring Boot 4.1.3 (migrated from 3.3.11 per `EDL-008`), Spring Security 7, Spring Data MongoDB (Atlas), Tess4J (EN/SI/TA), Spring AOP, HTML5/CSS3/Vanilla JS | A, B, C | IN_PROGRESS | Migrated to Spring Boot `4.1.3` (`11/11` tests + live HTTP verified in `T-003-UPGRADE`); MongoDB, `jjwt`, Tess4J in Phases 03–05. |
| REQ-002 | P1 | PS/2022/152, PS/2022/046 | 4 Ingestion Channels: Web Upload, IMAP Email Watcher, Shared Folder Watcher, REST Webhook | A, B(UI), C(BE) | NOT_STARTED | UI prototype shows 4 channels; backend unimplemented. |
| REQ-003 | P2 | PS/2022/219 | One-click Trilingual UI Switcher (`EN`, `SI`, `TA`) | A, B | IMPLEMENTED (Prototype) | Present in `documind_enterprise_document_intelligence_governance_suite.html` via `I18N` & `setUiLang()`. |
| REQ-004 | P2 | PS/2022/219 | Role-Scoped Minimalist Sidebar (3–4 tabs per role), Dept Tiles, `⌘K` Command Bar, Dark/Light Theme | A, B | IMPLEMENTED (Prototype) | Present in HTML prototype with mock data. |
| REQ-005 | P2 | PS/2022/219 | Visual Dual-Pane Verification Studio & Slide-Over Inspector with field hover highlighting | A, B(Static), C(Dynamic) | IN_PROGRESS (Prototype) | Static invoice HTML highlights work; dynamic OCR bounding-box highlighting requires backend contract. |
| REQ-006 | P2 | PS/2022/152, PS/2022/046 | 5-Layer Clean RESTful Architecture (`Controller`, `DTO/Validation`, `Service/ServiceImpl`, `Repository`, `Model`) communicating exclusively via JSON | A, C | NOT_STARTED | Target of Phase 02 (`PROMPT 002`). |
| REQ-007 | P2–P3 | PS/2022/152 | Dual-Portal Stateless JWT Security: Dept Portal (`POST /api/v1/auth/dept-signin`) with `department` claim & Admin Portal (`POST /api/v1/auth/admin-signin`) restricted to `PS/2022/152`, `PS/2022/219`, `PS/2022/046` | A, B(Mock), C(BE) | NOT_STARTED | Prototype simulates login in JS; Spring Security 6 + `OncePerRequestFilter` + `BCryptPasswordEncoder` needed. |
| REQ-008 | P3 | PS/2022/152 | 4 Core MongoDB Collections (`users`, `documents`, `workflow_logs`, `audit_logs`), DB DTOs, CRUD, Indexes, Backup/Restore (`job_roles` excluded per `T-002A`) | A, B, C | IN_PROGRESS | `T-003A`: `@Document` entities, enums, Bean Validation & DB DTOs implemented (`16/16` tests); repos & Atlas in `T-003B`–`T-003E`. |
| REQ-009 | P3 | PS/2022/046 (Impl/Test), PS/2022/152 (Unique Index) | SHA-256 64-char `fileHash` calculation + `@Indexed(unique = true)` + `409 Conflict` duplicate rejection | A, C | NOT_STARTED | Dedup implementation & testing by `PS/2022/046`; DB unique index by `PS/2022/152`. |
| REQ-010 | P3 | PS/2022/152 | Multi-Document `@Transactional` operations for `POST /api/v1/documents/bulk` and `PATCH /api/v1/documents/{id}/approve` | A, C | NOT_STARTED | Requires MongoDB Atlas Replica Set for ACID transactions. |
| REQ-011 | P3 | N/A | HR Dynamic Job Requirements (`POST /api/v1/hr/jobs`) & Weighted ATS Screening (Skills 50% + Exp 30% + Edu 20%; `>=70%` `HR_SHORTLISTED`, `<70%` `ATS_REJECTED`) | A, C | PROPOSED_SCOPE_REMOVAL | Removed from active scope by project owner (`T-002A`); pending academic approval. |
| REQ-011A | P1, P3 | PS/2022/046 (Classif.), PS/2022/152 (OCR/Gatekeeper/Routing) | CV & Job Application Document Processing (Ingestion → Dedup → OCR → Classification → Gatekeeper → HR Routing → HR Review → Audit) | A, C | NOT_STARTED | Preserves CV document intelligence without scoring/ranking/shortlisting (`T-002A`). |
| REQ-012 | P3–P4 | PS/2022/152 | Trilingual Tess4J OCR (`eng`, `sin`, `tam`) + Smart Gatekeeper Tier 0 (`#doc.confidence < 30 || #doc.dept == 'UNCLASSIFIED'` → `AUTO_REJECTED`) | A, C | NOT_STARTED | Blocked locally until Tesseract & `eng`/`sin`/`tam` traineddata are installed. |
| REQ-013 | P4 | PS/2022/152 | SpEL Dynamic Approval Engine: Tier 1 (`status == 'EXTRACTED' && confidence < 90` → Dept Reviewer), Tier 2 (`total <= 50000` → Dept Manager), Tier 3 (`50000 < total <= 500000` → Dept Manager → Finance Head), Tier 4 (`total > 500000` → Manager → Finance → Director) | A, C | NOT_STARTED | Must use `SimpleEvaluationContext` (read-only) to prevent SpEL injection. |
| REQ-014 | P4 | PS/2022/152 | Cross-Department Workflow Engine | A, C | NOT_STARTED | Tracks handoffs across 6 departments (`HR`, `FINANCE`, `PROCUREMENT`, `LEGAL`, `OPERATIONS`, `IT`). |
| REQ-015 | P4 | PS/2022/219 | GitHub Actions CI/CD pipeline (`.github/workflows/ci.yml`), automated builds & integration pipelines | A, C | NOT_STARTED | Reassigned to `PS/2022/219` per `T-WR-001` (`EDL-006`). |
| REQ-016 | P5 | PS/2022/046 | Shared Folder Watcher (`WatchService`), IMAP Email Attachment Reader, `@Audited` Spring AOP logging, CSV Audit Export API, JUnit 5 & Postman QA | A, C | NOT_STARTED | Owned by `PS/2022/046`. |
