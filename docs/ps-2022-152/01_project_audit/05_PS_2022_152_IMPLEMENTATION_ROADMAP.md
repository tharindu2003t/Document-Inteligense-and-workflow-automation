# 05 — PS/2022/152 IMPLEMENTATION ROADMAP

| Phase | Prompt ID | Scope & Deliverables | Unblocks | Prerequisites |
|---|---|---|---|---|
| **01** | PROMPT 001 | Project Audit, Env Check, Architecture, Security, Test Plan, Team Contracts | Contract-level planning for `219` & `046` | Complete (Pending Approval) |
| **02** | PROMPT 002 | `.gitignore`, Maven `pom.xml` (Java 21, Spring Boot 3.3), Package Scaffold, Shared Models/DTOs/Exceptions, `@Audited` interface | **PS/2022/046** (`IMPLEMENTATION_READY` for Entities, DTOs, CRUD, AOP) | JDK 21 + Maven installed; Phase 01 approved |
| **03** | PROMPT 003 | MongoDB Atlas cluster config, `MongoTransactionManager`, Unique `fileHash` index, Seed data | **PS/2022/046** (Integration testing against Atlas) | Atlas URI & IP allowlist |
| **04** | PROMPT 004 | Dual-Portal JWT (`jjwt`), `JwtAuthFilter`, `SecurityConfig`, `BCryptPasswordEncoder`, Dept Isolation | **PS/2022/219** (`IMPLEMENTATION_READY` for Login & Auth headers) | Phase 02 & 03 |
| **05** | PROMPT 005 | Trilingual Tess4J OCR (`eng`, `sin`, `tam`), PDFBox rendering, Normalized Bounding Boxes | **PS/2022/219** (Verification Studio live data) | Tesseract 5 + `eng`/`sin`/`tam` tessdata |
| **06** | PROMPT 006 | SHA-256 Deduplication (`409 Conflict`) & Smart Gatekeeper Tier 0 Auto-Reject | **PS/2022/219** (Intake upload & duplicate UI) & **PS/2022/046** (Watchers pipeline) | Phase 03 & 05 |
| **07** | PROMPT 007 | Weighted HR ATS Scoring Engine (50/30/20, 70% threshold) | **PS/2022/219** (HR tab live scoring) | Phase 02 & 05 |
| **08** | PROMPT 008 | SpEL Tier 1–4 Approval Engine (`SimpleEvaluationContext`) | **PS/2022/219** (Finance Approvals tab) | Phase 06 |
| **09** | PROMPT 009 | Cross-Dept Workflow Engine, `@Transactional` Bulk Upload & Approve | **PS/2022/219** (Admin Workflow & Triage) | Phase 03 & 08 |
| **10** | PROMPT 010 | GitHub Actions CI/CD (`.github/workflows/ci.yml`) | Whole team PR validation | Phase 02–09 |
| **11** | PROMPT 011 | Full Acceptance, Security, Boundary & Regression Verification (`PS/2022/152`) | Final 12-min Demo Readiness | Phase 10 |
