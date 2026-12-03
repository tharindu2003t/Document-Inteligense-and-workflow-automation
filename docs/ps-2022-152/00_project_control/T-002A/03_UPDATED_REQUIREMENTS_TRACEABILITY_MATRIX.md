# 03 — UPDATED REQUIREMENTS TRACEABILITY MATRIX (T-002A)

**Note**: Historical requirements are preserved; removed ATS scope is marked `PROPOSED_SCOPE_REMOVAL`.

| Req ID | Page | Owner | Requirement Summary | Status |
|---|---|---|---|---|
| REQ-001 | P1 | ALL | Java 21, Spring Boot 3.3, Spring Security 6, MongoDB Atlas, Tess4J (`EN`/`SI`/`TA`), Spring AOP, HTML5/CSS3/JS | `IN_PROGRESS` (Phase 02 `VERIFIED`) |
| REQ-002 | P1 | PS/2022/152, PS/2022/046 | 4 Ingestion Channels (Web Upload, IMAP Email, Shared Folder, REST Webhook) | `NOT_STARTED` |
| REQ-003 | P2 | PS/2022/219 | Trilingual UI (`EN`/`SI`/`TA`) | `IMPLEMENTED (Mockup)` |
| REQ-004 | P2 | PS/2022/219 | Role-Scoped Sidebar, Dept Tiles, `⌘K` Search, Dark/Light Theme | `IMPLEMENTED (Mockup)` |
| REQ-005 | P2 | PS/2022/219, PS/2022/152 | Dual-Pane Verification Studio & Slide-Over Inspector (with `OcrBoundingBox`) | `IN_PROGRESS` (`OcrBoundingBox` contract done) |
| REQ-006 | P2 | PS/2022/152 | 5-Layer Clean RESTful Architecture (`/api/v1/**`) | `IN_PROGRESS` (Foundation `VERIFIED`) |
| REQ-007 | P2–P3 | PS/2022/152 | Dual-Portal Stateless JWT & RBAC (`dept-signin`, `admin-signin`, BCrypt) | `NOT_STARTED` (Phase 04) |
| REQ-008 | P3 | **PS/2022/152** | MongoDB Collections (`users`, `documents`, `workflow_logs`, `audit_logs`); `job_roles` excluded | `NOT_STARTED` (Phase 03) |
| REQ-009 | P3 | **PS/2022/046** (Impl/Test), **PS/2022/152** (DB Unique Index) | SHA-256 `fileHash` + `@Indexed(unique = true)` + `409 Conflict` | `NOT_STARTED` (Phase 06) |
| REQ-010 | P3 | PS/2022/152 | Multi-Document `@Transactional` (`bulk` & `approve`) | `NOT_STARTED` (Phase 03/09) |
| REQ-011 | P3 | N/A | Dedicated ATS Engine, Job Vacancy CRUD, Candidate Scoring (50/30/20, 70% cutoff), Shortlisting | **`PROPOSED_SCOPE_REMOVAL`** (Pending Academic Approval) |
| REQ-011A | P1, P3 | PS/2022/046 (Classif.), PS/2022/152 (OCR/Gatekeeper/Routing) | **Preserved CV & Job Application Processing**: Ingestion → Dedup → OCR → Classification → Gatekeeper → HR Dept Routing → HR Review → Audit | `NOT_STARTED` (Phases 05–07) |
| REQ-012 | P3–P4 | PS/2022/152 | Trilingual Tess4J OCR (`eng`, `sin`, `tam`) + Smart Gatekeeper Tier 0 (`<30%` or `UNCLASSIFIED` → `AUTO_REJECTED`) | `NOT_STARTED` (Phases 05–06) |
| REQ-013 | P4 | PS/2022/152 | SpEL Dynamic Approval Engine (Tiers 1–4) | `NOT_STARTED` (Phase 08) |
| REQ-014 | P4 | PS/2022/152 | Cross-Department Workflow Engine | `NOT_STARTED` (Phase 09) |
| REQ-015 | P4 | **PS/2022/219** | GitHub Actions CI/CD, Dependency Scanning & Cloud Deployment | `NOT_STARTED` (Phase 10) |
| REQ-016 | P5 | PS/2022/046 | Folder Watcher, IMAP Ingestion, Classification Rules, AOP Audit, CSV Export, API/System QA | `NOT_STARTED` (Phases 06–11) |
