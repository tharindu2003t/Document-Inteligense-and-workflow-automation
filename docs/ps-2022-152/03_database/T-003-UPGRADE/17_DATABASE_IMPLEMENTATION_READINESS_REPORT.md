# 17 — DATABASE IMPLEMENTATION READINESS REPORT (T-003-UPGRADE)

- **Approved Architecture (`EDL-010`)**: `4` core collections (`users`, `documents`, `workflow_logs`, `audit_logs`) on MongoDB Atlas M0 + UUID-named controlled local file storage.
- **Remaining Schema Decisions for `T-003A`**:
  1. `ObjectId` vs UUID string for `@Id` vs public `documentCode`/`staffId`.
  2. Exact `User` role/department cardinality (`Set<UserRole>`, single `Department`).
  3. Max `extractedText` cap & `workflow_logs`/`audit_logs` retention policy.
- **Readiness**: **`READY_FOR_T003A`** (No entities/repos/Atlas provisioned during `T-003-UPGRADE`).
