# 02 — SQL VS MONGODB EXPLANATION (සිංහල & English)

| Concept | SQL (MySQL/PostgreSQL) | MongoDB (DocuMind) |
|---|---|---|
| Container | Table | **Collection** (`documents`) |
| Record | Row | **Document** (JSON/BSON) |
| Schema | Rigid / Fixed columns | **Flexible Schema** (Invoices vs CVs) |
| Relationships | Foreign Keys + `JOIN` | **Embedding** or **Referencing** (`documentId`) |

**ඇයි DocuMind සඳහා MongoDB?**: Invoice එකක `totalAmount` ඇති අතර CV එකක `extractedText` ඇත. විවිධ ව්‍යුහයන් ඇති ලේඛන එකම `documents` collection එකේ පහසුවෙන් ගබඩා කළ හැක.
