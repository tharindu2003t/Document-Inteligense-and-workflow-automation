# 11 — Synthetic Fixtures and Automated Testing

## Synthetic fixture = ව්‍යාජ (නමුත් වලංගු) test දත්ත
**Source:** [SyntheticFixtures.java](file:///C:/Projects/DocuMind/backend/src/test/java/com/documind/enterprise/fixture/SyntheticFixtures.java)
- සැබෑ පුද්ගලයන්, CV, password නැහැ. Emails `@example.com`.
- Deterministic: සෑම විටම එකම අගයන් (`BASE = 2026-01-15T09:00:00Z`). File hash = `SHA-256("synthetic-content:"+code)`.
- Production seed data **නොවේ**; app start වෙද්දී load වෙන්නේ නෑ (test source tree එකේ පමණි).
- සිංහල/දෙමළ OCR text ඇතුළත් (Unicode).

## Tests (මෙම task එකේ අලුත් 32)
| Test class | # | මොනවා තහවුරු කරයිද |
|---|---|---|
| `RepositoryContractTest` | 10 | generics, destructive methods නැත, Page/Slice/Optional, **derived query parsing**, negative controls |
| `PaginationSortingAndRangeTest` | 14 | size/page limits, sort allowlist, `[from,to)` |
| `SyntheticFixtureValidationTest` | 6 | fixtures Jakarta validation පසුකරයි, trilingual, ආරක්ෂිත |
| `RepositoryActivationSafetyTest` | 2 | repository/Mongo beans නැත; auto-index false |

## Unit test vs Integration test
- **Unit/offline** (අපි කළේ): live DB නැතිව structure/parse test.
- **Integration** (T-003C): සැබෑ Mongo එකට query run කර rows, indexes, unique constraints බලනවා.

## Mock එකෙන් query ඒකේ ප්‍රතිඵල ඔප්පු වේද?
**නැහැ.** Mock repository එකක් `return list` කියන්නේ අපි කියපු දේම. අපි mock කළේ `MongoOperations` (connection නොහදන්න) — එයින් query **parse** වෙනවා, ප්‍රතිඵල ඔප්පු වෙන්නේ නෑ.

## Run කරන ආකාරය
```powershell
cd "C:\Projects\DocuMind\backend"
.\mvnw.cmd clean verify
```
Expected: `Tests run: 64, Failures: 0, Errors: 0, Skipped: 0`.

## Practice
`SyntheticFixtures.users()` ට user කෙනෙක් එකතු කර `SyntheticFixtureValidationTest` (`hasSize(9)`) fail වන ආකාරය බලන්න; ඊළඟට හරිගස්සන්න.
