# 08 — DATABASE TRANSACTIONS GUIDE (සිංහල & English)

- **ACID Transaction (`@Transactional`)**: මෙහෙයුම් කිහිපයක් එකට සාර්ථක වීම හෝ එකක් අසාර්ථක වුවහොත් සියල්ල rollback වීම ("All or Nothing") තහවුරු කරයි.
- **DocuMind හි භාවිතය**: `PATCH /api/v1/documents/{id}/approve` හිදී `documents` update කිරීම සහ `workflow_logs` ලිවීම එකම `MongoTransactionManager` transaction එකක් තුළ සිදු වේ.
