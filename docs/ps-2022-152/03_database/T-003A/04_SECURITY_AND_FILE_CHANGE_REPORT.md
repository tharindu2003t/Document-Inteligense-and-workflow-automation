# 04 — SECURITY AND FILE CHANGE REPORT (T-003A)

- **Security Controls**:
  - `UserSummaryDto` omits `passwordHash`.
  - `DocumentSummaryDto` & `DocumentDetailDto` omit internal `storageRef`.
  - `DocumentEntity.fileHash` enforces `^[a-f0-9]{64}$` + `@Indexed(unique = true)`.
  - `AuditLogEntity.safeMetadata` capped at `20` entries (no credentials/tokens/raw PII).
  - `10MB` backend upload limit preserved (`GAP-01`: V4's 20 MB demo limit rejected).
- **Git Status**: Uncommitted on `PS-2022-152` (no commit/push/merge executed).
