# 07 — T-003A COMPLETE CODE LEARNING ROADMAP

## Recommended Study Order for `PS/2022/152`
1. `application.yml` & `pom.xml` — Dependency & MongoDB auto-config guard.
2. `domain/*.java` — All 10 domain enums (`DocumentStatus.isDeprecatedAtsStatus()`).
3. `UserEntity.java` & `UserSummaryDto.java` — Identity & `passwordHash` protection.
4. `DocumentEntity.java` & `OcrBoundingBox.java` — Storage safety, OCR, approvals, `@Version`.
5. `WorkflowLogEntity.java` & `AuditLogEntity.java` — Cross-dept logs & `safeMetadata` governance.
6. `dto/db/*.java` — Projections & search filter (`DocumentFilterCriteria`).
7. `test/.../model/*.java` — `DomainEntityValidationTest`, `DomainSecurityAndBoundaryTest`, `MongoMappingVerificationTest`.
