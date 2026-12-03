# 09 — AUDIT ENTITY IMPLEMENTATION REPORT (`T-003A`)

- **Source**: `backend/src/main/java/com/documind/enterprise/model/AuditLogEntity.java`
- **Collection**: `audit_logs`

## 1. Schema & Indexes
- `eventId` (`@NotBlank`, `@Size(max=64)`, `@Indexed(unique=true)`), `timestamp` (`@NotNull`, `@Indexed`).
- `actorId` (`@NotBlank`, `@Size(max=64)`), `actorRole` (`UserRole`), `department` (`Department`).
- `action` (`@NotBlank`, `@Size(max=80)`), `targetEntity` (`@NotBlank`, `@Size(max=64)`), `targetId` (`@NotBlank`, `@Size(max=64)`), `outcome` (`@NotNull AuditOutcome`), `requestId` (`@Size(max=64)`).
- Compound indexes: `idx_audit_target_ts` (`targetId, timestamp desc`), `idx_audit_actor_ts` (`actorId, timestamp desc`).

## 2. Safe Metadata Governance (`T-003A-FIX` Hardened)
- `safeMetadata`: `@Size(max=20)` with `@NotBlank @Size(max=64)` keys and `@NotNull @Size(max=512)` values.
- `isSafeMetadataClean()` rejects forbidden key tokens (`password`, `passwordhash`, `secret`, `token`, `jwt`, `authorization`, `apikey`, `rawocr`, `extractedtext`) and `Bearer ` token prefixes.
- Safe `toString()` omits `safeMetadata` values. Append-oriented design is not tamper-proof on its own; immutability requires Atlas RBAC/write-once controls.
