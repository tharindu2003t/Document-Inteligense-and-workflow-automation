# 02 — HYBRID DOCUMENT TRIAGE EXPLAINED (සරල සිංහල + English Guide)

- **Decision**: `EDL-003` (`HYBRID_INTELLIGENT_TRIAGE`).
- **කලින් තිබුණු ක්‍රමය vs අලුත් Hybrid ක්‍රමය**:
  - *පෙර Proposal*: `UNCLASSIFIED` හැම document එකක්ම `AUTO_REJECTED` කිරීම.
  - *අලුත් Hybrid ක්‍රමය*:
    1. Unsafe/invalid file -> `AUTO_REJECTED` / `REJECTED` (department queue වලට නොයයි).
    2. Valid + පැහැදිලි category -> Auto-route to target `Department`.
    3. Valid + uncertain classification -> `NEEDS_ROUTING` (`Department.UNCLASSIFIED`) — මිනිස් reviewer කෙනෙකුට manual triage කිරීමට.
    4. Technical OCR error -> `PROCESSING_FAILED` (`ocrData.extractionError`).
- **සටහන**: Actual Gatekeeper engine එක Phase 06 හිදී implement වේ; `T-003A-CLOSE` හිදී domain model (`DocumentEntity`) එයට සූදානම් කර ඇත.
