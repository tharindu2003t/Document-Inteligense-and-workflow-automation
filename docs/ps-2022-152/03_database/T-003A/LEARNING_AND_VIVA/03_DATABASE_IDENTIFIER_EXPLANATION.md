# 03 — DATABASE IDENTIFIER EXPLANATION (සරල සිංහල + English Guide)

## Identifiers වර්ග 3ක් වෙන් කර තැබීමේ වැදගත්කම

1. **Internal Database ID (`@Id String id`)**:
   - MongoDB විසින් `_id` ලෙස store කරන internal primary key එක (ObjectId hex string).
   - Database relationships (`WorkflowLogEntity.documentId`) සඳහා භාවිතා වේ.

2. **Public Business Code (`documentCode`, `staffId`, `wfCode`, `eventId`)**:
   - මිනිසුන්ට කියවිය හැකි, UI එකේ (`DOC-4103`, `EMP-1001`, `WF-904`, `EVT-1001`) පෙන්වන unique codes.
   - URLs සහ audit logs වල පාවිච්චි වේ.

3. **Controlled Storage Reference (`storageRef`)**:
   - `2026/12/550e8400-e29b-41d4-a716-446655440000.pdf` වැනි UUID-based relative path එකක්.
   - User upload කරන `originalFilename` (උදා: `../../secret.pdf`) කවදාවත් file path එකක් ලෙස trust නොකරයි; එය metadata එකක් පමණි.
   - `DocumentSummaryDto` සහ `DocumentDetailDto` තුළ `storageRef` expose නොකරයි.
