# 02 — REQUIREMENTS TRACEABILITY MATRIX

**Source Document**: `DocuMind Enterprise Bilingual Project Proposal (2).pdf`  
**Classification**:
- **A**: Explicit proposal requirement
- **B**: Existing implementation (UI prototype only)
- **C**: Missing implementation (Backend / DevOps / Integration)
- **D**: Recommended engineering improvement
- **E**: Assumption requiring human approval

| ID | Page | Requirement | Owner | Class | Gap / Action Required |
|---|---|---|---|---|---|
| RTM-01 | P1 | Stack: Java 21, Spring Boot 3.3, Spring Security 6 (`jjwt`), Spring Data MongoDB (Atlas), Trilingual Tess4J (`EN`/`SI`/`TA`), Spring AOP, HTML5/CSS3/Vanilla JS | ALL | A, C | Initialize Maven project with exact versions; resolve local JDK 24 vs Java 21 mismatch. |
| RTM-02 | P1 | 4 Ingestion Channels: Web Upload, IMAP Email Watcher, Shared Folder Watcher, REST Webhook | PS/2022/152 (Web/Webhook), PS/2022/046 (IMAP/Folder) | A, B(UI), C(BE) | Implement `/api/v1/documents` & `/api/v1/ingest/webhook` (152) and `WatchService` & IMAP reader (046). |
| RTM-03 | P2 | One-click `EN`/`SI`/`TA` UI Switcher, Role-Scoped Sidebar, Dept Tiles, `⌘K` Search, Dark/Light Theme | PS/2022/219 | A, B | Existing in HTML prototype; wire to live REST APIs. |
| RTM-04 | P2 | Dual-Pane Verification Studio & Slide-Over Inspector with field hover highlight | PS/2022/219 (UI), PS/2022/152 (OCR BBox) | A, B(Static), C | Add normalized OCR bounding-box metadata in `Document` response DTO (D/E). |
| RTM-05 | P2 | 5-Layer REST Architecture (`Controller`, `DTO/Bean Validation`, `Service/ServiceImpl`, `Repository`, `Model`) | PS/2022/152, PS/2022/046 | A, C | Scaffold clean package structure in Phase 02. |
| RTM-06 | P2–P3 | Dual-Portal Auth: `POST /api/v1/auth/dept-signin` (`department` claim) & `POST /api/v1/auth/admin-signin` (`PS/2022/152`, `219`, `046` only) | PS/2022/152 | A, B(Mock), C | Implement `JwtAuthFilter` (`OncePerRequestFilter`), `BCryptPasswordEncoder`, `@PreAuthorize`. |
| RTM-07 | P3 | 5 MongoDB Collections: `users`, `job_roles`, `documents`, `workflow_logs`, `audit_logs` | PS/2022/046 (Entities), PS/2022/152 (Atlas/Contracts) | A, C | Define shared `@Document` contracts; provision MongoDB Atlas cluster. |
| RTM-08 | P3 | SHA-256 64-char `fileHash` + `@Indexed(unique = true)` + `409 Conflict` | PS/2022/152 | A, C | Compute SHA-256 from byte stream before persistence; handle `DuplicateKeyException`. |
| RTM-09 | P3 | Multi-Doc `@Transactional` for `POST /api/v1/documents/bulk` and `PATCH /api/v1/documents/{id}/approve` | PS/2022/152 | A, C | Configure `MongoTransactionManager` against Atlas Replica Set. |
| RTM-10 | P3 | HR Job Criteria (`POST /api/v1/hr/jobs`) & ATS Scoring (`Skills 50% + Exp 30% + Edu 20%`; `>=70%` `HR_SHORTLISTED`, `<70%` `ATS_REJECTED`) | PS/2022/046 (CRUD), PS/2022/152 (ATS) | A, C | Implement weighted scorer service and boundary tests at 69.9%, 70.0%, 70.1%. |
| RTM-11 | P3–P4 | Trilingual Tess4J OCR (`eng`, `sin`, `tam`) + Tier 0 Gatekeeper (`#doc.confidence < 30 \|\| #doc.dept == 'UNCLASSIFIED'` → `AUTO_REJECTED`) | PS/2022/152 | A, C, E | Clarify `UNCLASSIFIED` vs `UNASSIGNED` triage behavior (EDL-003). |
| RTM-12 | P4 | SpEL Tier 1–4 Approval Engine (`Tier 1`: `<90%` conf; `Tier 2`: `<=50,000`; `Tier 3`: `50,000–500,000`; `Tier 4`: `>500,000`) | PS/2022/152 | A, C | Evaluate via `SimpleEvaluationContext` (read-only); enforce sequential multi-level sign-off. |
| RTM-13 | P4 | Cross-Department Workflow Engine | PS/2022/152 | A, C | Track `workflow_logs` across 6 departments with atomic state transitions. |
| RTM-14 | P4 | GitHub Actions CI/CD (`.github/workflows/ci.yml`) | PS/2022/152 | A, C | Maven build + unit/integration tests + security/dependency checks on PR/push. |
| RTM-15 | P5 | `@Audited` Spring AOP logging, CSV Audit Export API, JUnit 5 & Postman QA | PS/2022/046 | A, C | Define `@Audited` annotation contract; `PS/2022/046` implements aspect, export, and QA suite. |
