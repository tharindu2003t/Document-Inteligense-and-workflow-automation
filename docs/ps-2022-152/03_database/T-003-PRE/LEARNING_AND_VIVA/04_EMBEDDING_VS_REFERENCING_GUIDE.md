# 04 — EMBEDDING VS REFERENCING GUIDE (සිංහල & English)

- **Embedding (ඇතුළත් කිරීම)**: දත්ත 1:1 සම්බන්ධ නම් සහ ප්‍රමාණය සීමිත (Bounded) නම් document එක ඇතුළේම තබයි. උදා: `documents` ඇතුළේ `ocrData` සහ `OcrBoundingBox`.
- **Referencing (යොමු කිරීම)**: දත්ත අසීමිතව (Unbounded) වැඩි විය හැකි නම් වෙනම collection එකක තබා `documentId` මඟින් සම්බන්ධ කරයි. උදා: `workflow_logs` සහ `audit_logs`. මෙමඟින් MongoDB හි 16 MB document size limit එක ඉක්මවීම වළක්වයි.
