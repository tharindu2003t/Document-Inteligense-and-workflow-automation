# 15 — AUTOMATED TEST COVERAGE MATRIX (`T-003A-FIX`)

| Test Class | Count | Scope & Key Assertions |
|---|---|---|
| `DocuMindApplicationTests` | `1` | Spring Boot `4.1.3` context loads with `test` profile |
| `GlobalExceptionHandlerTest` | `4` | Safe error responses without stacktrace/secret leaks |
| `HealthAndSecurityBaselineTest` | `6` | `/api/v1/health` & `/actuator/health` `200`; `/api/v1/**` `401` |
| `DomainEntityValidationTest` | `5` | Baseline entity validation (`UserEntity`, `DocumentEntity`, `WorkflowLogEntity`, `AuditLogEntity`) |
| `DomainSecurityAndBoundaryTest` | `13` | `passwordHash` JSON/`toString`/DTO exclusion; `10MB` exact boundary; 6 parameterized `storageRef` traversal tests; Sinhala/Tamil OCR + `OcrBoundingBox` bounds & `NaN`; `ApprovalState` stage bounds & negative amount; `WorkflowLogEntity` temporal order; `AuditLogEntity` forbidden metadata; `isDeprecatedAtsStatus()` |
| `MongoMappingVerificationTest` | `2` | `MongoMappingContext` + `MongoCustomConversions` verifying 4 collections, `@Id`, `@Version`, embedded structures |
| **Total** | **`31`** | **All 31 passed, 0 failed, 0 errors, 0 skipped** |
