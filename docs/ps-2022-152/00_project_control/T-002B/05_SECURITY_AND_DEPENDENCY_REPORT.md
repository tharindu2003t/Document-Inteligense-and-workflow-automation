# 05 — SECURITY AND DEPENDENCY REPORT (T-002B)

## 1. Spring Boot Support Status & Upgrade Recommendation
- **Current Version**: `3.3.11` (aligned with Proposal Page 1 `Spring Boot 3.3`).
- **Official Lifecycle Check (`spring.io` as of Dec 2026)**:
  - `3.3.x`: OSS EOL June 30, 2025 (`3.3.13` final OSS).
  - `3.4.x`: OSS EOL Dec 31, 2025.
  - `3.5.x`: OSS EOL June 30, 2026 (Commercial until June 30, 2032).
  - **Currently OSS-Supported (Java 21 Compatible)**: **Spring Boot `4.0.x`** (OSS until Dec 31, 2026) and **Spring Boot `4.1.x`** (OSS until July 31, 2027).
- **Recommendation**: Retain `3.3.11` for academic proposal alignment unless the project owner approves upgrading to `4.1.x` before public deployment. Do NOT publicly deploy `3.3.11` without JWT, RBAC, and CVE scanning.

## 2. Vulnerability & Integrity Status
- **Local Scanners (`trivy`, `grype`, `dependency-check`)**: Not installed (`where.exe` returned none) → Vulnerability scan is **`NOT_VERIFIED`**.
- **Maven Wrapper**: `wrapperVersion=3.3.4`, `only-script`, pinned to `apache-maven-3.9.16-bin.zip`.
- **Pending Security Controls**: Phase 04 JWT (`jjwt`) and department-level `@PreAuthorize` isolation.
