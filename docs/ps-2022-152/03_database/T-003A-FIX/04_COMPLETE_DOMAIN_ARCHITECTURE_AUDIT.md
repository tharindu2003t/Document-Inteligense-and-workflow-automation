# 04 — COMPLETE DOMAIN ARCHITECTURE AUDIT (`T-003A-FIX`)

| Finding ID | Severity | Entity / File | Summary | Status |
|---|---|---|---|---|
| `BUG-009` | HIGH | `UserEntity.java` | `passwordHash` lacked `@JsonIgnore` & safe `toString()` | `RESOLVED` |
| `BUG-010` | HIGH | `DocumentEntity.java` | `storageRef` allowed `../`, `\`, leading `/`, non-UUID paths | `RESOLVED` |
| `BUG-011` | HIGH | `DocumentEntity.java` | `fileSizeBytes` lacked `10_485_760L` (`10MB`) upper bound | `RESOLVED` |
| `BUG-012` | HIGH | `OcrBoundingBox.java` | Allowed `x+width > 1.0`, `y+height > 1.0`, `NaN`/`Infinity` | `RESOLVED` |
| `BUG-013` | HIGH | `AuditLogEntity.java` | `safeMetadata` lacked key/value length bounds & secret-key guard | `RESOLVED` |
| `BUG-014` | HIGH | `DocumentEntity.ApprovalState` | `currentStageIndex` bounds & `totalAmount` min/digits missing | `RESOLVED` |
| `BUG-015` | MEDIUM | `WorkflowLogEntity.java` | Missing `@Version` & `updatedAt >= createdAt` temporal check | `RESOLVED` |
| `BUG-016`/`017` | MEDIUM | `DocumentEntity.java` | Unbounded `ExtractedField` strings & `NaN` `ocrConfidence` | `RESOLVED` |
| `BUG-018` | MEDIUM | `DocumentStatus.java` | Added `isDeprecatedAtsStatus()` guard helper | `RESOLVED` |
| `BUG-022` | HIGH | `application.yml` | `MongoAutoConfiguration` connected to `localhost:27017` | `RESOLVED` |
| `EDL-011` | MEDIUM | `UserEntity.java` | `Set<UserRole>` vs V4 single-role conflict | `OPEN_DECISION` |
