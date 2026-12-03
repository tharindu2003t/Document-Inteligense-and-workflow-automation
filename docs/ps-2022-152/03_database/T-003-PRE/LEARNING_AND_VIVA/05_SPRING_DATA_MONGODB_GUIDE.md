# 05 — SPRING DATA MONGODB GUIDE (සිංහල & English)

*(Planned for Phase 03 `T-003A`–`T-003C`)*:
- `@Document(collection = "documents")`: Java class එකක් MongoDB collection එකකට සම්බන්ධ කරයි.
- `@Id`: Primary key (`id`) ලකුණු කරයි.
- `@Indexed(unique = true)`: Database මට්ටමින්ම duplicate values (උදා: `email`, `fileHash`) වැළැක්වීමට index සාදයි.
- `@Version`: Optimistic locking මඟින් එකම වේලාවේ දෙදෙනෙකු approve කිරීම වළක්වයි.
