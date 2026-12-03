# 15 — Hybrid Triage Query Contract Report (EDL-003)

## 1. Domain facts inspected (`DocumentStatus`, `Department`, `DocumentEntity`)
Statuses: `INGESTED, EXTRACTED, RECEIVED, IN_REVIEW, VERIFIED, PENDING_VERIFICATION, PENDING_APPROVAL, NEEDS_ROUTING, APPROVED, REJECTED, AUTO_REJECTED, PROCESSING_FAILED` (+ deprecated `HR_SHORTLISTED`, `ATS_REJECTED`). Related fields: `department` (incl. `UNCLASSIFIED`), `classificationConfidence` (0–100, Double), `triageReason` (≤500), `ocrConfidence` (distinct).

## 2. Mapping of EDL-003 categories to queries
| EDL-003 category | Representation | Repository support |
|---|---|---|
| Reliable classification | routed department + progressing status | `findByDepartmentAndStatus` |
| Uncertain classification | `NEEDS_ROUTING` (+ `triageReason`, low `classificationConfidence`) | `findManualTriageQueue` |
| Unassigned destination | `department = UNCLASSIFIED` | `findByDepartment(UNCLASSIFIED,…)` (**not** treated as ordinary visible docs; triage uses the status) |
| Invalid/unsafe | `AUTO_REJECTED` / `REJECTED` | `findByStatus` / dept+status |
| Technical failure | `PROCESSING_FAILED` | `findByStatus` / dept+status |
| Authorized manual review | service-layer | not implemented |

`findManualTriageQueue(Pageable)` (default method, `DocumentRepository` line 65) is exactly `findByStatus(NEEDS_ROUTING, pageable)`: bounded, one place where the status is hard-coded, excludes failures and rejections, applies **no confidence threshold** (none is approved).

## 3. Limitations
- No dedicated "uncertain" status exists; an `UNCLASSIFIED` document with a different status (e.g., `RECEIVED`) is *not* in the queue. If the future Gatekeeper uses `UNCLASSIFIED` department without `NEEDS_ROUTING`, the queue would miss it — owner/EDL-003 follow-up (BUG-004 already tracks `UNASSIGNED` vs `UNCLASSIFIED`).
- Sorting for triage should use `createdAt` (default) — index `{status:1, createdAt:-1}` proposed.
- Access: only authorised reviewers/managers (future T-004 roles; owner decision on which `UserRole`s). Not implemented.
- Academic approval of confidence thresholds remains separate and untouched.
