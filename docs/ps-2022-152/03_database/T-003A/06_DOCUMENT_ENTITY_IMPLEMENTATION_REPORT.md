# 06 — DOCUMENT ENTITY IMPLEMENTATION REPORT (`T-003A`)

- **Source**: `backend/src/main/java/com/documind/enterprise/model/DocumentEntity.java`
- **Collection**: `documents` | **Compound Index**: `idx_docs_dept_status_created` (`department: 1, status: 1, createdAt: -1`)

## 1. Core Metadata & Integrity (`T-003A-FIX` Hardened)
- `documentCode` (`@NotBlank`, `@Size(max=64)`, `@Indexed(unique=true)`).
- `fileHash` (`@NotBlank`, `@Pattern("^[a-f0-9]{64}$")`, `@Indexed(unique=true)`).
- `originalFilename` (`@NotBlank`, `@Size(max=255)` — metadata only, never trusted as path).
- `mimeType` (`@NotBlank`, `@Size(max=127)`), `fileSizeBytes` (`@Positive`, `@Max(10_485_760L)` matching `10MB` in `application.yml`).
- `storageRef` (`@NotBlank`, `@Size(max=128)`, strict `YYYY/MM/<uuid>[.ext]` `@Pattern` blocking `../`, `\`, leading `/`, and drive letters).
- `channel` (`IntakeChannel`), `department` (`Department`), `category` (`DocumentCategory`), `status` (`DocumentStatus`), `uploadedBy` (`@NotBlank`, `@Size(max=64)`).
- Lifecycle-optional fields (`detectedLanguage`, `ocrConfidence`, `ocrData`, `approvalState`) remain nullable at initial ingestion.
- Optimistic locking: `@Version Long version`.
