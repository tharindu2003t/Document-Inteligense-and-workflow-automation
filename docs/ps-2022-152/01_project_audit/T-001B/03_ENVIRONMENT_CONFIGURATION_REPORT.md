# 03 — ENVIRONMENT CONFIGURATION REPORT (T-001B)

- **Task ID**: T-001B
- **Timestamp**: 2026-12-03T07:58:58+05:30
- **Student Number**: PS/2022/152
- **Git Branch**: `PS-2022-152`

## 1. Pre-Change User Environment
- `User JAVA_HOME`: *(unset)*
- `User PATH`: `C:\Users\banda\AppData\Local\Microsoft\WindowsApps;;C:\Program Files\JetBrains\IntelliJ IDEA Community Edition 2025.1.2\bin;;C:\Users\banda\AppData\Local\Python\bin;C:\Users\banda\AppData\Local\Programs\Microsoft VS Code\bin;C:\Users\banda\AppData\Local\Programs\Antigravity IDE\bin;C:\Users\banda\.dotnet\tools;C:\Users\banda\AppData\Roaming\npm`
- `Machine JAVA_HOME`: `C:\Users\banda\Downloads\jdk-24_windows-x64_bin\jdk-24.0.1` *(untouched)*

## 2. Applied User-Scope Changes
- Set `User JAVA_HOME` = `C:\Users\banda\tools\jdk-21.0.13.1+2`
- Prepended `C:\Users\banda\tools\jdk-21.0.13.1+2\bin` and `C:\Users\banda\tools\apache-maven-3.9.16\bin` to `User PATH` (all existing entries preserved; no duplicates; Machine scope untouched).

## 3. Restart Notice
- **Antigravity IDE Restart Required**: `YES` — running IDE terminals inherit the parent IDE's cached environment block (`Process JAVA_HOME` still showed JDK 24 until refreshed). Restarting Antigravity IDE (or opening a fresh external Windows terminal) loads the persistent User-scope `JAVA_HOME` and `PATH` automatically.

## 4. Status
- **Status**: `COMPLETED`
