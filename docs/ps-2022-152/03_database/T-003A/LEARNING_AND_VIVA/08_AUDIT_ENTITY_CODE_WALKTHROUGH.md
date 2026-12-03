# 08 — AUDIT ENTITY CODE WALKTHROUGH (`AuditLogEntity.java`)

- **Location**: `backend/src/main/java/com/documind/enterprise/model/AuditLogEntity.java`
- **Collection**: `audit_logs`

## 1. Purpose & Fields
Security events, approvals, verification, සහ exports record කිරීම: `eventId` (unique), `timestamp` (UTC `Instant`), `actorId`, `actorRole`, `department`, `action`, `targetEntity`, `targetId`, `outcome` (`SUCCESS`/`FAILURE`/`DENIED`), `requestId`, `safeMetadata`.

## 2. Why `safeMetadata` Needs Strict Rules (`T-003A-FIX`)
- Entry count එක 20ට සීමා කළාට මදි! කෙනෙක් `jwtToken` හෝ `password` key එකක් දැම්මොත් sensitive data leak වෙනවා.
- `T-003A-FIX` හිදී:
  - Keys: `@NotBlank @Size(max=64)` | Values: `@NotNull @Size(max=512)`
  - `isSafeMetadataClean()`: `password`, `passwordhash`, `secret`, `token`, `jwt`, `authorization`, `apikey`, `rawocr`, `extractedtext` යන keywords keys වල තිබේ නම් හෝ value එක `Bearer ` ලෙස පටන් ගන්නේ නම් validation fail කරයි.
- **සටහන**: Audit log model එක append-oriented වුවත්, database level එකේ tamper-proof කිරීමට Atlas RBAC (insert-only permissions) අවශ්‍ය වේ.
