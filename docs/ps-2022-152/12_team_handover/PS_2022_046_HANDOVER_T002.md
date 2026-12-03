# TEAM HANDOVER NOTIFICATION — PS/2022/046 (T-002)

- **Handover ID**: `HO-003`
- **Student Number**: `PS/2022/046`
- **Assigned Git Branch**: `PS-2022-046`
- **Readiness Status**:
  - `IMPLEMENTATION_READY` (for **DTO Validation**, **Shared `@Audited` Annotation Integration**, **`DocumentIngestionService` Interface Integration**, and **Maven/JUnit 5 Test Scaffolding** — *once `PS-2022-152` commits and pushes Phase 02 to Git*).
  - `CONTRACT_READY` / `BLOCKED` (for **MongoDB `@Document` Persistence**, **MongoDB-backed CRUD**, and **Atlas Integration Testing** — blocked until Phase 03 `PROMPT 003` adds `spring-boot-starter-data-mongodb` and Atlas URI).

## 1. Exact Tasks That Can Begin
1. Create Bean Validation DTOs (`JobRoleRequest`, `JobRoleResponse`, `AuditLogResponse`, `WorkflowLogResponse`) in `com.documind.enterprise.dto`.
2. Implement `AuditAspect` (`@Around` / `@AfterReturning` targeting `@com.documind.enterprise.audit.Audited`) in `com.documind.enterprise.audit` (initially logging/queuing until Phase 03 MongoDB repository is added).
3. Implement `SharedFolderWatcher` (`WatchService`) and `ImapEmailWatcher` skeletons in `com.documind.enterprise.ingestion` calling `DocumentIngestionService.ingest(DocumentIngestionCommand)`.
4. Write JUnit 5 unit tests for DTO Bean Validation and Watcher file-filtering logic.

## 2. Required Files & Package Names
- Base package: `com.documind.enterprise`
- Shared contracts already created by `PS/2022/152`:
  - `backend/src/main/java/com/documind/enterprise/domain/` (`Department`, `DocumentStatus`, `IntakeChannel`, `SupportedLanguage`, `UserRole`)
  - `backend/src/main/java/com/documind/enterprise/dto/common/` (`ApiErrorResponse`, `OcrBoundingBox`)
  - `backend/src/main/java/com/documind/enterprise/audit/Audited.java`
  - `backend/src/main/java/com/documind/enterprise/ingestion/` (`DocumentIngestionService`, `DocumentIngestionCommand`, `DocumentIngestionResult`)

## 3. Git Synchronization Instructions
> **IMPORTANT**: Changes are currently local on branch `PS-2022-152` (uncommitted). Wait for `PS/2022/152` to commit and merge/push to `develop`, then run:
```bash
git checkout PS-2022-046
git fetch origin
git merge origin/develop
```

## 4. Self-Contained Senior Antigravity Prompt for PS/2022/046
> Act as a Senior Java 21 / Spring Boot Engineer for DocuMind Enterprise (`PS/2022/046`, branch `PS-2022-046`). After syncing `backend/` from `develop`, implement your assigned DTO validation classes (`@Valid`, `@NotBlank`, `@Positive`), the `AuditAspect` for `@Audited` in `com.documind.enterprise.audit`, and `SharedFolderWatcher` / `ImapEmailWatcher` in `com.documind.enterprise.ingestion` invoking `DocumentIngestionService`. Do not modify `SecurityConfig`, `GlobalExceptionHandler`, or `PS/2022/152` core engine packages. Verify with `.\mvnw.cmd clean test`.
