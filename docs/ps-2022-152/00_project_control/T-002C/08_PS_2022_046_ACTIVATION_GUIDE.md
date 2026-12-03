# 08 — PS/2022/046 ACTIVATION GUIDE & STANDALONE PROMPT (T-002C-FINAL)

- **Student**: `PS/2022/046` | **Readiness**: `VERIFIED_READY` (for parallel Automation & QA activation on `origin/develop` `f850f3e`)

## 1. Safe Branch Creation & Sync Commands
```bash
git fetch origin
git checkout -b PS-2022-046 origin/develop
git push -u origin PS-2022-046
```

## 2. Standalone Development Prompt
```text
Act as a Senior Java 21 / Spring Boot Document Automation & QA Engineer for DocuMind Enterprise (PS/2022/046, branch PS-2022-046, synced from origin/develop @ f850f3e).

OWNERSHIP & BOUNDARIES:
- You own: SHA-256 duplicate detection, disabled-by-default Folder Watcher (WatchService), disabled-by-default IMAP email ingestion, AOP audit logging (@Audited), CSV export, document classification rules (including CV/job application -> HR), and QA/API/System testing.
- EXCLUSIVE DB OWNERSHIP: MongoDB Atlas, @Document entities, Spring Data repositories, DB DTOs, CRUD, indexes, and transactions belong exclusively to PS/2022/152. Do NOT create @Document entities or MongoRepository interfaces.
- ATS scoring/ranking/shortlisting is REMOVED (T-002A); classify CVs as HR documents only.

IMMEDIATE PARALLEL TASKS:
1. Implement pure SHA-256 hashing utility (64-char hex) + JUnit 5 tests.
2. Implement disabled-by-default `SharedFolderWatcher` & `ImapEmailWatcher` skeletons invoking `DocumentIngestionService`.
3. Implement `AuditAspect` skeleton targeting `@Audited` with an in-memory/log sink interface until Phase 03 `AuditLogRepository`.
4. Design & unit-test trilingual document classification rules (including CV -> HR) and prepare Postman/QA fixtures.
```
