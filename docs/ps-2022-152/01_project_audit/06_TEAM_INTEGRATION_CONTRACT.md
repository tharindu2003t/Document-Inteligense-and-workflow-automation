# 06 — TEAM INTEGRATION CONTRACT

**Readiness Status**:
- **PS/2022/219 (`PS-2022-219`)**: `CONTRACT_READY` (REST API & JSON payload contracts defined; backend endpoints not yet implemented).
- **PS/2022/046 (`PS-2022-046`)**: `CONTRACT_READY` (MongoDB collection, DTO, `@Audited`, and ingestion service contracts defined; Maven scaffold pending Phase 02).

## 1. REST API Contract for PS/2022/219 (Frontend Integration)
All endpoints reside under `/api/v1` and return `application/json` (except CSV export). Authenticated requests MUST send `Authorization: Bearer <token>`.

### A. Dual-Portal Authentication (`PS/2022/152`)
1. `POST /api/v1/auth/dept-signin`
   - Request: `{ "email": "...", "password": "...", "department": "HR|FINANCE|PROCUREMENT|LEGAL|OPERATIONS|IT" }`
   - `200 OK`: `{ "token": "<jwt>", "expiresIn": 3600, "user": { "staffId": "...", "fullName": "...", "department": "FINANCE", "roles": ["DEPT_APPROVER"] } }`
   - `401 Unauthorized` / `403 Forbidden`: Invalid credentials or department mismatch.
2. `POST /api/v1/auth/admin-signin`
   - Request: `{ "memberId": "PS/2022/152|PS/2022/219|PS/2022/046", "password": "..." }`
   - `200 OK`: `{ "token": "<jwt>", "expiresIn": 3600, "user": { "staffId": "PS/2022/152", "fullName": "...", "department": "ALL", "roles": ["SYSTEM_ADMIN"] } }`

### B. Document Intake, Inspection & Verification (`PS/2022/152` + `PS/2022/046`)
1. `GET /api/v1/documents?dept={DEPT}&lang={ALL|EN|SI|TA}&q={search}` (`200 OK`) — Scoped by JWT `department` claim unless `SYSTEM_ADMIN`.
2. `POST /api/v1/documents` (`multipart/form-data`: `file`, `department`) → `201 Created` (returns `DocumentResponse` with `fileHash`, `detectedLanguage`, `ocrConfidence`, `extractedFields` + `boundingBox`, `approvalTier`, `status`) or `409 Conflict` (duplicate SHA-256) or `400 Bad Request`.
3. `POST /api/v1/documents/bulk` (`multipart/form-data`: `files[]`) → `201 Created` (`@Transactional`).
4. `POST /api/v1/ingest/webhook` (`application/json` or `multipart/form-data`) → `201 Created` / `409 Conflict`.
5. `PATCH /api/v1/documents/{id}/verify-fields` (Verification Studio lock) → `200 OK`.
6. `PATCH /api/v1/documents/{id}/approve` (`{ "decision": "APPROVED|REJECTED", "comment": "..." }`) → `200 OK` (`@Transactional`, updates document stage & `workflow_logs`).
7. `PATCH /api/v1/documents/{id}/route` (Admin Triage: `{ "department": "FINANCE" }`) → `200 OK`.

### C. HR Job Roles & ATS (`PS/2022/046` CRUD + `PS/2022/152` ATS)
1. `GET /api/v1/hr/jobs` → `200 OK` (`List<JobRoleResponse>`)
2. `POST /api/v1/hr/jobs` → `201 Created` / `400 Bad Request` (`{ "title": "...", "minExperienceYears": 3, "educationRequirement": "...", "requiredKeywords": ["Java 21", ...] }`)
3. `PUT /api/v1/hr/jobs/{id}` / `DELETE /api/v1/hr/jobs/{id}` → `200 OK` / `204 No Content`
4. `GET /api/v1/hr/candidates?jobRoleId={id}` → `200 OK` (returns ATS-scored CVs with `atsScore`, `matchedSkills`, `missingSkills`, `status`).

### D. Cross-Dept Workflow & Audit Export (`PS/2022/152` Workflow + `PS/2022/046` Audit)
1. `GET /api/v1/workflows?dept={ALL|DEPT}` (`SYSTEM_ADMIN` only) → `200 OK` (`List<WorkflowLogResponse>`)
2. `GET /api/v1/audit/export?dept={DEPT}` → `200 OK` (`text/csv`)

## 2. Backend Contract for PS/2022/046 (Models, Ingestion, AOP, QA)
- **Shared Ingestion Entrypoint**: `DocumentIngestionService.ingest(byte[] content, String filename, String contentType, IntakeChannel channel, String targetDept, String actorId)` — implemented by `PS/2022/152` (SHA-256, OCR, Gatekeeper, ATS, SpEL) and invoked by `PS/2022/046`'s `SharedFolderWatcher` and `ImapEmailWatcher`.
- **AOP Audit Contract**: `@Audited(action = "...", targetEntity = "...")` annotation defined in `com.documind.enterprise.aspect` so `PS/2022/046` can implement `AuditAspect` (`@AfterReturning` / `@Around`) writing immutable `AuditLog` documents to `audit_logs`.
- **Handover Trigger**: `PS/2022/046` becomes `IMPLEMENTATION_READY` immediately after Phase 02 (`PROMPT 002`) lands the Maven scaffold and shared interfaces. `PS/2022/219` becomes `IMPLEMENTATION_READY` per endpoint group as Phases 04–09 complete.
