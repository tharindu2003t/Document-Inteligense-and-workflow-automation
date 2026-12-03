# 05 — TEST EXECUTION REPORT (T-002)

- **Task ID**: `T-002` | **Timestamp**: 2026-12-03T08:17:58+05:30 | **Branch**: `PS-2022-152`

## Command Executed
`.\mvnw.cmd clean verify -o` (in `backend/`)

## Actual Results
- **Total Tests Executed**: `11`
- **Passed**: `11`
- **Failed**: `0`
- **Skipped**: `0`

| Test Class | Tests | Passed | Failed | Skipped | Scope |
|---|---|---|---|---|---|
| `DocuMindApplicationTests` | 1 | 1 | 0 | 0 | Context loads without MongoDB (`test` profile) |
| `HealthAndSecurityBaselineTest` | 6 | 6 | 0 | 0 | `/api/v1/health`, `/actuator/health`, `/actuator/env` (401), `/api/v1/documents` (401), 404, 405 |
| `GlobalExceptionHandlerTest` | 4 | 4 | 0 | 0 | Validation `400`, Malformed JSON `400`, Unsupported Media `415`, `500` secret/stack-trace redaction |
