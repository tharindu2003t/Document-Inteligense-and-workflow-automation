# 20 — REQUIREMENTS AND SCOPE IMPACT REPORT (T-003-PRE)

- **ATS Scope (`PROPOSED_SCOPE_REMOVAL`)**: Excluded from Phase 03 database schema (`job_roles` removed). `DocumentStatus.java` lines 14–15 (`HR_SHORTLISTED`, `ATS_REJECTED`) remain flagged for controlled removal after approval. Academic approval: `PENDING_ACADEMIC_APPROVAL`.
- **Preserved CV & Job Application Processing (`REQ-011A`)**: CVs/job apps are ingested, deduplicated (SHA-256), OCR-extracted, classified, Gatekeeper-validated, and routed to `HR` for human review + audit logging (never scored, ranked, or shortlisted).
- **Phase 03 Checkpoints (`T-003A`–`T-003E`)**:
  - `T-003A`: Schema, 4 `@Document` entities (`users`, `documents`, `workflow_logs`, `audit_logs`), validation, DB DTOs, lifecycle transitions.
  - `T-003B`: Spring Data `MongoRepository` interfaces, pagination contracts, test fixtures.
  - `T-003C`: Atlas M0 connectivity (`${MONGODB_URI}`), least-privilege user, IP allowlist, indexes (`fileHash` unique).
  - `T-003D`: CRUD services, `MongoTransactionManager`, `@Version` concurrency, `DuplicateKeyException` (`409`).
  - `T-003E`: Unit + real DB integration + security + index/txn + backup/restore tests.
