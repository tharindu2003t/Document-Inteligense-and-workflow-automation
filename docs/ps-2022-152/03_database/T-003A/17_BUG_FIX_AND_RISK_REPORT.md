# 17 — BUG FIX AND RISK REPORT (`T-003A`)

- **Confirmed Defects Found & Fixed in `T-003A-FIX`**:
  - `BUG-009` (`UserEntity.passwordHash` JSON/`toString` exposure) -> `RESOLVED`
  - `BUG-010` (`DocumentEntity.storageRef` path traversal risk) -> `RESOLVED`
  - `BUG-011` (`DocumentEntity.fileSizeBytes` missing `10MB` upper bound) -> `RESOLVED`
  - `BUG-012` (`OcrBoundingBox` out-of-bounds & `NaN` coordinates) -> `RESOLVED`
  - `BUG-013` (`AuditLogEntity.safeMetadata` missing key/value bounds & secret guard) -> `RESOLVED`
  - `BUG-014` (`ApprovalState` stage index bounds & negative `totalAmount`) -> `RESOLVED`
  - `BUG-015` (`WorkflowLogEntity` missing `@Version` & temporal order guard) -> `RESOLVED`
  - `BUG-016` / `BUG-017` (unbounded OCR strings & finite `ocrConfidence`) -> `RESOLVED`
  - `BUG-018` (`DocumentStatus.isDeprecatedAtsStatus()` helper) -> `RESOLVED`
  - `BUG-022` (unintended `MongoAutoConfiguration` connecting to `localhost:27017`) -> `RESOLVED`
- **Open Architectural Decisions**: `EDL-003` (`UNCLASSIFIED` vs `UNASSIGNED`), `EDL-007` (academic approval for ATS removal), `EDL-011` (`Set<UserRole>` vs single `UserRole`), `GAP-01` (20 MB V4 demo vs 10 MB backend).
