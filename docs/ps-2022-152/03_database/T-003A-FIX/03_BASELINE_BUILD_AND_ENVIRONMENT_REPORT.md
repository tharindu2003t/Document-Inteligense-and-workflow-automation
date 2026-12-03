# 03 — BASELINE BUILD AND ENVIRONMENT REPORT (`T-003A-FIX`)

## 1. Verified Environment
- **OS**: Windows 11 (`10.0.26300.0`, `amd64`)
- **Java / Javac**: Eclipse Temurin OpenJDK `21.0.13.1+2-LTS` (`JAVA_HOME=C:\Users\banda\tools\jdk-21.0.13.1+2`)
- **Maven Wrapper**: `3.3.4` -> Apache Maven `3.9.16`
- **Spring Boot**: `4.1.3` | **Spring Data MongoDB**: `5.1.3` | **MongoDB Driver Sync**: `5.8.1` | **Jakarta Validation**: `3.1.1`

## 2. Baseline Build Result
- `.\mvnw.cmd clean verify` -> Exit Code `1` (`BUG-008`: Windows OneDrive lock on `backend\target\classes\com\documind\enterprise\dto\db`).
- `.\mvnw.cmd verify` -> Exit Code `0`, **`Tests run: 16, Failures: 0, Errors: 0, Skipped: 0`**, `BUILD SUCCESS` (`34.605 s`). Matches prior 16-test report.
