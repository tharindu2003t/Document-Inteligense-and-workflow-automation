# 13 — V4 UI REQUIREMENTS TRACEABILITY REPORT (`T-003A-FIX`)

| V4 UI Feature | Classification | Evidence / Gap |
|---|---|---|
| Department dashboards & stats | `IMPLEMENTED_DOMAIN_MODEL` | `Department`, `idx_docs_dept_status_created` |
| Multi-doc ingestion & 20 MB UI limit | `SIMULATED_UI_ONLY` / `PLANNED_BACKEND_FEATURE` | Backend enforces `10MB` (`GAP-01`) |
| SHA-256 fingerprint metadata | `IMPLEMENTED_AND_TESTED` | `DocumentEntity.fileHash` (`^[a-f0-9]{64}$`); hashing `PS/2022/046` |
| Trilingual OCR & extracted fields | `IMPLEMENTED_AND_TESTED` | `OcrData`, `ExtractedField`, `OcrBoundingBox` |
| Independent verification & original/corrected values | `IMPLEMENTED_AND_TESTED` | `fieldsVerified`, `originalValue`, `verifiedValue` |
| Sequential approvals & cross-dept workflows | `IMPLEMENTED_AND_TESTED` | `ApprovalState`, `WorkflowLogEntity` |
| Search, filters & CSV export | `PLANNED_BACKEND_FEATURE` / `DEFERRED_MEMBER_FEATURE` | `DocumentFilterCriteria`; export `PS/2022/046` |
| Unassigned triage vs Tier 0 auto-reject | `OPEN_ARCHITECTURE_DECISION` | `EDL-003` |
