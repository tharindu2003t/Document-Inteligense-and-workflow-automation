# 06 — MAVEN WRAPPER AND DEPENDENCY SECURITY EXPLAINED

- **Maven Wrapper (`maven-wrapper.properties`)**:
  - `apache-maven-3.9.16-bin.zip` download කරන URL එක තිබුණත් `distributionSha256Sum` නැත.
  - Maven Central පරීක්ෂා කළ විට `.sha512` ඇතත් `.sha256` (`404 Not Found`) නොමැති නිසා `NOT_VERIFIED` ලෙස සටහන් කළෙමු. **කවදාවත් SHA-512 අගයක් SHA-256 property එකට දමන්න එපා!**
- **Dependency Vulnerability Scan**:
  - `trivy`, `grype`, `dependency-check` local machine එකේ install කර නොමැති නිසා `NOT_VERIFIED` ලෙස වාර්තා කර ඇත (`0 vulnerabilities` යැයි බොරු නොකියමු).
