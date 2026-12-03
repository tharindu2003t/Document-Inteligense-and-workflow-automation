# 07 — UPDATED DOMAIN MODEL CODE WALKTHROUGH (`T-003A-CLOSE`)

- **`UserEntity.java`**:
  - Line 63: `@NotNull private UserRole role;`
  - Line 78: `toString()` outputs `role=` + `role` (never `passwordHash`).
- **`UserSummaryDto.java`**:
  - Line 17: `UserRole role` (aligns public DTO with `EDL-011`).
- **`DocumentEntity.java`**:
  - Line 49: `MAX_FILE_SIZE_BYTES = 20L * 1024L * 1024L` (`20,971,520L`).
  - Lines 98–103: `classificationConfidence` (`0.0–100.0`) & `triageReason` (`<= 500`).
  - Lines 125–128: `isClassificationConfidenceFinite()`.
- **`application.yml`**:
  - Line 18: `max-file-size: 20MB`, Line 19: `max-request-size: 25MB`.
