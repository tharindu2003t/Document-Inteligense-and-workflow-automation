# 05 — ROLE MAPPING AND CONTRACT IMPACT REPORT (`T-003A-CLOSE`)

| Artifact | Before (`T-003A-FIX`) | After (`T-003A-CLOSE`) | Impact |
|---|---|---|---|
| `UserEntity.java` | `Set<@NotNull UserRole> roles` | `@NotNull UserRole role` | MongoDB `users.role` string |
| `UserSummaryDto.java` | `Set<UserRole> roles` | `UserRole role` | Breaking DTO alignment (pre-controller) |
| `AuditLogEntity.java` / `AuditLogDto.java` | `UserRole actorRole` | `UserRole actorRole` | Already singular; unchanged |
| `DomainEntityValidationTest.java` | `.roles(Set.of(...))` | `.role(UserRole.DEPT_MANAGER)` | Updated & verified |
| `DomainSecurityAndBoundaryTest.java` | `.roles(...)`, `UserSummaryDto` check | `.role(...)`, checks `role` present & `roles` absent | Updated & verified |
| `MongoMappingVerificationTest.java` | `users` ID check | Asserts `role` property exists & `roles` is null | Updated & verified |

- **Migration Note**: No live Atlas `users` collection exists (`T-003C` pending). If any future external dataset has multi-role records, migration must require authorized review rather than arbitrarily picking a role or highest privilege.
