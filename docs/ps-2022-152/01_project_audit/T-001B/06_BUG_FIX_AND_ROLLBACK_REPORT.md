# 06 — BUG FIX AND ROLLBACK REPORT (T-001B)

- **Task ID**: T-001B
- **Timestamp**: 2026-12-03T07:59:21+05:30
- **Student Number**: PS/2022/152
- **Git Branch**: `PS-2022-152`

## 1. Issues Encountered & Applied Fixes
1. **`BUG-002` (Partial Resolution)**: Missing Java 21 and Maven 3.9.x on `PATH` / `JAVA_HOME` mismatch resolved via User-scope Eclipse Temurin JDK `21.0.13.1+2` and Apache Maven `3.9.16`. Remaining `BUG-002` items (Tesseract OCR, `eng`/`sin`/`tam` `traineddata`, MongoDB Atlas URI) are intentionally deferred to Phases 03 and 05.
2. **PowerShell `Invoke-WebRequest` Stall**: Initial download (`task-103`) stalled due to PowerShell 5.1 progress bar rendering; switched to `curl.exe -sSL` with `$ProgressPreference = "SilentlyContinue"`.
3. **Smoke Test BOM Error**: `Set-Content -Encoding UTF8` added a UTF-8 BOM rejected by `javac`; fixed by writing UTF-8 without BOM.

## 2. Rollback Instructions
To revert all `T-001B` environment changes cleanly:
```powershell
# 1. Remove User JAVA_HOME
[Environment]::SetEnvironmentVariable("JAVA_HOME", $null, "User")

# 2. Remove JDK 21 and Maven entries from User PATH
$p = ([Environment]::GetEnvironmentVariable("PATH", "User") -split ';') |
     Where-Object { $_ -ne "C:\Users\banda\tools\jdk-21.0.13.1+2\bin" -and $_ -ne "C:\Users\banda\tools\apache-maven-3.9.16\bin" }
[Environment]::SetEnvironmentVariable("PATH", ($p -join ';'), "User")

# 3. Delete extracted tool directories (optional)
Remove-Item -Recurse -Force "C:\Users\banda\tools\jdk-21.0.13.1+2", "C:\Users\banda\tools\apache-maven-3.9.16"
```

## 3. Status
- **Status**: `COMPLETED`
