# 13 — UNIT TEST AND MAPPING REPORT (`T-003A`)

- **Original `T-003A` Claim**: 5 tests in `DomainEntityValidationTest` (16 total).
- **Recovered & Expanded `T-003A-FIX` Suite**: 31 total tests passing (`.\mvnw.cmd verify`):
  - `DocuMindApplicationTests`: `1/1`
  - `GlobalExceptionHandlerTest`: `4/4`
  - `HealthAndSecurityBaselineTest`: `6/6`
  - `DomainEntityValidationTest`: `5/5`
  - `DomainSecurityAndBoundaryTest`: `13/13` (includes 6 parameterized `storageRef` path-traversal tests)
  - `MongoMappingVerificationTest`: `2/2` (verifies `MongoMappingContext` collection names, `@Id`, `@Version`, and embedded structures without a live DB)
- **Distinction**: Unit validation and mapping verification are `PASS`; live MongoDB persistence verification remains pending until `T-003C`–`T-003E`.
