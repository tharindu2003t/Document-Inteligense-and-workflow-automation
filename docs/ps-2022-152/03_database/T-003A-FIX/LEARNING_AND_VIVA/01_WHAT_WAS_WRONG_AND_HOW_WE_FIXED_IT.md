# 01 — WHAT WAS WRONG AND HOW WE FIXED IT (සරල සිංහල + English Guide)

## Before vs After Fixes (`T-003A-FIX`)

1. **`UserEntity.passwordHash` JSON Leak Risk (`BUG-009`)**:
   - *Before*: `private String passwordHash;` (no `@JsonIgnore`, no custom `toString()`).
   - *After*: Added `@JsonIgnore` and custom `toString()` omitting `passwordHash`.
2. **`DocumentEntity.storageRef` Path Traversal Risk (`BUG-010`)**:
   - *Before*: `@NotBlank private String storageRef;` (accepted `../etc/passwd`).
   - *After*: Strict `@Pattern` (`^\d{4}/(0[1-9]|1[0-2])/[0-9a-f]{8}-...$`).
3. **`DocumentEntity.fileSizeBytes` Upper Bound (`BUG-011`)**:
   - *Before*: `@Positive private long fileSizeBytes;`.
   - *After*: `@Positive @Max(MAX_FILE_SIZE_BYTES)` (`10_485_760L` = `10MB` in `application.yml`).
4. **`OcrBoundingBox` Bounds & `NaN` (`BUG-012`)**:
   - *Before*: Allowed `x = 0.8, width = 0.5` (`x + width = 1.3 > 1.0`) and `Double.NaN`.
   - *After*: Added `@AssertTrue isWithinNormalizedPageBounds()`.
5. **`AuditLogEntity.safeMetadata` (`BUG-013`)**:
   - *Before*: Only `@Size(max = 20)` count limit.
   - *After*: Key `<=64`, Value `<=512`, and `isSafeMetadataClean()` blocking `password`, `token`, `jwt`, `rawOcr`, `Bearer `.
6. **`application.yml` Unintended Local MongoDB Connection (`BUG-022`)**:
   - *Before*: `MongoAutoConfiguration` connected to `localhost:27017` at startup.
   - *After*: Excluded the 4 MongoDB auto-config classes and set `auto-index-creation: false` until `T-003C`.
