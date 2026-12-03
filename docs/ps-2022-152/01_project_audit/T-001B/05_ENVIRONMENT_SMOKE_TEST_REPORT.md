# 05 — ENVIRONMENT SMOKE TEST REPORT (T-001B)

- **Task ID**: T-001B
- **Timestamp**: 2026-12-03T07:59:21+05:30
- **Student Number**: PS/2022/152
- **Git Branch**: `PS-2022-152`

## 1. Smoke Test Execution
- **Location**: Temporary directory `%TEMP%\documind_jdk21_smoke` (outside repository; deleted after run).
- **Initial Error**: PowerShell `Set-Content -Encoding UTF8` wrote a UTF-8 BOM (`\ufeff`), causing `javac` to fail with `error: illegal character: '\ufeff'`.
- **Applied Fix**: Re-wrote `SmokeTest.java` using `[System.IO.File]::WriteAllText(..., [System.Text.UTF8Encoding]::new($false))` (UTF-8 without BOM).
- **Commands**: `javac SmokeTest.java` and `java -cp $smokeDir SmokeTest`
- **Actual Output**:
  ```text
  SMOKE_OK|java.version=21.0.13.1|java.home=C:\Users\banda\tools\jdk-21.0.13.1+2
  ```

## 2. Status
- **Status**: `PASSED`
