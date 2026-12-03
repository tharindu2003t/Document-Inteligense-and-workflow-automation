# 06 — DEPENDENCY COMPATIBILITY MATRIX (T-003-UPGRADE)

| Component | Status | Notes |
|---|---|---|
| Java `21.0.13.1` | `VERIFIED_COMPATIBLE` (`CURRENTLY_INSTALLED`) | Compiled & ran `4.1.3` cleanly |
| Spring Boot `4.1.3` / Spring `7.0.11` | `VERIFIED_COMPATIBLE` (`CURRENTLY_INSTALLED`) | Verified via `mvnw.cmd verify` & live startup |
| Spring Security `7.x` | `VERIFIED_COMPATIBLE` (`CURRENTLY_INSTALLED`) | `SecurityConfig` + `spring-boot-starter-security-test` verified |
| Jackson `3.x` (`tools.jackson.databind`) | `VERIFIED_COMPATIBLE` (`CURRENTLY_INSTALLED`) | Updated `ObjectMapper` import in `SecurityConfig` |
| Jakarta Validation / Servlet `6.1` | `VERIFIED_COMPATIBLE` (`CURRENTLY_INSTALLED`) | `GlobalExceptionHandlerTest` passed (`400`/`415`/`500`) |
| Maven Wrapper `3.3.4` / Maven `3.9.16` | `VERIFIED_COMPATIBLE` (`CURRENTLY_INSTALLED`) | `only-script` wrapper executed cleanly |
| JUnit 5 / Mockito | `VERIFIED_COMPATIBLE` (`CURRENTLY_INSTALLED`) | `11/11` tests passed |
| Spring Data MongoDB / Atlas Driver | `FUTURE_DEPENDENCY` (`NOT_VERIFIED` in code) | Planned for `T-003A`–`T-003E` |
| Tess4J | `FUTURE_DEPENDENCY` (`NOT_VERIFIED` in code) | Planned for Phase 05 |
| `springdoc-openapi` `3.x` | `FUTURE_DEPENDENCY` (`NOT_VERIFIED` in code) | Planned for `Stage 09A` |
