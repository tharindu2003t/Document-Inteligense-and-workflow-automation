# DocuMind Enterprise — Backend (`PS/2022/152` Shared Foundation)

## Tech Stack (Phase 02 Foundation)
- **Java**: 21 LTS (`maven.compiler.release=21`, UTF-8)
- **Spring Boot**: 3.3.11 (Web, Validation, Security, Actuator)
- **Build**: Maven Wrapper (`mvnw` / `mvnw.cmd`) pinned to Apache Maven 3.9.16

## Quick Start (Windows PowerShell)
```powershell
cd backend
.\mvnw.cmd -version
.\mvnw.cmd clean verify
.\mvnw.cmd spring-boot:run
```

## Endpoints (Phase 02 Baseline)
- `GET /api/v1/health` — Public application health status
- `GET /actuator/health` — Minimal Spring Boot Actuator health probe
- All other `/api/v1/**` endpoints are secured by default (`401 Unauthorized` / `403 Forbidden`) until Phase 04 JWT authentication is implemented.

## Configuration
Copy `src/main/resources/application-example.yml` for local overrides (never commit `application-local.yml` or `.env`).
