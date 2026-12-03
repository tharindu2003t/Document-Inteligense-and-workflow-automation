# 06 — DATABASE ARCHITECTURE VIVA REVISION GUIDE

## Top 10 High-Probability Viva Points
1. **4 Collections (`EDL-010`)**: `users`, `documents`, `workflow_logs`, `audit_logs` (no `job_roles` per `EDL-007`).
2. **Binary Storage**: Local UUID `YYYY/MM/<uuid>.pdf` (`storageRef`), never inside MongoDB (`16 MiB` BSON / `512 MiB` M0).
3. **Sensitive Data**: `passwordHash` (`@JsonIgnore`, no `toString()`, omitted from `UserSummaryDto`); `storageRef` omitted from `DocumentSummaryDto`/`DocumentDetailDto`.
4. **Trilingual UTF-8**: Sinhala/Tamil = 3 bytes/char; `extractedText <= 200,000` chars (~600 KB).
5. **Bounding Box**: `OcrBoundingBox` (`1`-based page, `[0.0, 1.0]`, `x + width <= 1.0`, `y + height <= 1.0`).
6. **File Size Policy**: Backend `10MB` (`10_485_760L`) vs V4 `20 MB` (`GAP-01`).
7. **Optimistic Locking**: `@Version` detects write conflicts; transactions & HTTP `409` in `T-003D`.
8. **Open Decisions**: `EDL-003` (`UNCLASSIFIED`/`UNASSIGNED`), `EDL-011` (`Set<UserRole>` vs single), `EDL-007` (ATS academic approval).
9. **Testing Distinction**: Unit validation (`20` entity/mapping tests) != live Atlas persistence (`T-003C`–`T-003E`).
10. **Honest Limitations**: Vulnerability scan & Maven Wrapper SHA-256 are `NOT_VERIFIED` offline.
