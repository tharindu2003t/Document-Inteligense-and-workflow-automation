# 23 — ENGINEERING DECISION REPORT (T-003-PRE)

| ID | Topic | Decision | Status |
|---|---|---|---|
| **EDL-003** | `UNCLASSIFIED` vs `UNASSIGNED` | Preserve proposal's `UNCLASSIFIED` → `AUTO_REJECTED` Gatekeeper policy; do not silently route uncertain docs. | `OPEN_DECISION` |
| **EDL-007** | ATS Scope Removal | Exclude ATS engine/scoring/shortlisting/`job_roles`; preserve CV → `HR` routing. | `APPROVED_BY_OWNER` (`PENDING_ACADEMIC_APPROVAL`) |
| **EDL-008** | Spring Boot `3.3.11` OSS EOL | Recommend `Stage 03-UPGRADE` to **Spring Boot `4.1.x`** (OSS through July 31, 2027) with Java 21 & `springdoc-openapi` `3.x`. | `OPEN_DECISION` |
| **EDL-009** | Backend-First Sequential Strategy | `PS/2022/152` completes all owned backend stages before activating `PS/2022/219` and `PS/2022/046` (`READY_BUT_DEFERRED_BY_OWNER`). | `APPROVED` (By Owner in `T-003-PRE`) |
| **EDL-010** | 4-Collection MongoDB & Local Storage | Use `users`, `documents`, `workflow_logs`, `audit_logs` on Atlas M0 + UUID-named controlled local file storage. | `READY_FOR_APPROVAL` |
