# 02 — JAVA 21 SETUP PLAN (T-001A)

- **Target Version**: Java 21 LTS (Proposal Page 1)
- **Architecture**: Windows x64 (`AMD64`)
- **Constraint**: Do NOT uninstall or modify the existing `C:\Users\banda\Downloads\jdk-24_windows-x64_bin\jdk-24.0.1` installation. Do NOT modify Machine-wide environment variables without explicit approval.

## 1. Recommended Distribution
- **Official Eclipse Temurin JDK 21 LTS** (Adoptium, Windows x64 `.msi` or `.zip`), e.g. `https://adoptium.net/temurin/releases/?version=21&os=windows&arch=x64`.

## 2. Safe Installation & User-Scope Configuration Plan (Requires Human Approval)
1. **Install JDK 21** into a dedicated directory (e.g., `C:\Program Files\Eclipse Adoptium\jdk-21.x.x-hotspot\`), leaving JDK 24 untouched.
2. **Set User-Scope `JAVA_HOME`** (non-destructive; overrides Machine `JAVA_HOME` in new User terminals without altering Machine registry):
   ```powershell
   [Environment]::SetEnvironmentVariable("JAVA_HOME", "C:\Program Files\Eclipse Adoptium\jdk-21.x.x-hotspot", "User")
   ```
3. **Append `%JAVA_HOME%\bin` to User `PATH`** safely (preserving all existing User `PATH` entries):
   ```powershell
   $currentUserPath = [Environment]::GetEnvironmentVariable("PATH", "User")
   # Prepend %JAVA_HOME%\bin only if not already present
   ```
4. **Verify from a fresh terminal**:
   - `java -version` → `openjdk version "21..."`
   - `javac -version` → `javac 21...`
   - `where.exe java` → resolves to JDK 21 first.

## 3. Approval Status
- **AWAITING_HUMAN_APPROVAL**: No software downloaded or installed; no environment variables modified.
