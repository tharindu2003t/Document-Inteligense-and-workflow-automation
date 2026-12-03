# 05 — UPDATED MASTER ROADMAP (T-002A)

| Phase | Title | Lead & Parallel Tasks | Status |
|---|---|---|---|
| **Phase 01** | Project Audit and Environment Setup (`T-001`, `T-001A`, `T-001B`) | `PS/2022/152`: Audit, JDK 21 & Maven 3.9.16 setup | `VERIFIED` |
| **Phase 02** | Shared Backend Foundation (`T-002`) | `PS/2022/152`: Spring Boot 3.3.11 foundation, security baseline, shared contracts, `/api/v1/health` | `VERIFIED` |
| **Phase 02A** | Scope Revision and Workload Redistribution (`T-002A`) | `PS/2022/152`: ATS removal plan, DB/CI/Dedup ownership, parallel roadmap | `IN_PROGRESS` |
| **Phase 02B** | Verified GitHub Foundation Handover (`T-002B`) | `PS/2022/152`: Controlled commit & push to `PS-2022-152` / `develop` (awaiting approval) | `NOT_STARTED` |
| **Phase 03** | Complete MongoDB Database and Shared Contracts (`T-003`) | **152**: Atlas, 4 collections, repos, CRUD, indexes, txns. **Parallel (`219`)**: Health UI, `apiClient.js`, mock dashboard, CI workflow. **Parallel (`046`)**: SHA-256 util, watchers/AOP skeletons, classification rules. | `NOT_STARTED` |
| **Phase 04** | JWT Authentication and Security | **152**: Dual-portal JWT (`jjwt`), `OncePerRequestFilter`, RBAC. **Parallel (`219`)**: Login UI & token wiring. **Parallel (`046`)**: Auth API test cases. | `NOT_STARTED` |
| **Phase 05** | Trilingual OCR Engine | **152**: Tess4J (`eng`/`sin`/`tam`) + `OcrBoundingBox`. **Parallel (`219`)**: Studio overlay renderer. | `NOT_STARTED` |
| **Phase 06** | Smart Gatekeeper and Duplicate Detection | **046**: SHA-256 dedup (`409`) + Watchers. **152**: Gatekeeper Tier 0 (`<30%` / `UNCLASSIFIED` → `AUTO_REJECTED`). | `NOT_STARTED` |
| **Phase 07** | Intelligent Classification and Department Routing | **046**: Classification rules (incl. CV/job application → `HR`). **152**: Auto-routing engine (no candidate scoring/ranking). | `NOT_STARTED` |
| **Phase 08** | Dynamic Approval Engine | **152**: SpEL Tier 1–4 engine (`SimpleEvaluationContext`). **Parallel (`219`)**: Approval UI wiring. | `NOT_STARTED` |
| **Phase 09** | Cross-Department Workflow | **152**: Workflow engine & `@Transactional` bulk/approve. **Parallel (`046`)**: AOP `AuditLog` + CSV export. **Parallel (`219`)**: Workflow & Triage UI. | `NOT_STARTED` |
| **Phase 10** | Cloud Deployment and CI/CD | **219**: GitHub Actions CI/CD, dependency scanning, cloud deployment. | `NOT_STARTED` |
| **Phase 11** | Final Testing and Security Audit | **046**: System QA, API tests, CSV/ingestion tests. **152**: DB, security & core engine audit. **219**: Frontend tests. | `NOT_STARTED` |
| **Phase 12** | Final Integration and Team Handover | **ALL**: End-to-end verification & 12-minute live demo readiness. | `NOT_STARTED` |
