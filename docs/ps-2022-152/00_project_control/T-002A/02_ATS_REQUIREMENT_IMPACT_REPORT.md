# 02 — ATS REQUIREMENT IMPACT REPORT (T-002A)

- **Task ID**: `T-002A` | **Branch**: `PS-2022-152`

## 1. Affected Requirements & Artifacts
| Artifact / Requirement | Impact | New Status |
|---|---|---|
| Proposal Page 3 (`REQ-011` / `RTM-10`): `POST /api/v1/hr/jobs`, Skills 50% + Exp 30% + Edu 20%, `>=70%` `HR_SHORTLISTED`, `<70%` `ATS_REJECTED` | Removed from active implementation; CV/job application document routing to `HR` preserved. | `PROPOSED_SCOPE_REMOVAL` (Pending Academic Approval) |
| Proposal Page 3 (`REQ-008` / `RTM-07`): `job_roles` MongoDB collection | Excluded from Phase 03 database schema (`4` core collections remain: `users`, `documents`, `workflow_logs`, `audit_logs`). | `PROPOSED_SCOPE_REMOVAL` |
| `08_TEST_ACCEPTANCE_PLAN.md`: `AT-ATS-01` through `AT-ATS-05` | Removed from active test execution; replaced by CV classification & HR routing tests. | `PROPOSED_SCOPE_REMOVAL` |
| `documind_enterprise_document_intelligence_governance_suite.html` (HR tab, `JOB_ROLES`, `CANDIDATES`) | Preserved unmodified as historical mockup; `PS/2022/219` excludes ATS screens from live integration. | `PROPOSED_SCOPE_REMOVAL` (UI Mockup Untouched) |

## 2. Existing ATS Source Code & Controlled Removal Plan
- **Observed in `backend/src/main/java/com/documind/enterprise/domain/DocumentStatus.java`**:
  - Line 4: Javadoc references `ATS`.
  - Line 14: `HR_SHORTLISTED`
  - Line 15: `ATS_REJECTED`
- **Controlled Removal Plan** *(Not executed in `T-002A`)*: After human approval of `T-002A` cleanup (in Phase 03), remove `HR_SHORTLISTED` and `ATS_REJECTED` from `DocumentStatus.java`, update Javadoc, and re-run `.\mvnw.cmd clean verify`.
