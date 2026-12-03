# 10 — VIVA QUESTIONS AND ANSWERS (T-003-UPGRADE)

### Q1: What breaking changes did you resolve when migrating from Spring Boot 3.3.11 to 4.1.3?
**Answer**: *(සිංහල: Jackson 3 namespace වෙනස, Spring Boot 4 modular test starters, සහ UserDetailsService bean එක නිවැරදි කළේය.)* We updated `ObjectMapper` to Jackson 3 (`tools.jackson.databind.ObjectMapper`), added `spring-boot-starter-webmvc-test` and `spring-boot-starter-security-test` with the relocated `@AutoConfigureMockMvc` package, and replaced the relocated `UserDetailsServiceAutoConfiguration` exclusion with an explicit `UserDetailsService` bean.

### Q2: Why is the final status of T-003-UPGRADE marked `PARTIAL` even though all 11 tests passed?
**Answer**: *(සිංහල: Local CVE scanner නොමැති නිසා vulnerability scan `NOT_VERIFIED` වේ.)* All compilation, regression (`11/11`), and runtime HTTP checks passed, but `trivy`/`grype`/`dependency-check` are unavailable locally (`VULNERABILITY_SCAN_NOT_VERIFIED`), so complete security verification cannot be claimed yet.
