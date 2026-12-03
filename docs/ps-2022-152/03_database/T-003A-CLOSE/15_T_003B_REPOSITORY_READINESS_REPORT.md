# 15 — T-003B REPOSITORY READINESS REPORT (`T-003A-CLOSE`)

- **Readiness Classification**: **`CONDITIONALLY_READY`**
  - *Why not unqualified `READY`*: Dependency CVE scan (`G29`) and Maven Wrapper SHA-256 (`G28`) are `NOT_VERIFIED`, and OneDrive still locks `clean` in the original folder (`BUG-008`, `ISOLATED_CLEAN_BUILD_VERIFIED`), though none of these block local `T-003B` repository interface development.
- **Planned Repository Inventory (`T-003B`)**: `UserRepository`, `DocumentRepository`, `WorkflowLogRepository`, `AuditLogRepository`.
- **Planned Query Matrix**:
  - `UserRepository`: `findByStaffId`, `findByEmailIgnoreCase`
  - `DocumentRepository`: `findByDocumentCode`, `findByFileHash`, paginated/sorted queries scoped by `department`, `status`, `detectedLanguage`, `category`, and `NEEDS_ROUTING` triage queue (using whitelisted sort fields).
  - `WorkflowLogRepository`: `findByWfCode`, `findByDocumentId`, `findByStatus` (paginated).
  - `AuditLogRepository`: `findByTargetId`, `findByActorId`, `findByTimestampBetween` (paginated).
- **Security Note**: Repository query scoping is **not** a replacement for service-level department/role authorization (Phase 04+).
