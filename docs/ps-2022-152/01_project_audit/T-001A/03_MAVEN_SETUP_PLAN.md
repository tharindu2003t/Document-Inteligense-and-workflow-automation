# 03 — MAVEN SETUP PLAN (T-001A)

- **Current Status**: `mvn` not installed; no Maven Wrapper (`mvnw`, `mvnw.cmd`, `.mvn`) exists.
- **Constraint**: Do NOT generate `pom.xml` or wrapper files during `T-001A`. Request approval before installing Maven.

## 1. Options Evaluated
- **Option A (Existing Maven)**: Not available.
- **Option B (Apache Maven 3.9.x User Installation)**: Download official Apache Maven 3.9.x binary zip (`https://maven.apache.org/download.cgi`), extract to `C:\Tools\apache-maven-3.9.x`, and add `bin` to User `PATH`.
- **Option C (Reproducible Maven Wrapper in Phase 02 — Recommended for Team)**: Include `mvnw`, `mvnw.cmd`, and `.mvn/wrapper/maven-wrapper.properties` in the repository during Phase 02 (`PROMPT 002`) so `PS/2022/152`, `PS/2022/219`, `PS/2022/046`, and GitHub Actions CI/CD use the exact same Maven 3.9.x version.

## 2. Recommended Hybrid Path (Requires Human Approval)
1. Install **Apache Maven 3.9.x** locally (User scope) on `PS/2022/152`'s machine after JDK 21 is configured, **OR** bootstrap Maven Wrapper (`mvnw`) during Phase 02 once JDK 21 is active.
2. Verify in a fresh terminal: `mvn -version` reports **Apache Maven 3.9.x** and **Java version: 21.x.x**.
3. Commit Maven Wrapper files in Phase 02 (`PROMPT 002`) so `PS/2022/046` and CI do not require manual Maven installation.

## 3. Approval Status
- **AWAITING_HUMAN_APPROVAL**: No Maven binaries or wrapper files created.
