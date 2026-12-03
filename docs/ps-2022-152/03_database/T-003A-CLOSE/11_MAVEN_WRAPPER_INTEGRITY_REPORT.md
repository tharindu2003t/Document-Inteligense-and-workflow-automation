# 11 — MAVEN WRAPPER INTEGRITY REPORT (`T-003A-CLOSE`)

- **File**: `backend/.mvn/wrapper/maven-wrapper.properties`
  - `wrapperVersion=3.3.4`
  - `distributionType=only-script`
  - `distributionUrl=https://repo.maven.apache.org/maven2/org/apache/maven/apache-maven/3.9.16/apache-maven-3.9.16-bin.zip`
- **Online Checksum Probe**:
  - `apache-maven-3.9.16-bin.zip.sha512`: Reachable (`128` hex chars).
  - `apache-maven-3.9.16-bin.zip.sha256`: HTTP `404 Not Found` on Maven Central.
- **Result**: **`NOT_VERIFIED`** — Per security policy, a SHA-512 digest must not be substituted into `distributionSha256Sum`, and no checksum was invented. Recommend verifying official Apache `.sha512` locally in CI/CD (`PS/2022/219`).
