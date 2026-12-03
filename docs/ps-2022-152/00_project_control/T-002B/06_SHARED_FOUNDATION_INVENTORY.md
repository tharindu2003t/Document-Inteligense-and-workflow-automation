# 06 — SHARED FOUNDATION INVENTORY (T-002B)

All 14 required shared foundation artifacts are present on `PS-2022-152` (`afdb499`):
- `backend/pom.xml`
- `backend/mvnw`, `backend/mvnw.cmd`, `backend/.mvn/wrapper/maven-wrapper.properties`
- `backend/src/main/java/com/documind/enterprise/DocuMindApplication.java`
- `backend/src/main/java/com/documind/enterprise/dto/common/{ApiErrorResponse,HealthResponse,OcrBoundingBox}.java`
- `backend/src/main/java/com/documind/enterprise/domain/{Department,DocumentStatus,IntakeChannel,SupportedLanguage,UserRole}.java`
- `backend/src/main/java/com/documind/enterprise/ingestion/{DocumentIngestionService,DocumentIngestionCommand,DocumentIngestionResult}.java`
- `backend/src/main/java/com/documind/enterprise/audit/Audited.java`
- `backend/src/main/java/com/documind/enterprise/security/SecurityConfig.java`
- `backend/src/main/java/com/documind/enterprise/controller/HealthController.java`
- `backend/src/test/java/com/documind/enterprise/{DocuMindApplicationTests,HealthAndSecurityBaselineTest,GlobalExceptionHandlerTest}.java`
- `docs/ps-2022-152/` (Phase 01, T-001A, T-001B, T-002, T-WR-001, T-002A, T-002B)
