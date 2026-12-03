# 05 — ARCHITECTURE DECISION AND CONFLICT REGISTER (`T-003A-FIX`)

## Open Decisions Requiring Owner Approval
1. **`EDL-003` (`UNCLASSIFIED` vs `UNASSIGNED`)**: Proposal Tier 0 SpEL specifies `UNCLASSIFIED` -> `AUTO_REJECTED`, whereas V4 UI has a manual triage queue (`UNASSIGNED` / `Needs Routing`).
   - *Options*: (A) Strict Tier 0 auto-reject; (B) Manual triage (`NEEDS_ROUTING`); (C) Proposed hybrid (`ocrConfidence < 60%` -> `AUTO_REJECTED`, `60–74%` + `UNCLASSIFIED` -> `NEEDS_ROUTING`).
2. **`EDL-011` (User Role Cardinality: `Set<UserRole>` vs Single `UserRole`)**: `T-003-PRE` uses `Set<UserRole>` (supporting multi-role admins/reviewers), whereas V4 UI models 1 role per user. `Set<UserRole>` is preserved pending owner decision.
3. **`EDL-007` (ATS Academic Approval)**: `HR_SHORTLISTED` and `ATS_REJECTED` remain `@Deprecated(forRemoval = true)` until academic approval is recorded.
4. **`GAP-01` (File Size Limit)**: Backend enforces `10MB` (`10_485_760L` bytes); V4 UI prototype displays `20 MB`.
