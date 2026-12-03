# 13 — VIVA QUESTIONS AND ANSWERS (T-003-PRE)

### Q1: Why did you choose 4 MongoDB collections (`users`, `documents`, `workflow_logs`, `audit_logs`) instead of embedding everything in `documents`?
**Answer**: *(සිංහල: `workflow_logs` සහ `audit_logs` අසීමිතව වැඩි විය හැකි නිසා ඒවා වෙනම collections ලෙස තබා `documentId` මඟින් සම්බන්ධ කළේය.)* Embedding unbounded arrays inside `documents` risks hitting MongoDB's 16 MiB document limit and degrades write performance. Referencing `workflow_logs` and `audit_logs` by `documentId` keeps `documents` bounded while preserving fast queries via compound indexes.

### Q2: Why store uploaded PDFs/images in controlled local storage instead of MongoDB BSON or GridFS on Atlas M0?
**Answer**: *(සිංහල: Atlas M0 free tier එකේ ඇත්තේ 512 MiB පමණක් නිසා binary files එහි නොතබයි.)* Atlas M0 has a strict 512 MiB logical storage ceiling. Storing UUID-named files in controlled local storage with SHA-256 `fileHash` and `storageRef` in MongoDB keeps database usage around ~15.5 MB for 500 demo documents.

### Q3: Why did you recommend upgrading Spring Boot `3.3.11` to `4.1.x`?
**Answer**: *(සිංහල: Spring Boot 3.3.11 හි OSS support 2025 ජූනි මාසයේදී අවසන් වූ බැවින් security updates ලැබෙන 4.1.x නිර්දේශ කළේය.)* Official `spring.io` timelines show Spring Boot `3.3.x` reached OSS EOL on June 30, 2025, whereas `4.1.x` supports Java 21 with active OSS maintenance through July 31, 2027.
