# 03 — ENVIRONMENT READINESS REPORT

**Audit Date**: 2026-12-03  
**OS**: Windows  
**Workspace**: `c:\Users\banda\OneDrive\Desktop\Documind workflow\Document-Inteligense-and-workflow-automation`

## 1. Tool & Dependency Matrix

| Component | Proposal Requirement | Observed Status | Readiness | Risk / Action Required |
|---|---|---|---|---|
| **Git** | Required for feature branching (`PS-2022-152`, `develop`, `main`) | `git version 2.56.0.windows.1` | READY | None. |
| **Java JDK** | **Java 21** (Page 1) | `java` / `javac` not on `PATH`; `JAVA_HOME=C:\Users\banda\Downloads\jdk-24_windows-x64_bin\jdk-24.0.1` | NOT_READY | **High Risk**: JDK 24 is in `JAVA_HOME` (not on `PATH`), while proposal specifies Java 21. Install Temurin/Oracle JDK 21 and set `JAVA_HOME` + `PATH`. |
| **Maven** | Build & dependency management for Spring Boot 3.3 | `mvn` not found on `PATH`; `M2_HOME` unset; no `mvnw` wrapper yet | NOT_READY | Install Apache Maven 3.9+ or add Maven Wrapper (`mvnw.cmd`) in Phase 02. |
| **Tesseract OCR** | Trilingual Tess4J OCR (`eng`, `sin`, `tam`) | `tesseract` not on `PATH`; `C:\Program Files\Tesseract-OCR` does not exist; `TESSDATA_PREFIX` unset | NOT_READY | **Blocker for Phase 05**: Install Tesseract 5.x (64-bit Windows) + Tess4J native DLLs (`leptonica`, `libtesseract`). |
| **OCR Language Data** | `eng.traineddata`, `sin.traineddata`, `tam.traineddata` | Not found (`TESSDATA_PREFIX` unset) | NOT_READY | Download official `tessdata_best` or `tessdata_fast` for `eng`, `sin`, `tam` and configure `TESSDATA_PREFIX`. |
| **MongoDB Tools / Atlas** | MongoDB Atlas Cloud Cluster (Replica Set for `@Transactional`) | `C:\Program Files\MongoDB\Server\9.0\bin` exists locally; `mongosh`/`mongod` not on `PATH`; Atlas URI not configured | PARTIAL | Provision free-tier MongoDB Atlas M0 cluster and supply `MONGODB_URI` via environment variable (never commit secrets). |

## 2. Platform-Specific Risks (Windows)
1. **Tess4J Native Libraries**: On Windows, Tess4J requires matching 64-bit Visual C++ Redistributable and `jna.library.path` / `PATH` pointing to Tesseract binaries, plus UTF-8 encoding (`-Dfile.encoding=UTF-8`) for Sinhala/Tamil OCR output.
2. **OneDrive Workspace Path**: The workspace resides under `OneDrive\Desktop\...` with spaces in the path (`Documind workflow`). Maven, Tess4J, and `WatchService` paths must be properly quoted/escaped and `target/` must be in `.gitignore` to avoid OneDrive sync lock contention.
