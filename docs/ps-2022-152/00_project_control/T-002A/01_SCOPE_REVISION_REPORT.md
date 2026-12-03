# 01 — SCOPE REVISION REPORT (T-002A)

- **Task ID**: `T-002A`
- **Timestamp**: 2026-12-03T08:47:59+05:30
- **Owner**: `PS/2022/152` | **Branch**: `PS-2022-152`

## 1. Scope Revision Summary
- **Project Focus**: Remains strictly **AI-Powered Document Intelligence and Enterprise Workflow Automation**.
- **Removed from Active Scope (`PROPOSED_SCOPE_REMOVAL`)**: Dedicated Applicant Tracking System (ATS) & recruitment management subsystem (job vacancy CRUD, candidate scoring 50/30/20, 70% shortlisting threshold, candidate ranking, recruitment analytics dashboard, `job_roles` collection, ATS endpoints/UI/tests).
- **Preserved Scope**: CVs and job applications remain supported document categories processed through:
  `Document Ingestion → SHA-256 Duplicate Detection → Trilingual OCR → Classification → Smart Gatekeeper Validation → Automatic Department Routing → HR Department Review → Audit Logging`.
- **Approval Governance**:
  - **Project Owner Approval**: `APPROVED` (by project owner in `T-002A` directive).
  - **Academic Approval (COSC 32133 / BECS 32263)**: `PENDING_ACADEMIC_APPROVAL` (no formal lecturer/module-coordinator approval artifact exists in the repository; original proposal PDF and HTML mockup remain unmodified).
