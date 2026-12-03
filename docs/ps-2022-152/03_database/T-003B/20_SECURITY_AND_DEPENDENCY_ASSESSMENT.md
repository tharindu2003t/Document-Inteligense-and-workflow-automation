# 20 — Security and Dependency Assessment

## 1. Dependencies (`evidence/dependency_tree.txt`, `dependency_list.txt`, `CURRENTLY_REVERIFIED`)
`pom.xml` unchanged by Stage B; no dependency added. Resolved: Spring Boot 4.1.3, Spring Data MongoDB 5.1.3, Spring Data Commons 4.1.3, MongoDB driver 5.8.1, Lombok 1.18.48 (optional), Mockito 5.23.0 (test, from `spring-boot-starter-test`). No unexpected dependency changes versus the declared POM.

## 2. Vulnerability scanning — **NOT_VERIFIED**
| Item | Value |
|---|---|
| Scanner | None run. `trivy`, `grype`, `dependency-check` are not installed on this machine (checked with `Get-Command`). |
| Reason not installed here | Installing a scanner and downloading its vulnerability database requires network access/software install not authorised for this task ("do not install unnecessary software", sandboxed network). |
| Scan date / DB freshness / results | n/a |
| Carry-over | `T-003-UPGRADE` already recorded the CVE scan as `NOT_VERIFIED`. This task does not change it. |
| Claim | **No claim of zero vulnerabilities is made.** |
Recommendation: owner-approved free scan (OWASP Dependency-Check or Trivy filesystem mode on `pom.xml`) before T-003C connects to a real database.

## 3. Maven Wrapper integrity — **NOT_VERIFIED / not enforced**
`backend/.mvn/wrapper/maven-wrapper.properties` (`evidence/maven_wrapper_properties.txt`): `wrapperVersion=3.3.4`, `distributionType=only-script`, `distributionUrl=https://repo.maven.apache.org/maven2/org/apache/maven/apache-maven/3.9.16/apache-maven-3.9.16-bin.zip` (official Maven Central, HTTPS). **No `distributionSha256Sum` is configured**, so the wrapper does not verify the downloaded distribution. Apache publishes SHA-512 for the distribution, but the wrapper property is SHA-256 only; no SHA-512 was placed in it and no value was invented or downloaded. Maven 3.9.16 is what actually runs (`mvnw -v`). Independent verification remains the owner's follow-up.

## 4. Credential and secret review (inspected scope)
Pattern scan of all new Java sources (`mongodb://`, `mongodb+srv`, `apikey`, `secret=`, bearer tokens, private keys) → 0 hits. Fixtures use a placeholder hash and `@example.com`. `application*.yml` contain no URI/credentials (example file has commented placeholders only). Runtime logs: no credentials. The only secret-like string in build output is the test sentinel `sensitive-db-secret-do-not-leak`.

## 5. Security regression
Existing security tests (`HealthAndSecurityBaselineTest`, `GlobalExceptionHandlerTest`, `DomainSecurityAndBoundaryTest`) all pass unchanged: `/actuator/env` 401, `/api/v1/documents` 401, password hash JSON-ignored, `storageRef` traversal blocked, 20 MiB limit, bounding-box bounds, confidence ranges, audit metadata guard, ATS statuses flagged.

## 6. Residual limitations
Repository-level scoping/sorting guards are not authorization; audit immutability not provided; email uniqueness is case-sensitive; no scanner evidence. None is a confirmed high/critical vulnerability (none could be confirmed *or* excluded).
