# 04 — DEPENDENCY & CONFIGURATION REPORT (T-002)

- **Task ID**: `T-002` | **Branch**: `PS-2022-152` | **Student**: `PS/2022/152`

## 1. Spring Boot Managed Dependencies (`3.3.11`)
- `spring-boot-starter-web:3.3.11` (Tomcat `10.1.40`, Jackson `2.17.3`)
- `spring-boot-starter-validation:3.3.11`
- `spring-boot-starter-security:3.3.11` (`spring-security-config:6.3.9`, `spring-security-web:6.3.9`)
- `spring-boot-starter-actuator:3.3.11`
- `lombok:1.18.38` (`optional`)
- Test: `spring-boot-starter-test`, `spring-security-test`

## 2. Vulnerability Scanner Limitation
- No automated OWASP Dependency-Check / Snyk / Trivy plugin was executed in Phase 02. Therefore, **zero vulnerabilities is NOT claimed**; automated dependency scanning will be integrated into GitHub Actions CI/CD in Phase 10.
