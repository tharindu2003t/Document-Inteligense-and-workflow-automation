# 11 — SECURITY AND DEPENDENCY REVIEW (T-002A)

- **Task ID**: `T-002A` | **Branch**: `PS-2022-152`

## 1. Spring Boot `3.3.11` Support Status (Official Source)
- **Official `spring.io` Status**: Spring Boot `3.3.x` reached **End of Open Source (OSS) Support on June 30, 2025** (final OSS release `3.3.13` on June 19, 2025; commercial support ended June 30, 2026).
- **Finding**: `backend/pom.xml` currently uses `3.3.11` (aligned with the proposal's `Spring Boot 3.3` requirement), which is **OSS EOL**. No silent upgrade was performed; upgrading to `3.3.13` or a supported `3.4.x`/`3.5.x` line requires explicit human approval.

## 2. Managed Dependency Versions (`pom.xml` Observed)
- `spring-boot-starter-parent`: `3.3.11`
- `spring-security`: `6.3.9` | `tomcat-embed-core`: `10.1.40` | `jackson`: `2.17.3` | `lombok`: `1.18.38`
- **Vulnerability Scan**: `NOT_VERIFIED` — no OWASP Dependency-Check / Trivy / Snyk scan has been executed yet (`PS/2022/219` will integrate automated scanning in Phase 10 CI/CD). **Zero vulnerabilities is NOT claimed.**

## 3. Maven Wrapper & Temporary Security Baseline
- **Maven Wrapper Integrity**: `distributionType=only-script`, pinned to `apache-maven-3.9.16-bin.zip` from `https://repo.maven.apache.org/maven2/...` (`wrapperVersion=3.3.4`). Local checksum verification of the downloaded wrapper binary: `NOT_VERIFIED` beyond Maven's official `wrapper:wrapper` generation.
- **Temporary Security Baseline**: Stateless deny-by-default (`anyRequest().authenticated()`), `UserDetailsServiceAutoConfiguration` excluded, `/api/v1/health` & `/actuator/health` only permitted.
- **Pending Security Controls (Required Before Public Exposure)**:
  1. Phase 04 JWT authentication (`jjwt`) & `OncePerRequestFilter`.
  2. Department-level RBAC & `@PreAuthorize` isolation (`HR` cannot access `FINANCE`).
  3. Automated CVE scanning in CI/CD.
