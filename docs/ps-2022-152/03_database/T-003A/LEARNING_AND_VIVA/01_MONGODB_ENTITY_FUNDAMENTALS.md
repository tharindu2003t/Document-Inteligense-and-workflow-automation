# 01 — MONGODB ENTITY FUNDAMENTALS (සරල සිංහල + English Guide)

## 1. MongoDB Collection එකක් සහ Java Entity එකක් කියන්නේ මොකක්ද?
- Relational database (SQL) වල **Table** එකක් සහ **Row** එකක් තියෙනවා වගේ, MongoDB (NoSQL Document Database) වල **Collection** එකක් සහ **Document** (BSON/JSON format) එකක් තියෙනවා.
- Java වල `@Document(collection = "documents")` කියලා class එකකට දැම්මම Spring Data MongoDB දැනගන්නවා මේ Java object එක MongoDB හි `"documents"` collection එකේ save වෙන්න ඕනේ කියලා.

## 2. DocuMind Enterprise හි Collections 4 (`EDL-010`)
1. `users` (`UserEntity.java`) — Staff accounts, department, roles, passwordHash.
2. `documents` (`DocumentEntity.java`) — Document metadata, SHA-256 `fileHash`, `storageRef`, bounded `OcrData`, bounded `ApprovalState`.
3. `workflow_logs` (`WorkflowLogEntity.java`) — Cross-department handoffs (`documentId` මගින් link වේ).
4. `audit_logs` (`AuditLogEntity.java`) — Security & compliance events.

## 3. ඇයි Binary Files MongoDB ඇතුළේ Save කරන්නේ නැත්තේ?
- MongoDB හි single BSON document එකක උපරිම size එක **16 MiB**.
- MongoDB Atlas Free Tier (M0) හි මුළු storage එක **512 MiB**.
- PDF/Image files database එකේ save කළොත් ඉක්මනින්ම ඉඩ ඉවර වෙනවා. ඒ නිසා files controlled local storage එකේ (`YYYY/MM/<uuid>.pdf`) save කරලා, එහි reference එක (`storageRef`) විතරක් MongoDB හි තබා ගන්නවා.
