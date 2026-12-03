# 03 — ARCHITECTURE EXPLANATION (T-002 — සිංහල & English)

## 1. Modular Package Boundaries
- `domain/`: පද්ධතිය පුරා භාවිතා වන canonical enums (`Department`, `DocumentStatus`, `IntakeChannel`, `SupportedLanguage`, `UserRole`).
- `dto/common/`: සියලුම API responses සඳහා පොදු records (`ApiErrorResponse`, `HealthResponse`, `OcrBoundingBox`).
- `ingestion/`: `PS/2022/046` ගේ Shared Folder/IMAP watchers සහ `PS/2022/152` ගේ core pipeline අතර සම්බන්ධතාවය (`DocumentIngestionService` interface).
- `audit/`: `PS/2022/046` ගේ AOP aspect සඳහා `@Audited` annotation contract එක.
- `security/` & `exception/`: මධ්‍යගත ආරක්ෂාව සහ දෝෂ හැසිරවීම.

## 2. Request & Response Flow
Client HTTP Request → `SecurityFilterChain` (CORS + Auth Check) → `HealthController` → `GlobalExceptionHandler` (if error) → JSON `ResponseEntity`.
