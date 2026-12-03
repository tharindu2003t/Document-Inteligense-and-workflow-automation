# 01 — DOMAIN MODELS AND VALIDATION GUIDE (සිංහල & English)

- **`@Document(collection = "...")`**: Java class එකක් MongoDB collection එකකට map කරයි (`UserEntity`, `DocumentEntity`, `WorkflowLogEntity`, `AuditLogEntity`).
- **`@Pattern(regexp = "^[a-f0-9]{64}$")`**: `fileHash` සැමවිටම නිවැරදි SHA-256 hex digest එකක් බව තහවුරු කරයි.
- **`@Version`**: එකම ලේඛනය එකවර දෙදෙනෙකු approve කිරීම වළක්වන Optimistic Locking field එකයි.
- **DTO Separation**: Database entity එක කෙලින්ම API එකට නොයවා `DocumentSummaryDto` / `UserSummaryDto` හරහා යැවීමෙන් `passwordHash` සහ `storageRef` ආරක්ෂා වේ.
