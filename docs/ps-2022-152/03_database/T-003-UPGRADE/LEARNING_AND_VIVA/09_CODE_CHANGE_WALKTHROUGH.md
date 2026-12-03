# 09 — CODE CHANGE WALKTHROUGH (සිංහල & English)

1. `backend/pom.xml` (lines 7–9, 51–65): Parent `4.1.3` සහ modular test starters (`spring-boot-starter-webmvc-test`, `spring-boot-starter-security-test`).
2. `DocuMindApplication.java` (line 10): ඉවත් කළ Boot 3 `UserDetailsServiceAutoConfiguration` import වෙනුවට `SecurityConfig` හි `userDetailsService()` bean භාවිතය.
3. `SecurityConfig.java` (lines 21, 88–95): `tools.jackson.databind.ObjectMapper` සහ `UserDetailsService` bean.
4. `GlobalExceptionHandlerTest.java` (line 7) & `HealthAndSecurityBaselineTest.java` (line 5): `org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc`.
