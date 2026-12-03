# 03 — SPRING BOOT COMPATIBILITY REPORT (T-003-PRE)

- **Task ID**: `T-003-PRE` | **Verified Date**: `2026-12-03`
- **Purpose**: Evaluate Spring Boot `3.3.11` support status and Java 21 compatibility using official documentation.

## 1. Official Support Findings (`spring.io`, accessed `2026-12-03`)
| Version | Initial Release | OSS Support End | Commercial Support End | Java 21 | Status as of Dec 2026 |
|---|---|---|---|---|---|
| **Spring Boot 3.3.x** (Current: `3.3.11`) | May 2024 | June 30, 2025 | June 30, 2026 | Yes | **OSS & Commercial EOL** |
| **Spring Boot 3.4.x** | Nov 2024 | Dec 31, 2025 | Dec 31, 2026 | Yes | OSS EOL |
| **Spring Boot 3.5.x** | May 2025 | June 30, 2026 | June 30, 2032 | Yes | OSS EOL (Commercial LTS) |
| **Spring Boot 4.0.x** | Nov 2025 | Dec 31, 2026 | Dec 31, 2027 | Yes | OSS ending Dec 2026 |
| **Spring Boot 4.1.x** | June 2026 | **July 31, 2027** | July 31, 2028 | **Yes** | **RECOMMENDED SUPPORTED** |

## 2. Dependency Compatibility Matrix (`4.1.x` vs `3.3.11`)
- **Java 21**: Supported by both; `4.1.x` built on Spring Framework 7 & Jakarta EE 11 (Servlet 6.1).
- **Spring Data MongoDB & Atlas Driver**: Supported; `4.1.x` adds `MongoOperations.bulkWrite` & Jakarta/Jackson 3 alignment.
- **Spring Security**: `3.3.11` uses Security `6.3.9`; `4.1.x` uses Security `7.x` (strict URL matching; requires `SecurityFilterChain` review).
- **OpenAPI (`springdoc-openapi`)**: `3.3.x` uses `springdoc` `2.x`; `4.1.x` **requires `springdoc-openapi` `3.x`** (`3.0.2+`).
- **Tess4J / JUnit 5 / Mockito / Maven Wrapper `3.9.16`**: Compatible with Java 21 (`@MockitoBean` convention in Boot 4).

## 3. Recommendation
- **Recommended Target**: **Spring Boot `4.1.x`** (for active OSS security maintenance through July 31, 2027) via a dedicated `Stage 03-UPGRADE` **only if approved by the project owner**; otherwise retain `3.3.11` with documented EOL risk acceptance.
- **Status**: `READY_FOR_APPROVAL` (No upgrade executed in `T-003-PRE`).
