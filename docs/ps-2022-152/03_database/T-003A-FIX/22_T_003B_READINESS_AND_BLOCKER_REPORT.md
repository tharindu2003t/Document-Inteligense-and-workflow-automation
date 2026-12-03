# 22 — T-003B READINESS AND BLOCKER REPORT (`T-003A-FIX`)

- **Next Task**: `T-003B` — MongoDB Repositories and Test Fixtures
- **Readiness**: `CONDITIONALLY_READY`
- **Planned Repositories**: `UserRepository`, `DocumentRepository`, `WorkflowLogRepository`, `AuditLogRepository` (with `Pageable`, department scoping, and whitelisted sort fields).
- **Safe to Defer**: Live Atlas URI & index creation (`T-003C`), `EDL-003` (`UNCLASSIFIED` vs `UNASSIGNED`, `T-003D`/Phase 05), `GAP-01` (`10MB` vs `20MB`).
- **Owner Decision Recommended Before `T-003B`/`T-003D`**: Confirm `EDL-011` (`Set<UserRole>` vs single `UserRole`).
