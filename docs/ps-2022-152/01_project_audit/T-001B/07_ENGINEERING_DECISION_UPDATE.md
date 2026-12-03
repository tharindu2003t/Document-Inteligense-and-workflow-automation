# 07 — ENGINEERING DECISION UPDATE (T-001B)

- **Task ID**: T-001B
- **Timestamp**: 2026-12-03T07:59:21+05:30
- **Student Number**: PS/2022/152
- **Git Branch**: `PS-2022-152`

| Decision ID | Decision | Status | Notes |
|---|---|---|---|
| **EDL-001** | Use **Java 21** as the project target | **APPROVED** | Temurin JDK `21.0.13.1+2` installed and verified. |
| **EDL-002** | Standardize backend API versioning under **`/api/v1/`** | **APPROVED** | Static `/api/v2/ingest/webhook` text in HTML to be aligned by `PS/2022/219`. |
| **EDL-003** | Preserve proposal's **`UNCLASSIFIED` auto-rejection** rule | **OPEN_DECISION** | Proposal rule preserved; no silent `UNASSIGNED` triage exception added without separate human approval. |
| **EDL-004** | Restricted application-controlled **SpEL evaluation** | **APPROVED** | Must use `SimpleEvaluationContext` + security tests; never evaluate user expressions. |
| **EDL-005** | Normalized **OCR bounding boxes** (`1-based` page, top-left origin) | **APPROVED** | `[0.0, 1.0]` normalized coordinates per extracted field. |
