# 02 — UPDATED RESPONSIBILITY MATRIX (T-WR-001)

| Component / Deliverable | Previous Owner | New Approved Owner | Coordination / Constraint |
|---|---|---|---|
| System Architecture & Shared Contracts | PS/2022/152 | **PS/2022/152** | Unchanged |
| MongoDB Atlas, Schema, `@Document` Entities, Repositories, DB DTOs, CRUD & HR Job Roles API | PS/2022/046 (Entities/DTOs/CRUD) / PS/2022/152 (Atlas) | **PS/2022/152** | Full DB ownership, uniqueness constraints, `@Transactional`, backup/restore, DB tests |
| Trilingual Tess4J OCR (`eng`/`sin`/`tam`), Gatekeeper Tier 0, HR ATS, SpEL Tier 1–4, Cross-Dept Workflow | PS/2022/152 | **PS/2022/152** | Unchanged |
| Dual-Portal JWT & Spring Security 6 | PS/2022/152 | **PS/2022/152** | Unchanged |
| SHA-256 Duplicate Detection Implementation & Testing (`409 Conflict`) | PS/2022/152 | **PS/2022/046** | Uses `DocumentRepository` / unique index provided by `PS/2022/152`; coordinates race conditions |
| Shared Folder Watcher (`WatchService`), IMAP Email Watcher, `@Audited` AOP, CSV Audit Export, QA | PS/2022/046 | **PS/2022/046** | Uses DB & ingestion interfaces from `PS/2022/152` |
| Trilingual Frontend UI, Dept Tiles, `⌘K`, Inspector, Dark/Light Theme, Verification Studio, REST `fetch()` | PS/2022/219 | **PS/2022/219** | Unchanged |
| GitHub Actions CI/CD, Automated Builds & Integration Pipelines | PS/2022/152 | **PS/2022/219** | Must not expose deployment secrets or alter backend business logic without approval |
