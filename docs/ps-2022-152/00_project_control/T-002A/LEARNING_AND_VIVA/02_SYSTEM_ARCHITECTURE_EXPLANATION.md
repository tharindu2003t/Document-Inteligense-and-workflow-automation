# 02 — SYSTEM ARCHITECTURE EXPLANATION (සිංහල & English)

## 1. Updated Clean Ownership Boundaries
- **PS/2022/152 (Lead Architect, AI & Database)**: Spring Boot Core, MongoDB Atlas (`users`, `documents`, `workflow_logs`, `audit_logs` — 4 collections), Repositories, DB DTOs, CRUD, Indexes/Transactions, Trilingual OCR, Smart Gatekeeper, Auto-Routing, SpEL Approval Engine, Cross-Dept Workflow, JWT & RBAC.
- **PS/2022/219 (Frontend & DevOps)**: Trilingual UI, Dashboard (non-ATS), Verification Studio, REST `fetch()`, GitHub Actions CI/CD, Dependency Scanning, Cloud Deployment.
- **PS/2022/046 (Document Automation & QA)**: Folder Watcher, IMAP Ingestion, SHA-256 Duplicate Detection, Document Classification Rules, `@Audited` AOP Logging, CSV Export, System QA.
