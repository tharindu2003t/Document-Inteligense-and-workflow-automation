# 08 — UPLOAD SIZE POLICY ALIGNMENT REPORT (`T-003A-CLOSE`)

- **Decision**: `EDL-012` — Approved `20 MiB` (`20,971,520` bytes) maximum individual file upload size.
- **Aligned Locations**:
  - `DocumentEntity.MAX_FILE_SIZE_BYTES = 20L * 1024L * 1024L` (`20_971_520L`, `@Max(MAX_FILE_SIZE_BYTES)`).
  - `application.yml`: `spring.servlet.multipart.max-file-size: 20MB` and `max-request-size: 25MB` (accommodates 1 × 20 MiB file + multipart overhead; batch upload limits remain subject to future policy approval).
- **Automated Boundary & Consistency Tests**: Verified `-1`, `0`, `1`, `20_971_519`, `20_971_520` (valid), `20_971_521` (invalid), and `application.yml` `max-file-size: 20MB` consistency in `DomainSecurityAndBoundaryTest`.
- **BSON Safety**: Local UUID `storageRef` ensures 20 MiB binaries are never stored in MongoDB (`16 MiB` BSON limit).
