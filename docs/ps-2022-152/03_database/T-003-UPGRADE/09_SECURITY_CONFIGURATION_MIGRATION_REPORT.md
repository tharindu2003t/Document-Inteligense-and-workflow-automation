# 09 — SECURITY CONFIGURATION MIGRATION REPORT (T-003-UPGRADE)

- **File**: `backend/src/main/java/com/documind/enterprise/security/SecurityConfig.java`
- **Controls Preserved**:
  - Stateless `SessionCreationPolicy.STATELESS`, `httpBasic` disabled, `formLogin` disabled.
  - Deny-by-default (`anyRequest().authenticated()`); only `GET /api/v1/health` and `GET /actuator/health` permitted.
  - Explicit CORS origins (`allowCredentials=false`).
  - `@Bean UserDetailsService` throws `UsernameNotFoundException` (no default credentials).
  - `/actuator/env` and `/api/v1/documents` verified returning `401 Unauthorized` JSON (`FOUNDATION_SECURITY_VERIFIED`; JWT/RBAC pending Phase 04).
- **Status**: `VERIFIED`
