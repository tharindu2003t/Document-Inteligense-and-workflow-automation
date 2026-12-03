# 11 — DEPENDENCY CHANGE REPORT (T-003-UPGRADE)

- **Parent POM**: `spring-boot-starter-parent` `3.3.11` → `4.1.3`
- **Core Runtime Shift**: Spring Framework `6.1.19` → `7.0.11`; Jackson `2.17.3` → `tools.jackson.core:jackson-databind:3.1.8` (`jackson-annotations:2.21`); Tomcat `10.1.40` → `11.0.27`; Hibernate Validator → `9.1.6.Final` (`jakarta.validation-api:3.1.1`); Logback → `1.5.38`.
- **Test Dependencies**: Added `spring-boot-starter-webmvc-test`; replaced `spring-security-test` with `spring-boot-starter-security-test`.
- **No Unnecessary Overrides**: Zero version overrides added; zero temporary `properties-migrator` dependencies left in `pom.xml`.
- **Status**: `VERIFIED`
