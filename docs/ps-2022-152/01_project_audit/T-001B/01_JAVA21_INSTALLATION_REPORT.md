# 01 — JAVA 21 INSTALLATION REPORT (T-001B)

- **Task ID**: T-001B
- **Timestamp**: 2026-12-03T07:58:58+05:30
- **Student Number**: PS/2022/152
- **Git Branch**: `PS-2022-152`

## 1. Actions Performed
1. Verified Windows architecture (`AMD64`) and confirmed no existing Java 21 installation was present.
2. Queried official Eclipse Adoptium API (`https://api.adoptium.net/v3/assets/latest/21/hotspot?architecture=x64&image_type=jdk&os=windows`).
3. Downloaded official portable ZIP: `OpenJDK21U-jdk_x64_windows_hotspot_21.0.13.1_2.zip` from `https://github.com/adoptium/temurin21-binaries/releases/download/jdk-21.0.13.1%2B2/OpenJDK21U-jdk_x64_windows_hotspot_21.0.13.1_2.zip`.
4. Verified SHA-256 checksum:
   - **Expected**: `bbebea1469996b276683c9299c227b294f85c847039c82633218186a4ad4fbf2`
   - **Actual**: `bbebea1469996b276683c9299c227b294f85c847039c82633218186a4ad4fbf2` (MATCH)
5. Extracted to user-owned directory: `C:\Users\banda\tools\jdk-21.0.13.1+2` and removed temporary ZIP.
6. Verified existing JDK 24 (`C:\Users\banda\Downloads\jdk-24_windows-x64_bin\jdk-24.0.1`) remains preserved (`Test-Path` = `True`).

## 2. Exact Installed Version
- `openjdk version "21.0.13.1" 2026-11-17 LTS`
- `OpenJDK Runtime Environment Temurin-21.0.13.1+2 (build 21.0.13.1+2-LTS)`
- `javac 21.0.13.1`

## 3. Limitations & Status
- **Limitation**: Current Antigravity IDE session still caches pre-change `Process` environment until IDE restart.
- **Status**: `COMPLETED`
