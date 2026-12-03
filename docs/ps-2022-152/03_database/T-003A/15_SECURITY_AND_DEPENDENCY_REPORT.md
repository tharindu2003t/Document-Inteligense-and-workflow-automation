# 15 — SECURITY AND DEPENDENCY REPORT (`T-003A`)

- **Domain Security Controls Verified**:
  - `UserEntity.passwordHash`: `@JsonIgnore` + excluded from `toString()` and `UserSummaryDto`.
  - `DocumentEntity.storageRef`: strict `YYYY/MM/<uuid>[.ext]` `@Pattern` blocking `../`, `\`, leading `/`, and drive letters; omitted from `DocumentSummaryDto` and `DocumentDetailDto`.
  - `AuditLogEntity.safeMetadata`: bounded (`<= 20` entries, key `<= 64`, value `<= 512`) and checked by `isSafeMetadataClean()` against credential/token/raw-OCR keys and `Bearer ` prefixes.
- **Supply-Chain & Scanner Status**:
  - `maven-wrapper.properties` (`wrapperVersion=3.3.4`, `apache-maven-3.9.16-bin.zip`) lacks `distributionSha256Sum` -> Wrapper integrity: `NOT_VERIFIED`.
  - Local scanners (`trivy`, `grype`, `dependency-check`) are not installed -> Dependency vulnerability scan: `NOT_VERIFIED`.
