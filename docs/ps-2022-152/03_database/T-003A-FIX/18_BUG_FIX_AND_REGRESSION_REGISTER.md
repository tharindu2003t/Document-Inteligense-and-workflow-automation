# 18 — BUG FIX AND REGRESSION REGISTER (`T-003A-FIX`)

| Bug ID | Severity | Component | Root Cause | Fix & Regression Test | Status |
|---|---|---|---|---|---|
| `BUG-009` | HIGH | `UserEntity.java` | Missing `@JsonIgnore` & safe `toString()` | Added `@JsonIgnore`, `@Size`, safe `toString()`; `DomainSecurityAndBoundaryTest` | `RESOLVED` |
| `BUG-010` | HIGH | `DocumentEntity.java` | `storageRef` lacked traversal/UUID regex | Added strict `YYYY/MM/<uuid>[.ext]` `@Pattern`; 6 parameterized tests | `RESOLVED` |
| `BUG-011` | HIGH | `DocumentEntity.java` | Missing `10MB` max file size bound | Added `@Max(MAX_FILE_SIZE_BYTES)` (`10_485_760L`); boundary test | `RESOLVED` |
| `BUG-012` | HIGH | `OcrBoundingBox.java` | Missing `x+w <= 1`, `y+h <= 1`, `NaN` check | Added `isWithinNormalizedPageBounds()`; tested | `RESOLVED` |
| `BUG-013` | HIGH | `AuditLogEntity.java` | Missing key/val bounds & secret guard | Added `@Size` + `isSafeMetadataClean()` + safe `toString()`; tested | `RESOLVED` |
| `BUG-014` | HIGH | `ApprovalState` | Missing stage bounds & amount `@DecimalMin` | Added `isCurrentStageIndexWithinBounds()`, `@DecimalMin`/`@Digits`; tested | `RESOLVED` |
| `BUG-015` | MEDIUM | `WorkflowLogEntity` | Missing `@Version` & temporal check | Added `@Version Long version` & `isTemporalOrderValid()`; tested | `RESOLVED` |
| `BUG-016`/`017` | MEDIUM | `DocumentEntity` | Unbounded OCR fields & `NaN` confidence | Added `@Size` bounds & `isOcrConfidenceFinite()`; tested | `RESOLVED` |
| `BUG-018` | MEDIUM | `DocumentStatus` | Missing deprecated ATS helper | Added `isDeprecatedAtsStatus()`; tested | `RESOLVED` |
| `BUG-022` | HIGH | `application.yml` | `MongoAutoConfiguration` hit `localhost:27017` | Excluded 4 Mongo auto-configs until `T-003C`; runtime log verified | `RESOLVED` |
