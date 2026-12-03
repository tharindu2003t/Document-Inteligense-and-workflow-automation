# 07 — DOCUMENT INTEGRITY AND STORAGE AUDIT (`T-003A-FIX`)

- **File**: `backend/src/main/java/com/documind/enterprise/model/DocumentEntity.java`
- **Hardening Applied**:
  - `storageRef`: Strict `@Pattern` (`^\d{4}/(0[1-9]|1[0-2])/[0-9a-f]{8}-[0-9a-f]{4}-[0-9a-f]{4}-[0-9a-f]{4}-[0-9a-f]{12}(\.[a-z0-9]{1,10})?$`) rejecting `../`, `..\`, `/etc/passwd`, `C:\...`, and non-UUID paths (verified via 6 parameterized tests).
  - `fileSizeBytes`: `@Positive @Max(10_485_760L)` matching `application.yml` (`10MB` binary MiB).
  - `fileHash`: `^[a-f0-9]{64}$` validates lowercase SHA-256 hex syntax only; cryptographic hashing (`PS/2022/046`) and unique index / HTTP `409` handling (`T-003C`/`T-003D`) remain deferred.
  - `DocumentSummaryDto` and `DocumentDetailDto` verified to omit `storageRef`.
