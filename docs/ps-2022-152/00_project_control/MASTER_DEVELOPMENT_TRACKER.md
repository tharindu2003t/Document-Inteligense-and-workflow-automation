# MASTER DEVELOPMENT TRACKER — DOCUMIND ENTERPRISE (PS/2022/152)

**Branch**: `PS-2022-152`  
**Last Updated**: 2026-12-03  
**Verified active project root (T-003B)**: `C:\Projects\DocuMind` (migrated from OneDrive on owner approval; original OneDrive copy retained, unmodified, not authoritative)

| Task ID | Phase | Task Name | Owner | Status | Evidence / Report Path |
|---|---|---|---|---|---|
| T-001 | Phase 01 | Project Audit, Environment Readiness & Architecture Planning | PS/2022/152 | IMPLEMENTED (Pending Approval) | `docs/ps-2022-152/01_project_audit/` |
| T-001A | Phase 01-A | Environment Remediation & Pre-Build Readiness | PS/2022/152 | VERIFIED (Superseded by T-001B) | `docs/ps-2022-152/01_project_audit/T-001A/` |
| T-001B | Phase 01-B | Authorized Environment Remediation (JDK 21 & Maven 3.9.16) | PS/2022/152 | VERIFIED | `docs/ps-2022-152/01_project_audit/T-001B/` |
| T-002 | Phase 02 | Shared Backend Foundation (Maven, Spring Boot 3.3, `.gitignore`, Shared Contracts, Exception Handling) | PS/2022/152 | VERIFIED | `docs/ps-2022-152/02_backend_foundation/T-002/` |
| T-WR-001 | Control | Approved Workload Redistribution (DB → 152, CI/CD → 219, SHA-256 Dedup → 046) | PS/2022/152 | VERIFIED (Pending Approval) | `docs/ps-2022-152/00_project_control/T-WR-001/` |
| T-002A | Phase 02A | Controlled Scope Revision (ATS Removal / CV Routing Preserved) & Parallel Planning | PS/2022/152 | VERIFIED (Pending Academic Approval) | `docs/ps-2022-152/00_project_control/T-002A/` |
| T-002B | Phase 02B | Verified GitHub Foundation Handover (Commit & Push to `PS-2022-152`/`develop`) | PS/2022/152 | VERIFIED (Handed off to T-002C) | `docs/ps-2022-152/00_project_control/T-002B/` |
| T-002C | Phase 02C | Authorized Commit, Push, PR & Parallel Activation (`T-002C-FINAL`) | PS/2022/152 | VERIFIED (PR #1 `f850f3e` merged; `origin/develop` worktree verified `11/11`; Parallel activation SUPERSEDED by Backend-First) | `docs/ps-2022-152/00_project_control/T-002C/` |
| T-003-PRE | Stage 03-PRE | Enterprise Database Architecture Preflight, Compatibility & Backend-First Planning | PS/2022/152 | VERIFIED (Approved via `5a8fd7a`) | `docs/ps-2022-152/03_database/T-003-PRE/` |
| T-003-UPGRADE | Stage 03-UPGRADE | Spring Boot `3.3.11` → `4.1.3` Migration & Regression Verification | PS/2022/152 | PARTIAL (11/11 & HTTP passed; CVE scan `NOT_VERIFIED`) | `docs/ps-2022-152/03_database/T-003-UPGRADE/` |
| T-003 | Phase 03 (`T-003A`–`T-003E`) | MongoDB Atlas, 4 Core Entities (`users`,`documents`,`workflow_logs`,`audit_logs`), Repositories, DB DTOs, CRUD, Unique Indexes, Transactions, Backup/Restore & DB Tests | PS/2022/152 | IN_PROGRESS (`T-003A-CLOSE` PARTIAL — `32/32` tests, isolated `clean verify` passed, `T-003B` `CONDITIONALLY_READY`) | `docs/ps-2022-152/03_database/T-003A-CLOSE/` |
| T-003B | Stage 03B | Repository Engineering (4 repositories, pagination/sort safeguards, synthetic fixtures, offline verification) | PS/2022/152 | PARTIAL (implementation + offline verification PASS: 64/64 tests, clean build, runtime; live DB query verification, CVE scan and Maven checksum NOT_VERIFIED; T-003C CONDITIONALLY_READY; awaiting owner review; NOT committed) | `docs/ps-2022-152/03_database/T-003B/` |
| T-004 | Phase 04 | Dual-Portal JWT Auth (`jjwt`) & Spring Security 6 (`OncePerRequestFilter`, BCrypt, Dept Isolation) | PS/2022/152 | NOT_STARTED | `docs/ps-2022-152/04_security/` |
| T-005 | Phase 05 | Trilingual Tess4J OCR (`eng`, `sin`, `tam`) & Bounding-Box Extraction | PS/2022/152 | NOT_STARTED | `docs/ps-2022-152/05_ocr/` |
| T-006 | Phase 06 | SHA-256 Deduplication (`409 Conflict`, PS/2022/046) & Smart Gatekeeper Tier 0 Auto-Reject (PS/2022/152) | PS/2022/046 & PS/2022/152 | NOT_STARTED | `docs/ps-2022-152/06_gatekeeper/` |
| T-007 | Phase 07 | Intelligent Classification (PS/2022/046, incl. CV → HR) & Automatic Department Routing (PS/2022/152) | PS/2022/046 & PS/2022/152 | NOT_STARTED | `docs/ps-2022-152/07_ats/` |
| T-008 | Phase 08 | SpEL Tier 1–4 Dynamic Approval Engine (`SimpleEvaluationContext`) | PS/2022/152 | NOT_STARTED | `docs/ps-2022-152/08_approval_engine/` |
| T-009 | Phase 09 | Cross-Department Workflow Engine & `@Transactional` Multi-Doc Operations | PS/2022/152 | NOT_STARTED | `docs/ps-2022-152/09_workflow/` |
| T-010 | Phase 10 | GitHub Actions CI/CD, Dependency Scanning & Cloud Deployment | PS/2022/219 | NOT_STARTED | `docs/ps-2022-152/10_devops/` |
| T-011 | Phase 11 | Final System Testing, Security Audit & QA (`046` System QA, `152` DB/Security, `219` FE) | ALL | NOT_STARTED | `docs/ps-2022-152/11_testing/` |
| T-012 | Phase 12 | Final Integration & Team Handover (12-Minute Live Demo) | ALL | NOT_STARTED | `docs/ps-2022-152/12_team_handover/` |
