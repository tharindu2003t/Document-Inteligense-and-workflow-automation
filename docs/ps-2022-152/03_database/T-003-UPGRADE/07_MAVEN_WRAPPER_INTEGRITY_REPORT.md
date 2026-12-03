# 07 — MAVEN WRAPPER INTEGRITY REPORT (T-003-UPGRADE)

- **Files**: `backend/mvnw`, `backend/mvnw.cmd`, `backend/.mvn/wrapper/maven-wrapper.properties`
- **Configuration**:
  - `wrapperVersion=3.3.4`
  - `distributionType=only-script`
  - `distributionUrl=https://repo.maven.apache.org/maven2/org/apache/maven/apache-maven/3.9.16/apache-maven-3.9.16-bin.zip`
- **Verification**: Uses HTTPS to official `repo.maven.apache.org`; local Maven `3.9.16` binary was SHA-512 verified in `T-001B`. Wrapper `distributionSha256Sum` is not pinned in `maven-wrapper.properties` (recorded as minor hardening item).
- **Status**: `VERIFIED`
