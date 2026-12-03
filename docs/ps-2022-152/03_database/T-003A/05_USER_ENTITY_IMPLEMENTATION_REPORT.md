# 05 — USER ENTITY IMPLEMENTATION REPORT (`T-003A`)

- **Source**: `backend/src/main/java/com/documind/enterprise/model/UserEntity.java`
- **Collection**: `users`

## 1. Fields & Constraints
- `id` (`@Id`), `staffId` (`@NotBlank`, `@Size(max=64)`, `@Indexed(unique=true)`), `email` (`@NotBlank`, `@Email`, `@Size(max=254)`, `@Indexed(unique=true)`).
- `passwordHash` (`@NotBlank`, `@Size(max=255)`, `@JsonIgnore` added in `T-003A-FIX`).
- `fullName` (`@NotBlank`, `@Size(max=120)`), `department` (`@NotNull Department`), `roles` (`@NotEmpty`, `@Size(min=1, max=7)`, `Set<@NotNull UserRole>`).
- `enabled` (`boolean`, default `true`), `createdAt`/`updatedAt` (`Instant`, `@AssertTrue isTemporalOrderValid()`).
- Safe `toString()` omits `passwordHash` and `email`.

## 2. Open Role Cardinality Decision (`EDL-011`)
`UserEntity` preserves `Set<UserRole>` per `T-003-PRE`, whereas `DocuMind_UI_Mockup_V4.html` models one role per user. Preserved pending owner decision (`EDL-011`).
