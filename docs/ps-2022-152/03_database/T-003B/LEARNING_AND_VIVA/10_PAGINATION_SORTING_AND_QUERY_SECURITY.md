# 10 — Pagination, Sorting and Query Security

**Source:** [SafePageRequest.java](file:///C:/Projects/DocuMind/backend/src/main/java/com/documind/enterprise/repository/query/SafePageRequest.java#L16-L50), [SortPolicy.java](file:///C:/Projects/DocuMind/backend/src/main/java/com/documind/enterprise/repository/query/SortPolicy.java#L19-L83), [UtcTimeRange.java](file:///C:/Projects/DocuMind/backend/src/main/java/com/documind/enterprise/repository/query/UtcTimeRange.java)

## Pagination
Results 1,000,000ක් එකවර ගන්න බෑ. Page එකක් = `size` records. **Page number 0 සිට** ආරම්භ.
| Setting | අගය (dev default — owner approve කර නැත) |
|---|---|
| default size | 20 |
| max size | 100 |
| max page index | 10 000 |

වැරදි අගයක් (`size=0`, `size=101`, `page=-1`) → `IllegalArgumentException`.

```java
Pageable p = SafePageRequest.of(SortPolicy.DOCUMENT, 0, 20, "createdAt", Sort.Direction.DESC);
Page<DocumentEntity> page = documentRepository.findByDepartment(Department.HR, p);
```

## Deep pagination
Page 9000 ඉල්ලුවොත් Mongo `skip` කරන්නේ records ගණන් — මන්දගාමියි. ඒ නිසා limit එකක්.

## Page vs Slice
`Page` = total count (extra query); `Slice` = count නැත (logs වලට හොඳයි).

## Sorting allowlist
User එක `sort=passwordHash` යැව්වොත්? **ප්‍රතික්ෂේප.** අවසර ඇති fields පමණයි (documents: `documentCode, createdAt, updatedAt, status, originalFilename`). හැම sort එකකටම `id` secondary key → order එක stable (duplicates නැතිව page මාරුවේදී).

## Date range
`[from, to)` — from ඇතුළත්, to ඇතුළත් නොවේ; `from < to`; උපරිම 366 දින; UTC `Instant`.

## Query security
| Risk | අපේ ප්‍රතිචාරය |
|---|---|
| Injection | `@Query`/raw JSON නැහැ; parameters bind |
| Unbounded | `Pageable` අනිවාර්යයි |
| Bad sort | allowlist |
| Regex | `IgnoreCase` හැර නැහැ, literal escape |
| Authorization | **repository එක කරන්නේ නෑ** — service එක |

## Practice
`PaginationSortingAndRangeTest` open කර `sortFieldsOutsideTheAllowlistAreRejectedForDocuments` හි අගයන් අලුත් එකක් එකතු කර run කරන්න.
