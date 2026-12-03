# 18 — FILE CHANGE REPORT (T-003-UPGRADE)

## Modified Backend Files (`4` files)
1. `backend/pom.xml`: Parent `3.3.11` → `4.1.3`; `spring-boot-starter-webmvc-test` added; `spring-security-test` → `spring-boot-starter-security-test`.
2. `backend/src/main/java/com/documind/enterprise/DocuMindApplication.java`: Removed relocated `UserDetailsServiceAutoConfiguration` exclusion.
3. `backend/src/main/java/com/documind/enterprise/security/SecurityConfig.java`: `tools.jackson.databind.ObjectMapper` + `@Bean UserDetailsService` throwing `UsernameNotFoundException`.
4. `backend/src/test/java/com/documind/enterprise/{GlobalExceptionHandlerTest,HealthAndSecurityBaselineTest}.java`: Updated `@AutoConfigureMockMvc` import to `org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc`.

## Documentation & Registers
- Created `docs/ps-2022-152/03_database/T-003-UPGRADE/` (`20` reports + `12` Learning & Viva guides).
- Updated `MASTER_DEVELOPMENT_TRACKER.md`, `ENGINEERING_DECISION_LOG.md`, `PROMPT_HISTORY.md`, `MASTER_REQUIREMENTS_MATRIX.md`.
