# 12 — AUTOMATED TEST AND MAPPING REPORT (`T-003A-CLOSE`)

| Test Class | Tests | Focus |
|---|---|---|
| `DocuMindApplicationTests` | `1` | Spring Boot `4.1.3` context startup (`test` profile) |
| `GlobalExceptionHandlerTest` | `4` | Safe error responses without internal leak |
| `HealthAndSecurityBaselineTest` | `6` | `/api/v1/health`, `/actuator/health` `200`; protected paths `401` |
| `DomainEntityValidationTest` | `5` | Singular `UserRole role`, `DocumentEntity`, `WorkflowLogEntity`, `AuditLogEntity` |
| `DomainSecurityAndBoundaryTest` | `14` | `passwordHash` protection, `20_971_520L` (`20MB`) boundaries & `application.yml` consistency, `Hybrid Triage` (`NEEDS_ROUTING` vs `PROCESSING_FAILED`, `classificationConfidence`), `storageRef` traversal, multilingual OCR, `AuditLogEntity` |
| `MongoMappingVerificationTest` | `2` | `MongoMappingContext` verifies 4 collections, singular `role` (`roles` absent), `classificationConfidence`, `triageReason`, `@Id`, `@Version` |
| **Total** | **`32`** | **32 passed, 0 failed, 0 errors, 0 skipped** |
