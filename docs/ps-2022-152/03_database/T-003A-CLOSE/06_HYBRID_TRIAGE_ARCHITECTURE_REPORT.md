# 06 — HYBRID TRIAGE ARCHITECTURE REPORT (`T-003A-CLOSE`)

- **Decision**: `EDL-003` (`HYBRID_INTELLIGENT_TRIAGE` — Owner Approved; academic approval pending).
- **Domain Model Alignment (`DocumentEntity.java`)**:
  - Kept `ocrConfidence` (`[0.0, 100.0]`) strictly for OCR text quality.
  - Added `classificationConfidence` (`[0.0, 100.0]`, `isClassificationConfidenceFinite()`) for category/department prediction confidence.
  - Added `triageReason` (`@Size(max = 500)`) to record why a document entered `NEEDS_ROUTING`, `AUTO_REJECTED`, or `PROCESSING_FAILED`.
- **5 Distinct Hybrid Outcomes**:
  1. Unsafe/invalid file -> `AUTO_REJECTED` / `REJECTED` (never routed to ordinary dept queues).
  2. Valid + reliable classification -> auto-routed to target `Department`.
  3. Valid + uncertain classification -> `Department.UNCLASSIFIED` + `DocumentStatus.NEEDS_ROUTING` (manual triage).
  4. Technical OCR/classification error -> `DocumentStatus.PROCESSING_FAILED` + `ocrData.extractionError`.
  5. Authorized manual resolution -> auditable via `audit_logs` & `workflow_logs`.
- **No Unapproved Thresholds**: Proposed `60%`/`74%` thresholds from `T-003A-FIX` are **not** activated in code.
