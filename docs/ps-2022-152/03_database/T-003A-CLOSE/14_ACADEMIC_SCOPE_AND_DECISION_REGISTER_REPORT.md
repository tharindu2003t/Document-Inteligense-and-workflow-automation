# 14 — ACADEMIC SCOPE AND DECISION REGISTER REPORT (`T-003A-CLOSE`)

- **`EDL-011` (`SINGLE_ROLE_PER_USER`)**: `OWNER_APPROVED` and implemented in `UserEntity` & `UserSummaryDto`.
- **`EDL-003` (`HYBRID_INTELLIGENT_TRIAGE`)**: `OWNER_APPROVED_HYBRID_POLICY`; **academic approval remains `PENDING`**.
  - *Explanation*: Original proposal Tier 0 auto-rejected all `UNCLASSIFIED` documents. The hybrid policy routes unsafe/invalid files to rejection, reliable classifications to target departments, and valid-but-uncertain classifications (`NEEDS_ROUTING`) to authorized manual triage, improving usability and auditability without weakening security.
- **`EDL-007` (ATS Scope Removal)**: `OWNER_APPROVED`; **academic approval remains `PENDING`**.
- **`EDL-012` (`20 MiB` Individual Upload Limit)**: `OWNER_APPROVED` and aligned across `application.yml` (`20MB`) and `DocumentEntity` (`20_971_520L`).
- **Unapproved Numerical Policies**: Confidence routing thresholds (e.g. `60%`/`74%`) and multi-file batch count limits remain unapproved and are **not** hardcoded.
