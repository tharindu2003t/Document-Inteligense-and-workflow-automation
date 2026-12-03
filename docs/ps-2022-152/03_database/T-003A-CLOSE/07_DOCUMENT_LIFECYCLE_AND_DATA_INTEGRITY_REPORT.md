# 07 — DOCUMENT LIFECYCLE AND DATA INTEGRITY REPORT (`T-003A-CLOSE`)

- **Lifecycle Matrix**:
  - `RECEIVED` / `INGESTED`: Initial ingestion (`ocrConfidence`, `classificationConfidence`, `ocrData`, `approvalState` nullable).
  - `EXTRACTED` / `PENDING_VERIFICATION` / `IN_REVIEW` / `VERIFIED`: OCR complete & Verification Studio states.
  - `NEEDS_ROUTING`: Valid document awaiting authorized manual triage (`EDL-003`).
  - `PROCESSING_FAILED`: Technical OCR/classification failure (`ocrData.extractionError`).
  - `PENDING_APPROVAL` -> `APPROVED` / `REJECTED`: Dynamic approval states.
  - `AUTO_REJECTED`: Tier 0 rejection.
  - `HR_SHORTLISTED`, `ATS_REJECTED`: `@Deprecated(forRemoval = true)`, guarded by `isDeprecatedAtsStatus()` (`EDL-007`).
- **Semantic Distinction**: `UNCLASSIFIED` (unknown category/dept before routing) is not an ordinary employee department; `NEEDS_ROUTING` represents the V4 UI `"Needs Routing"` / `"UNASSIGNED"` triage queue without adding redundant enum values.
