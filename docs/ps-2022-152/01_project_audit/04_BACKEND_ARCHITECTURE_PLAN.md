# 04 — BACKEND ARCHITECTURE PLAN

**Stack**: Java 21, Spring Boot 3.3.x, Spring Security 6 (`jjwt` 0.12.x), Spring Data MongoDB (Atlas), Tess4J 5.x (`eng`/`sin`/`tam`), Spring AOP, Lombok, JUnit 5 / Mockito / Testcontainers.

## 1. Proposed Maven Package Structure (`com.documind.enterprise`)
```text
src/main/java/com/documind/enterprise/
├── DocuMindApplication.java
├── config/                  # MongoConfig (TransactionManager, Index), SecurityConfig, CorsConfig, OcrConfig
├── security/                # JwtService, JwtAuthFilter (OncePerRequestFilter), UserPrincipal, DeptAccessGuard
├── controller/              # AuthController, DocumentController, HrController, WorkflowController, AuditController
├── dto/
│   ├── request/             # DeptSignInRequest, AdminSignInRequest, JobRoleRequest, ApprovalDecisionRequest, DeptRouteRequest
│   └── response/            # AuthResponse, DocumentResponse, OcrFieldBox, AtsScoreResponse, WorkflowLogResponse, ApiErrorResponse
├── service/                 # Interfaces: AuthService, OcrService, GatekeeperService, AtsScoringService, ApprovalEngineService, WorkflowService, DocumentService
│   └── impl/                # Implementations (*ServiceImpl)
├── repository/              # UserRepository, JobRoleRepository, DocumentRepository, WorkflowLogRepository, AuditLogRepository
├── model/                   # @Document entities: User, JobRole, DocumentRecord, WorkflowLog, AuditLog + Enums
├── aspect/                  # @Audited annotation (PS/2022/152 contract) & AuditAspect (PS/2022/046)
├── ingestion/               # SharedFolderWatcher, ImapEmailWatcher (PS/2022/046)
└── exception/               # GlobalExceptionHandler (@RestControllerAdvice), DuplicateDocumentException (409), etc.
```

## 2. 5-Layer Clean REST Architecture & API Versioning
- Base path: `/api/v1` (JSON exclusively, except `GET /api/v1/audit/export` returning `text/csv` and `POST /api/v1/documents` accepting `multipart/form-data`).
- Standard HTTP codes: `200 OK`, `201 Created`, `400 Bad Request`, `401 Unauthorized`, `403 Forbidden`, `404 Not Found`, `409 Conflict`, `413 Payload Too Large`, `415 Unsupported Media Type`.

## 3. MongoDB Collection Contracts & Indexes
1. `users`: `id`, `staffId`, `email` (`@Indexed(unique=true)`), `passwordHash` (BCrypt), `fullName`, `department` (`HR|FINANCE|PROCUREMENT|LEGAL|OPERATIONS|IT|ALL`), `roles` (`DEPT_OFFICER|DEPT_APPROVER|DEPT_MANAGER|FINANCE_HEAD|DIRECTOR|SYSTEM_ADMIN`), `enabled`.
2. `job_roles`: `id`, `title`, `minExperienceYears`, `educationRequirement`, `requiredKeywords` (`List<String>`), `department`, `active`.
3. `documents`: `id`, `documentCode` (`DOC-xxxx`), `title`, `fileHash` (`@Indexed(unique=true)`, 64-char SHA-256), `department` (`@Indexed`), `channel` (`WEB_PORTAL|IMAP_EMAIL|SHARED_FOLDER|WEBHOOK`), `detectedLanguage` (`EN|SI|TA`), `ocrConfidence` (double 0–100), `extractedText`, `extractedFields` (`Map<String, ExtractedField>` with `value`, `confidence`, `boundingBox`), `totalAmount` (`BigDecimal`), `atsScore` (`Double`), `matchedSkills`, `missingSkills`, `approvalTier` (`TIER_0`..`TIER_4`), `approvalStages`, `currentStageIndex`, `status`, `uploadedBy`, `createdAt`, `updatedAt`.
4. `workflow_logs`: `id`, `wfCode`, `documentId` (`@Indexed`), `documentTitle`, `language`, `sourceChannel`, `fromDept`, `toDept`, `summary`, `status`, `steps` (`List<WorkflowStep>`), `updatedAt`.
5. `audit_logs`: `id`, `timestamp` (`@Indexed`), `actorId`, `actorRole`, `department`, `action`, `targetEntity`, `targetId`, `details`, `ipAddress` (append-only via AOP).

## 4. Core Engines (PS/2022/152)
- **OCR Architecture**: Validate magic bytes + MIME (`PDF`, `PNG`, `JPEG`) → PDFBox renders PDF pages at 300 DPI if PDF → Tess4J (`eng+sin+tam`) extracts text, mean word confidence, language detection, and normalized bounding boxes (`x, y, w, h` %).
- **Deduplication & Gatekeeper**: Compute SHA-256 of raw byte stream → check/insert unique `fileHash` (catches `DuplicateKeyException` → HTTP `409 Conflict`) → evaluate Tier 0 SpEL (`#doc.confidence < 30 || #doc.dept == 'UNCLASSIFIED'`) → `AUTO_REJECTED`.
- **HR ATS Scoring**: Compare CV extracted skills, years of experience, and education level against selected/best-matching `JobRole`:
  $$\text{ATS} = 0.50 \times S_{\text{skills}} + 0.30 \times S_{\text{exp}} + 0.20 \times S_{\text{edu}}$$
  `>= 70.0%` → `HR_SHORTLISTED`; `< 70.0%` → `ATS_REJECTED`.
- **SpEL Approval Engine**: Uses `SimpleEvaluationContext.forReadOnlyDataBinding()` against trusted application-defined expressions:
  - Tier 1: `#doc.status == 'EXTRACTED' && #doc.confidence < 90` → `DEPT_REVIEWER` (Dual-Pane Studio)
  - Tier 2: `#doc.total <= 50000` → `DEPT_MANAGER`
  - Tier 3: `#doc.total > 50000 && #doc.total <= 500000` → `DEPT_MANAGER` → `FINANCE_HEAD`
  - Tier 4: `#doc.total > 500000` → `DEPT_MANAGER` → `FINANCE_HEAD` → `DIRECTOR`
- **Transaction Management**: `MongoTransactionManager` wrapping `POST /api/v1/documents/bulk` and `PATCH /api/v1/documents/{id}/approve` (updates `documents` + appends `workflow_logs` atomically).
