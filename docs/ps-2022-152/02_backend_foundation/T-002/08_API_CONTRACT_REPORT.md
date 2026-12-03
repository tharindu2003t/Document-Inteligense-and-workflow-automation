# 08 — API CONTRACT REPORT (T-002)

- **Base Path**: `/api/v1` | **Content-Type**: `application/json`

## 1. Live Endpoints (Phase 02)
- `GET /api/v1/health` → `200 OK`:
  ```json
  {"status":"UP","service":"documind-enterprise","apiBasePath":"/api/v1","timestamp":"2026-12-03T02:51:36.743370100Z"}
  ```
- `GET /actuator/health` → `200 OK`: `{"status":"UP"}`

## 2. Standardized Error Schema (`ApiErrorResponse`)
```json
{
  "timestamp": "2026-12-03T02:51:36.993250400Z",
  "status": 401,
  "errorCode": "UNAUTHORIZED",
  "message": "Authentication required",
  "path": "/api/v1/documents",
  "requestId": "4849f0ee-b733-4802-9095-a24f3ab81b1c"
}
```
Error codes: `VALIDATION_FAILED` (`400`), `MALFORMED_JSON` (`400`), `UNAUTHORIZED` (`401`), `FORBIDDEN` (`403`), `ENDPOINT_NOT_FOUND` (`404`), `METHOD_NOT_ALLOWED` (`405`), `UNSUPPORTED_MEDIA_TYPE` (`415`), `INTERNAL_ERROR` (`500`).
