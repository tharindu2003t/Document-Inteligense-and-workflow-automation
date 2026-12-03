# 10 — SECURITY AND DEPENDENCY VERIFICATION REPORT (`T-003A-CLOSE`)

- **Security Regression Re-Verification**: All `T-003A-FIX` controls (`passwordHash` `@JsonIgnore` & `toString()`, `storageRef` UUID regex, `AuditLogEntity.isSafeMetadataClean()`, `OcrBoundingBox` bounds, `application.yml` MongoDB auto-config guard) remain intact and pass `DomainSecurityAndBoundaryTest` (`14/14`).
- **Previous Evidence Inconsistency Corrected (Section 31)**:
  - `T-003A-FIX/08_OCR_AND_BSON_SIZE_SAFETY_AUDIT.md` cited `maxDocumentSize=16777216` from `runtime_stdout.log` (the initial pre-fix runtime run before `MongoAutoConfiguration` was excluded), whereas the post-fix runtime test had zero `MongoClient` connections. The authoritative MongoDB BSON `16 MiB` (`16,777,216` bytes) limit is an official MongoDB specification, not live Atlas evidence.
- **Dependency Vulnerability Scan**: `trivy`, `grype`, `dependency-check` are not installed locally -> **`NOT_VERIFIED`**.
