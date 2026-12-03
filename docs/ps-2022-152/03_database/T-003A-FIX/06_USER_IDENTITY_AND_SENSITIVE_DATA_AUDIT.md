# 06 — USER IDENTITY AND SENSITIVE DATA AUDIT (`T-003A-FIX`)

- **File**: `backend/src/main/java/com/documind/enterprise/model/UserEntity.java`, `UserSummaryDto.java`
- **Hardening Applied**:
  - `@JsonIgnore` on `passwordHash` (prevents Jackson serialization without affecting Spring Data MongoDB persistence).
  - `@Size` bounds on `staffId` (`<=64`), `email` (`<=254`), `passwordHash` (`<=255`), `fullName` (`<=120`).
  - `roles`: `Set<@NotNull UserRole>` with `@NotEmpty @Size(min=1, max=7)` (pending `EDL-011`).
  - Custom `toString()` omits `passwordHash` and `email`.
  - `@AssertTrue isTemporalOrderValid()` enforces `updatedAt >= createdAt`.
  - `UserSummaryDto` verified to omit `passwordHash`.
- **Limitation**: BCrypt hashing & JWT authentication remain out of scope (Phase 04).
