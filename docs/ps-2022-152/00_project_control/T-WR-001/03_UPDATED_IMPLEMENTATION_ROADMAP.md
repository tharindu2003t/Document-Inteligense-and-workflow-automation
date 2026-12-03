# 03 — UPDATED IMPLEMENTATION ROADMAP (T-WR-001)

| Phase | Owner | Scope & Deliverables | Unblocks |
|---|---|---|---|
| **01 / 01-A / 01-B** | PS/2022/152 | Project Audit, JDK 21 & Maven 3.9.16 Environment Remediation | `VERIFIED_READY` (Complete) |
| **02 (T-002)** | PS/2022/152 | Shared Backend Foundation, Maven Wrapper, Security Baseline, Health API | `VERIFIED` (Complete) |
| **03 (PROMPT 003)** | **PS/2022/152** | MongoDB Atlas, `@Document` Entities, Repositories, DB DTOs, Basic CRUD & HR Job Roles APIs, Unique `fileHash` Index, `@Transactional`, Backup/Restore & DB Tests | **PS/2022/046** (`IMPLEMENTATION_READY` for SHA-256 Dedup, AOP `AuditLog` persistence, Watchers) & **PS/2022/219** (HR Jobs UI) |
| **04 (PROMPT 004)** | PS/2022/152 | Dual-Portal JWT (`jjwt`) & Spring Security 6 (`OncePerRequestFilter`, BCrypt, Dept Isolation) | **PS/2022/219** (Live Auth & Protected APIs) |
| **05 (PROMPT 005)** | PS/2022/152 | Trilingual Tess4J OCR (`eng`, `sin`, `tam`) & Bounding Boxes | **PS/2022/219** (Verification Studio) |
| **06 (PROMPT 006)** | **PS/2022/046** (Dedup) + **PS/2022/152** (Tier 0) | SHA-256 Duplicate Detection (`409 Conflict` via `PS/2022/152` DB unique index) + Smart Gatekeeper Tier 0 Auto-Reject | **PS/2022/219** (Intake & Duplicate UI) |
| **07 (PROMPT 007)** | PS/2022/152 | Weighted HR ATS Scoring Engine (50/30/20, 70% cutoff) | **PS/2022/219** (HR ATS Tab) |
| **08 (PROMPT 008)** | PS/2022/152 | SpEL Tier 1–4 Dynamic Approval Engine | **PS/2022/219** (Finance Approvals) |
| **09 (PROMPT 009)** | PS/2022/152 | Cross-Dept Workflow Engine & `@Transactional` Bulk/Approve | **PS/2022/219** (Admin Workflow & Triage) |
| **10 (CI/CD)** | **PS/2022/219** | GitHub Actions CI/CD (`.github/workflows/ci.yml`), automated builds & integration pipelines | Whole team PR validation |
| **11 (QA & Demo)** | **PS/2022/046** (System QA/CSV/Watchers/AOP) + **PS/2022/152** (Core Engine Tests) | Full Acceptance, Security, Concurrency & 12-min Demo Readiness | Final Submission |
