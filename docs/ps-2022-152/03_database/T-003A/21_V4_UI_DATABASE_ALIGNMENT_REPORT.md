# 21 — V4 UI DATABASE ALIGNMENT REPORT (T-003A)

- **Task ID**: `T-003A` | **Reference UI**: `DocuMind_UI_Mockup_V4.html` (2,628 lines)
- **Status**: `IMPLEMENTED (Domain Models & Validation Only — No Business Logic / No Live DB)`

## 1. Alignment Summary
Inspected `DocuMind_UI_Mockup_V4.html` and aligned the `4` approved MongoDB collections (`users`, `documents`, `workflow_logs`, `audit_logs`) and `dto/db/*` contracts:
1. **Department-Specific Management & Access Control**: `UserEntity.department` + `DocumentEntity.department` + `idx_docs_dept_status_created` compound index.
2. **Trilingual OCR & Document-Specific Extracted Fields**: `DocumentEntity.ocrData.extractedFields` (`Map<String, ExtractedField>`) supports per-category fields (HR CV `Applicant name`/`Education`/`Skills`; Finance `Billed entity`/`Invoice date`/`VAT amount`; Procurement `Supplier`; Legal `Agreement type`; Operations `Waybill reference`; IT `Service`).
3. **Independent Verification States & Original vs Corrected Values**: `DocumentEntity.OcrData.fieldsVerified` + `ExtractedField.originalValue` vs `verifiedValue` + `OcrBoundingBox`.
4. **Sequential Approval Stages**: `ApprovalState.stages`, `currentStageIndex`, and `decisions` (`ApprovalStepRecord`) support multi-step Finance approvals (`handleDecision()` in V4 lines 2560–2572).
5. **Cross-Dept Workflows & Activity History**: `WorkflowLogEntity` (`workflow_logs`) + `AuditLogEntity` (`audit_logs`) support V4's `WORKFLOW_LOGS`, Inspector `Session activity`, and CSV Export (`AuditLogDto`).
6. **Search & Filtering**: `DocumentFilterCriteria` supports `department`, `language`, `status`, and `query` (`documentCode`, `originalFilename`, `uploadedBy`).
7. **ATS Removal Preserved**: V4 removed `JOB_ROLES` and `CANDIDATES`; `DocumentCategory.CV_JOB_APPLICATION` routes to `Department.HR` with `DocumentStatus.RECEIVED` (no scoring/ranking/shortlisting).
