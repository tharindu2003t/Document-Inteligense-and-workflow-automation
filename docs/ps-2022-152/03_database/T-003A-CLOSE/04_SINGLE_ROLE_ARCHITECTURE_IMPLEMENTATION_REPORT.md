# 04 — SINGLE ROLE ARCHITECTURE IMPLEMENTATION REPORT (`T-003A-CLOSE`)

- **Decision**: `EDL-011` (`SINGLE_ROLE_PER_USER` — APPROVED).
- **Implementation**:
  - `UserEntity.java` (`line 64`): Replaced `Set<@NotNull UserRole> roles` with `@NotNull private UserRole role;`, updated `toString()` (`role=` + `role`), removed unused `Set` / `@NotEmpty` imports.
  - `UserSummaryDto.java` (`line 17`): Replaced `Set<UserRole> roles` with `UserRole role`.
- **Security Guarantees**: `role` is `@NotNull` (rejected if null), no default `SYSTEM_ADMIN` fallback, department assignment (`Department`) remains independent of `role`, and RBAC enforcement remains deferred to Phase 04 JWT.
