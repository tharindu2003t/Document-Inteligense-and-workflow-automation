# 02 — ROLE CARDINALITY AND DATA MODEL DECISIONS (`EDL-011`, `EDL-003`, `GAP-01`)

- **`EDL-011` (`Set<UserRole>` vs Single `UserRole`)**:
  - `T-003-PRE` හි `Set<UserRole>` (Multi-role: එක් user කෙනෙකුට `DEPT_REVIEWER` + `DEPT_APPROVER` වැනි roles කිහිපයක්) design කර ඇත.
  - V4 UI prototype එකේ එක් demo user කෙනෙකුට ඇත්තේ එක් role එකක් පමණි.
  - Breaking change එකක් නොකර `Set<UserRole>` preserve කර ඇති අතර owner decision (`EDL-011`) සඳහා විවෘතව තබා ඇත.
- **`EDL-003` (`UNCLASSIFIED` vs `UNASSIGNED`)**:
  - Proposal Tier 0 auto-reject vs V4 manual triage (`NEEDS_ROUTING`) — owner decision pending.
- **`GAP-01` (`10MB` vs `20 MB`)**:
  - Backend `application.yml` සහ `DocumentEntity` හි `10MB` (`10_485_760L`) enforce වේ; V4 UI `20 MB` prototype-only limit එකකි.
