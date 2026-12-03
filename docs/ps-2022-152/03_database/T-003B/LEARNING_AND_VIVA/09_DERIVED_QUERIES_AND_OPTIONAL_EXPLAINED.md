# 09 — Derived Queries and Optional Explained

## Derived query = method නමෙන් query එක
```java
Page<DocumentEntity> findByDepartmentAndStatus(Department department, DocumentStatus status, Pageable pageable);
```
Spring Data බෙදන්නේ: `find` `By` `Department` `And` `Status`. ප්‍රතිඵලය Mongo filter: `{ department: ?0, status: ?1 }`.

## Keywords
| Keyword | අර්ථය | Mongo |
|---|---|---|
| `And` | දෙකම | `{a:?, b:?}` |
| `IgnoreCase` | කුඩා/ලොකු නොසලකයි | regex `/i` |
| `GreaterThanEqual` | ≥ | `$gte` |
| `LessThan` | < | `$lt` |
| `existsBy` | boolean | exists |

උදා. range: `findByDepartmentAndCreatedAtGreaterThanEqualAndCreatedAtLessThan(dept, from, to, pageable)` → `{department:?, createdAt:{$gte:from,$lt:to}}`.

## Property නම වැරදුණොත්?
`findByStaffIdx` → `PropertyReferenceException` (No property 'staffIdx' found). අපි මෙය test කරනවා (`RepositoryContractTest`), live DB නැතිවම: `MongoRepositoryFactory` එකට **mock** `MongoOperations` දී repository හදනවා — query parse වැරදුණොත් fail.

## Optional
```java
UserEntity u = userRepository.findByStaffId("SYN-HR-001")
        .orElseThrow(() -> new IllegalStateException("not found"));
```
`Optional.get()` කෙලින්ම භාවිතා කරන්න එපා (empty නම් exception). Unique නොවන results (list) සඳහා `Optional` නොව `Page`/`Slice`.

## Duplicate data
Unique lookup එකකට records 2ක් හමු වුණොත් `IncorrectResultSizeDataAccessException` — නිහඬව "පළමුවැන්න" ගන්නේ නෑ.

## Practice
1. `findByRoles` ලියා test run කර error බලන්න.
2. `findByDepartmentAndCategory` හි Mongo filter ලියන්න.
