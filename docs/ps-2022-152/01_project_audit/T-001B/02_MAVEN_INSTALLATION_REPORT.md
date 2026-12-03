# 02 — MAVEN INSTALLATION REPORT (T-001B)

- **Task ID**: T-001B
- **Timestamp**: 2026-12-03T07:58:58+05:30
- **Student Number**: PS/2022/152
- **Git Branch**: `PS-2022-152`

## 1. Actions Performed
1. Confirmed no existing Maven installation or wrapper (`mvnw`, `mvnw.cmd`, `.mvn`) existed.
2. Located latest stable Maven 3.9.x from official source (`https://maven.apache.org/download.cgi`): `apache-maven-3.9.16-bin.zip`.
3. Downloaded from `https://dlcdn.apache.org/maven/maven-3/3.9.16/binaries/apache-maven-3.9.16-bin.zip` and official `.sha512` from `https://downloads.apache.org/maven/maven-3/3.9.16/binaries/apache-maven-3.9.16-bin.zip.sha512`.
4. Verified SHA-512 checksum:
   - **Expected**: `ed41650d42485cfc243fad22158caf9cbb5dc408ce7a09ddb94dd42a019de929ca43065bfa450612cf12bf78b5cafa3884b96c090de326ff590448c933454af3`
   - **Actual**: `ed41650d42485cfc243fad22158caf9cbb5dc408ce7a09ddb94dd42a019de929ca43065bfa450612cf12bf78b5cafa3884b96c090de326ff590448c933454af3` (MATCH)
5. Extracted to `C:\Users\banda\tools\apache-maven-3.9.16` and removed temporary ZIP.
6. Did NOT create `pom.xml` or Maven Wrapper files (reserved for `PROMPT 002`).

## 2. Exact Installed Version & Runtime
- `Apache Maven 3.9.16 (2bdd9fddda4b155ebf8000e807eb73fd829a51d5)`
- `Maven home: C:\Users\banda\tools\apache-maven-3.9.16`
- `Java version: 21.0.13.1, vendor: Eclipse Adoptium, runtime: C:\Users\banda\tools\jdk-21.0.13.1+2`

## 3. Limitations & Status
- **Status**: `COMPLETED`
