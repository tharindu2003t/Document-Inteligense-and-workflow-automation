# MASTER ENGINEERING PROTOCOL — DOCUMIND ENTERPRISE

- **Project**: DocuMind Enterprise — Trilingual Intelligent Document Processing and Workflow Automation
- **Academic Module**: COSC 32133 / BECS 32263
- **Project Owner**: PS/2022/152 (Project Lead, Core AI & Cloud Architect)
- **Assigned Branch**: `PS-2022-152`
- **Team Members**:
  - `PS/2022/152` — Core Backend, Trilingual Tess4J OCR, SHA-256 Deduplication, Gatekeeper, HR ATS, SpEL Approval Engine, Cross-Dept Workflow, Dual-Portal JWT & Spring Security 6, MongoDB Atlas, `@Transactional`, GitHub Actions CI/CD
  - `PS/2022/219` — Trilingual Frontend UI (EN/SI/TA), Department Tiles, `⌘K` Quick Search, Slide-Over Document Inspector, Dark/Light Theme, Dual-Pane Verification Studio, Frontend REST `fetch()` Integration
  - `PS/2022/046` — MongoDB `@Document` Entities, Bean Validation DTOs, Basic CRUD & HR Job Roles APIs, Shared Folder Watcher (`WatchService`), IMAP Email Ingestion, `@Audited` Spring AOP Logging, CSV Audit Export, Unit Testing & Documentation

## 1. Non-Negotiable Engineering Standards
1. **Source of Truth**: `DocuMind Enterprise Bilingual Project Proposal (2).pdf` is the authoritative specification for requirements, tech stack, business rules, and ownership.
2. **Ownership Boundaries**: `PS/2022/152` may define shared interfaces, schemas, contracts, and architecture to unblock `PS/2022/219` and `PS/2022/046`, but must not implement another member's assigned features without explicit approval.
3. **Truthfulness & Evidence**: Never fabricate test results, completion claims, or environment checks. Record skipped/blocked tests explicitly.
4. **Security-First**: Never bypass security checks, disable tests, hardcode secrets, or evaluate untrusted user input as SpEL expressions.
5. **12 Mandatory Quality Gates** (for every future implementation phase):
   1. Requirement traceability
   2. Successful compilation
   3. Unit testing
   4. Integration testing
   5. Negative testing
   6. Boundary-value testing
   7. Regression testing
   8. Security testing
   9. Dependency review
   10. Code review
   11. Documentation review
   12. Human approval

## 2. Documentation & Evidence Structure
All engineering evidence for `PS/2022/152` lives under `docs/ps-2022-152/`:
- `00_project_control/` — Master protocol, requirements matrix, tracker, decision log, bug register, handover register, prompt history
- `01_project_audit/` — Phase 01 audit & planning deliverables
- `02_backend_foundation/` through `12_team_handover/` — Phase-specific implementation, file change, test execution, bug fix, security review, technical explanation, and handover reports using unique Task IDs (e.g., `T-001`, `T-002`).

## 3. Task Lifecycle States
`NOT_STARTED` → `IN_PROGRESS` → `IMPLEMENTED` → `VERIFIED` → `APPROVED` (or `BLOCKED` if an external/tool blocker prevents progress).

## 4. Team Handover Readiness States
`NOT_READY` → `CONTRACT_READY` → `IMPLEMENTATION_READY` → `VERIFIED_READY`.
