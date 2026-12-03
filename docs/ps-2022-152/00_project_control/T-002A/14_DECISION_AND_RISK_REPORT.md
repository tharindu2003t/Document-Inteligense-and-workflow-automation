# 14 — DECISION AND RISK REPORT (T-002A)

| ID | Topic | Status | Risk / Action |
|---|---|---|---|
| **EDL-003** | `UNCLASSIFIED` vs `UNASSIGNED` Triage | `OPEN_DECISION` | Preserve `UNCLASSIFIED` → `AUTO_REJECTED` per proposal; requires human approval before Phase 06 if `UNASSIGNED` queue is added. |
| **EDL-007** | ATS Scope Removal (`PROPOSED_SCOPE_REMOVAL`) | `APPROVED_BY_OWNER` / `PENDING_ACADEMIC_APPROVAL` | Remove ATS engine/scoring/shortlisting; preserve CV routing to `HR`. Obtain module lecturer sign-off and clean `HR_SHORTLISTED`/`ATS_REJECTED` from `DocumentStatus.java` upon approval. |
| **EDL-008** | Spring Boot `3.3.11` OSS EOL | `OPEN_DECISION` | Spring Boot 3.3 OSS support ended June 30, 2025 (`3.3.13` final OSS). Request approval before upgrading to `3.3.13` or `3.4.x`/`3.5.x`. |
