# 05 — DOCUMENT ENTITY CODE WALKTHROUGH (`DocumentEntity.java`)

- **Location**: `backend/src/main/java/com/documind/enterprise/model/DocumentEntity.java` (lines 1–234)
- **Collection**: `documents` | **Compound Index**: `idx_docs_dept_status_created`

## 1. Lifecycle-Aware Design
Document එකක් මුලින්ම upload වෙනකොට (`RECEIVED` / `INGESTED`) OCR හෝ Approval data නැහැ. ඒ නිසා `detectedLanguage`, `ocrConfidence`, `ocrData`, `approvalState` nullable ලෙස තබා ඇත.

## 2. Security & Integrity Rules (`T-003A-FIX`)
- `fileHash`: `^[a-f0-9]{64}$` — 64-character lowercase SHA-256 hex format එක check කරයි (duplicate detection logic එක `PS/2022/046` විසින් පසුව implement කරයි).
- `fileSizeBytes`: `@Positive` සහ `@Max(MAX_FILE_SIZE_BYTES)` (`10,485,760` bytes = `10MB` in `application.yml`).
- `storageRef`: `^\d{4}/(0[1-9]|1[0-2])/[0-9a-f]{8}-...$` — `../` හෝ `C:\` වැනි path traversal inputs block කරයි.
- `version` (`@Version Long`): Concurrent updates detect කිරීමට.
- `isOcrConfidenceFinite()` & `isTemporalOrderValid()`: `NaN`/`Infinity` සහ `updatedAt < createdAt` වැළැක්වීමට.
