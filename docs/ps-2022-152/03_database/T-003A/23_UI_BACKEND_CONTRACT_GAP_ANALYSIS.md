# 23 — UI BACKEND CONTRACT GAP ANALYSIS (T-003A)

| Gap ID | V4 Mockup Behavior (`DocuMind_UI_Mockup_V4.html`) | Backend Contract / Approved Policy | Resolution / Status |
|---|---|---|---|
| **GAP-01** | Upload size limit is **20 MB** (line 2474: `20*1024*1024`) | `backend/src/main/resources/application.yml` enforces **`10MB`** (`max-file-size`) | **Do NOT adopt 20 MB**; V4 20 MB is a prototype demo limit. Keep `10MB` backend policy unless owner approves change. |
| **GAP-02** | `handleDroppedFiles` sets `lang: 'UNKNOWN'` before OCR (line 2480) | `SupportedLanguage` enum has `EN`, `SI`, `TA` | Keep `detectedLanguage` **nullable** on `DocumentEntity` until OCR completes (no `UNKNOWN` enum needed). |
| **GAP-03** | Mock `DOC-9001` uses `dept: 'UNASSIGNED'`, `status: 'Needs Routing'` (line 1429) | Proposal Tier 0 SpEL uses `#doc.dept == 'UNCLASSIFIED'` → `AUTO_REJECTED` (`EDL-003`) | `OPEN_DECISION`: Preserved `Department.UNCLASSIFIED`; added `DocumentStatus.NEEDS_ROUTING` for compatibility without altering Tier 0 rule. |
| **GAP-04** | Mock `DOC-5513` persists `status: 'Duplicate Blocked'` in `DOCS` (line 1424) | Backend blocks duplicates at ingestion with **HTTP `409 Conflict`** (unique `fileHash` index) | Duplicates are rejected (`409`) and logged in `audit_logs`, not stored as duplicate `DocumentEntity` rows. |
| **GAP-05** | `DocumentStatus` still contains `HR_SHORTLISTED` & `ATS_REJECTED` | `EDL-007` (`PROPOSED_SCOPE_REMOVAL`) pending academic approval | Marked `@Deprecated(forRemoval = true)` in `DocumentStatus.java`; removed only after academic approval. |
