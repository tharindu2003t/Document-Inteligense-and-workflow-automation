# 03 — DATABASE IDENTIFIER DECISION REPORT (`T-003A`)

- **Task ID**: `T-003A` / `T-003A-FIX`

## 1. Two-Tier Identifier Strategy
Each persistent entity separates its **internal MongoDB primary key** (`@Id String id`) from its **business/public code**:
- `UserEntity`: `@Id String id` + `@Indexed(unique = true) String staffId` (e.g. `EMP-1001`).
- `DocumentEntity`: `@Id String id` + `@Indexed(unique = true) String documentCode` (e.g. `DOC-4103`) + `storageRef` (UUID-based relative path `YYYY/MM/<uuid>[.ext]`).
- `WorkflowLogEntity`: `@Id String id` + `@Indexed(unique = true) String wfCode` (e.g. `WF-904`) + `documentId` (MongoDB reference) + `documentCode` (display reference).
- `AuditLogEntity`: `@Id String id` + `@Indexed(unique = true) String eventId` (e.g. `EVT-1001`).

## 2. Rationale
- String `@Id` maps cleanly to MongoDB `ObjectId` hex strings (24-char) or UUID strings without exposing raw database keys in URLs or storage paths.
- Separating `documentCode`, `storageRef`, and `originalFilename` prevents path traversal and decouples display codes from filesystem storage.
