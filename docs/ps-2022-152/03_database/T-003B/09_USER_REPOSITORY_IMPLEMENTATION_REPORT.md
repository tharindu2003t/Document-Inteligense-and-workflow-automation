# 09 — User Repository Implementation Report

Source: [UserRepository.java](file:///C:/Projects/DocuMind/backend/src/main/java/com/documind/enterprise/repository/UserRepository.java) · `Repository<UserEntity, String>`.

| Method (line) | Returns | Derived Mongo filter | Index used / needed |
|---|---|---|---|
| `save` (22) | `S extends UserEntity` | insert/replace | — |
| `findById` (24) | `Optional` | `_id` | `_id` |
| `findByStaffId` (27) | `Optional` | `{staffId: ?}` | unique `staffId` (declared, not created) |
| `findByEmailIgnoreCase` (34) | `Optional` | `{email: /^\Q?\E$/i}` | see below |
| `existsByStaffId` (36) / `existsByEmailIgnoreCase` (38) | `boolean` | same as above | same |
| `findByDepartment` (40) | `Page` | `{department: ?}` | proposed `{department:1, staffId:1}` |
| `findByDepartmentAndEnabled` (42) | `Page` | `{department, enabled}` | same proposed index (`enabled` residual) |
| `findByRole` (45) | `Page` | `{role: ?}` | proposed `{role:1}` (low priority, small collection) |

## Email decision
`UserEntity.email` is `@Email @Size(254) @Indexed(unique=true)` but **no lowercase normalisation is enforced** (checked entity source). Therefore the approved `findByEmailIgnoreCase` is implemented. Consequences, all documented rather than hidden:
- Spring Data escapes the literal and adds the `i` option; an anchored case-insensitive regex **cannot efficiently use** the plain unique index (collation index or lowercase storage needed).
- The unique index is **case-sensitive**: `A@x.com` and `a@x.com` could both be stored. Case-insensitive uniqueness is **not** claimed. `Optional` would then throw `IncorrectResultSizeDataAccessException`.
- Recommended T-003C/auth decision: normalise to lowercase in the service and add a collation-based or lowercase-field unique index; then switch to an exact lookup. No existing contract was changed; no index was created.

## Safety
Entity contains `passwordHash`; services must map to `UserSummaryDto` (no hash). No login, password, JWT or provisioning code exists. `findByRole` takes the singular `UserRole` (EDL-011); test `userRepositoryUsesSingularRoleProperty` guards against `roles`.

## Not implemented (deliberately)
`findAll`, delete, user listing without department/role filter, name search.
