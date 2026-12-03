# 08 — SPRING BOOT MIGRATION REPORT (T-003-UPGRADE)

- **Migration Path**: Spring Boot `3.3.11` → **`4.1.3`** (Spring Framework `7.0.11`, Java `21.0.13.1`)
- **Changes Applied**:
  1. `backend/pom.xml`: Updated `spring-boot-starter-parent` from `3.3.11` to `4.1.3`; replaced `spring-security-test` with modular `spring-boot-starter-security-test`; added `spring-boot-starter-webmvc-test` for `@AutoConfigureMockMvc`.
  2. `DocuMindApplication.java`: Removed `UserDetailsServiceAutoConfiguration` exclusion (package relocated in Boot 4).
  3. `SecurityConfig.java`: Updated `ObjectMapper` import to Jackson 3 (`tools.jackson.databind.ObjectMapper`) and added `@Bean UserDetailsService` throwing `UsernameNotFoundException` (prevents default password generation).
  4. `GlobalExceptionHandlerTest.java` & `HealthAndSecurityBaselineTest.java`: Updated `@AutoConfigureMockMvc` import to `org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc`.
- **Status**: `COMPLETED`
