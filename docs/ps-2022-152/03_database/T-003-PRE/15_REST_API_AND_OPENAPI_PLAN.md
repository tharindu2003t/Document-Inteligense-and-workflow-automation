# 15 — REST API AND OPENAPI PLAN (T-003-PRE)

- **Namespace**: `/api/v1/**` (excludes all ATS endpoints; preserves `ApiErrorResponse`).
- **Endpoint Statuses**:
  - `IMPLEMENTED`: `GET /api/v1/health` (`200 OK`), `GET /actuator/health` (`200 OK`).
  - `PLANNED`: `POST /api/v1/auth/dept-signin`, `POST /api/v1/auth/admin-signin`, `GET /api/v1/documents` (paginated), `POST /api/v1/documents`, `POST /api/v1/documents/bulk`, `GET /api/v1/documents/{id}`, `PATCH /api/v1/documents/{id}/verify-fields`, `PATCH /api/v1/documents/{id}/approve`, `PATCH /api/v1/documents/{id}/route`, `GET /api/v1/workflows`, `GET /api/v1/analytics/overview`, `GET /api/v1/audit/logs`, `GET /api/v1/audit/export`.
- **OpenAPI & Postman Plan (`Stage 09A`)**:
  - Use `springdoc-openapi-starter-webmvc-ui` (`2.x` if staying on Boot `3.3.11`, or `3.0.2+` if upgraded to Boot `4.1.x`).
  - Disable Swagger UI in production (`springdoc.swagger-ui.enabled=false` in prod profile).
  - Export Postman collection + sanitized environment template (zero real credentials).
