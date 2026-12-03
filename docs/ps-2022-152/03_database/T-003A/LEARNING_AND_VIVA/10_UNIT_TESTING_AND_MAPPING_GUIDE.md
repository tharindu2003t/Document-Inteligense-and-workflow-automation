# 10 — UNIT TESTING AND MAPPING GUIDE

## Test Classes in `backend/src/test/java/com/documind/enterprise/model/`
1. **`DomainEntityValidationTest.java`** (5 tests): Valid/invalid `UserEntity`, `DocumentEntity`, `WorkflowLogEntity`, `AuditLogEntity`.
2. **`DomainSecurityAndBoundaryTest.java`** (13 tests, added in `T-003A-FIX`):
   - `passwordHash` JSON/`toString`/DTO exclusion.
   - `10_485_760L` (`10MB`) exact boundary vs `10_485_761L`.
   - `@ParameterizedTest` blocking `../etc/passwd`, `..\secret.pdf`, `/etc/passwd`, `C:\temp\doc.pdf`, non-UUID paths.
   - Trilingual Sinhala (`සිංහල`) + Tamil (`தமிழ்`) OCR text, `OcrBoundingBox` bounds & `NaN`.
   - `ApprovalState` out-of-bounds `currentStageIndex` & negative `totalAmount`.
   - `WorkflowLogEntity` temporal inversion & `AuditLogEntity` forbidden `jwtToken` metadata.
3. **`MongoMappingVerificationTest.java`** (2 tests, added in `T-003A-FIX`):
   - Configures `MongoMappingContext` with `MongoCustomConversions` (for `Instant`) and verifies collection names, `@Id`, `@Version`, and embedded classes without a live MongoDB server.
