# 03 — ARCHITECTURE REPORT (T-002)

- **Task ID**: `T-002` | **Branch**: `PS-2022-152` | **Student**: `PS/2022/152`

## Modular Package Layout (`com.documind.enterprise`)
- `config/`: Externalized configuration properties (`CorsProperties`).
- `security/`: Stateless `SecurityFilterChain` & CORS policy (`SecurityConfig`).
- `controller/`: Thin REST controllers (`HealthController` at `/api/v1/health`).
- `exception/`: Centralized `@RestControllerAdvice` (`GlobalExceptionHandler`).
- `domain/`: Canonical enums (`Department`, `DocumentStatus`, `IntakeChannel`, `SupportedLanguage`, `UserRole`).
- `dto/common/`: Standardized response & coordinate records (`ApiErrorResponse`, `HealthResponse`, `OcrBoundingBox`).
- `audit/`: `@Audited` annotation contract (`PS/2022/046` implements `AuditAspect`).
- `ingestion/`: `DocumentIngestionService` interface & command/result records (`PS/2022/046` watchers → `PS/2022/152` pipeline).

All dependencies are constructor-injected, acyclic, and respect member ownership boundaries.
