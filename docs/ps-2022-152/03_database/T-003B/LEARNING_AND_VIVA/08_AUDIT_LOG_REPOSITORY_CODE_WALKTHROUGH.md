# 08 — Audit Log Repository Code Walkthrough

**Source:** [AuditLogRepository.java](file:///C:/Projects/DocuMind/backend/src/main/java/com/documind/enterprise/repository/AuditLogRepository.java) (L21–L43)

## 1. ඇයි?
"කවුද, කවදාද, මොකක්ද කළේ" යන audit records (`audit_logs`) කියවන/සුරකින contract එක. AOP interceptor, CSV export **නැහැ**.

## 2. Methods
| L | Method | Returns | Notes |
|---|---|---|---|
| 21 | `save` | entity | insert; **existing id → update** |
| 26 | `findByEventId` | Optional | unique event id |
| 32 | `findByTargetEntityAndTargetId` | `Slice` | `targetId` unique නොවන නිසා type සමඟ |
| 35 | `findByActorId` | `Slice` | `idx_audit_actor_ts` |
| 38 | `findByTimestamp…` | `Slice` | `[from, to)` |
| 41 | `findByActorIdAndTimestamp…` | `Slice` | actor + range |

## 3. ඇයි `findByTargetId` ඉවත් කළේ?
`targetId` document code එකක් හෝ staff id එකක් විය හැක. `targetEntity` (DOCUMENT/USER) සමඟ ඉල්ලුවොත් වැරදි records මිශ්‍ර නොවේ.

## 4. Append-oriented
Delete/`findAll` expose කර නැහැ (test: `noDestructiveOrUnboundedMethodsAreExposed`). **නමුත් immutable නොවේ** — `save` update කළ හැක; DB user permissions, insert-only adapter, retention policy ඕනේ.

## 5. Between නොවන්නේ ඇයි?
`Between` boundary semantics පැහැදිලි නැත; `GreaterThanEqual` + `LessThan` = `from ≤ t < to` පැහැදිලියි.

## 6. Security
Audit data කියවීමට role/department check ඕනේ (future). Entity එකේ `safeMetadata` guard (password/token keys ප්‍රතික්ෂේප) තවමත් ක්‍රියාත්මකයි.

## 7. Mistakes / Debug / Future
Mistake: audit "immutable" කියා කීම. Debug: `AuditLogEntity.isSafeMetadataClean`. Future: AOP `@Audited` (PS/2022/046) `save` භාවිතා කරයි; V4 Activity/Audit view. Live verification නැත.
