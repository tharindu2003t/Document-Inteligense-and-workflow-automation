# 22 — V4 FEATURE TO DOMAIN MODEL TRACEABILITY MATRIX (T-003A)

| V4 UI Feature (`DocuMind_UI_Mockup_V4.html`) | Line Ref | Domain Model / DTO Contract | Impl. Status |
|---|---|---|---|
| Dept & Admin Login (`DEPT_DEFAULTS`, `PROJECT_MEMBERS`) | L1401–1414 | `UserEntity` (`users`), `UserSummaryDto` (no `passwordHash`) | `IMPLEMENTED` (Model) / `SIMULATED` (V4 UI) / `PLANNED` (JWT Phase 04) |
| Multiple-Document Upload & SHA-256 (`handleDroppedFiles`) | L2470–2485 | `DocumentEntity.fileHash` (`@Pattern` 64-hex, `@Indexed(unique=true)`), `storageRef` | `IMPLEMENTED` (Model) / `SIMULATED` (V4 UI) / `PLANNED` (Phase 06) |
| HR Document Queue (CVs without ATS scoring) | L1419–1423, L2274–2282 | `DocumentCategory.CV_JOB_APPLICATION`, `Department.HR`, `DocumentStatus.RECEIVED` | `IMPLEMENTED` (Model) / `SIMULATED` (V4 UI) |
| Dual-Pane Verification Studio (`studioStates`, `studioFields`) | L1362–1396, L2328–2343 | `OcrData.fieldsVerified`, `ExtractedField` (`originalValue`, `verifiedValue`, `OcrBoundingBox`) | `IMPLEMENTED` (Model) / `SIMULATED` (V4 UI) / `PLANNED` (Phase 05) |
| Sequential Finance Approvals (`handleDecision`) | L2284–2326, L2560–2572 | `ApprovalState` (`tier`, `totalAmount`, `stages`, `currentStageIndex`, `decisions`) | `IMPLEMENTED` (Model) / `SIMULATED` (V4 UI) / `PLANNED` (Phase 08) |
| Admin Triage (`assignDept`) | L2345–2381, L2574–2599 | `DocumentEntity.department`, `DocumentStatus.NEEDS_ROUTING`, `WorkflowLogEntity` | `IMPLEMENTED` (Model) / `SIMULATED` (V4 UI) / `OPEN_DECISION` (`EDL-003`) |
| Cross-Dept Workflow Tracker (`WORKFLOW_LOGS`) | L1433–1497 | `WorkflowLogEntity` (`workflow_logs`), `WorkflowLogDto` | `IMPLEMENTED` (Model) / `SIMULATED` (V4 UI) / `PLANNED` (Phase 09) |
| Records Search, Lang & Status Filter (`recordMatches`) | L2383–2420, L2606–2618 | `DocumentFilterCriteria`, `idx_docs_dept_status_created` | `IMPLEMENTED` (Model) / `SIMULATED` (V4 UI) / `PLANNED` (T-003B/D) |
| Inspector Activity & CSV Export (`demoActivity`, `csvCell`) | L2602–2621 | `AuditLogEntity` (`audit_logs`), `AuditLogDto` | `IMPLEMENTED` (Model) / `SIMULATED` (V4 UI) / `PLANNED` (Phase 09/11) |
