# 06 — Document Repository Code Walkthrough

**Source:** [DocumentRepository.java](file:///C:/Projects/DocuMind/backend/src/main/java/com/documind/enterprise/repository/DocumentRepository.java) (L25–L68)

## 1. ඇයි?
Documents (metadata, OCR, approval state) හොයන contract එක. Upload/OCR/routing **නැහැ**.

## 2. Declaration
```java
public interface DocumentRepository extends Repository<DocumentEntity, String>
```
Imports: enums `Department`, `DocumentCategory`, `DocumentStatus`, `SupportedLanguage`; `Instant`; `Page`, `Pageable`.

## 3. Methods (line → purpose)
| L | Method | Notes |
|---|---|---|
| 27 | `findById` | internal `_id` |
| 30 | `findByDocumentCode` | public code (`DOC-…`), unique |
| 36 | `findByFileHash` | SHA-256 (lowercase hex 64), duplicate detection |
| 38/40 | `existsBy…` | boolean checks |
| 42 | `findByDepartment` | department list |
| 44 | `findByDepartmentAndStatus` | uses `idx_docs_dept_status_created` |
| 46 | `…DetectedLanguage` | EN/SI/TA filter |
| 49 | `…Category` | INVOICE, CV_JOB_APPLICATION… |
| 53 | `…CreatedAtGreaterThanEqual…CreatedAtLessThan` | **from ≤ createdAt < to** |
| 57 | `findByStatus` | cross-department |
| 65 | `default findManualTriageQueue` | `findByStatus(NEEDS_ROUTING, pageable)` |

## 4. Default method
Java interface `default` method එකක් → implementation එකක් interface එකේම. Spring Data එය query එකක් ලෙස parse නොකරයි; `NEEDS_ROUTING` එක තැනකම තියෙනවා.

## 5. Pagination
හැම list method එකක්ම `Pageable` ගන්නවා, `Page` දෙනවා. `SafePageRequest.of(SortPolicy.DOCUMENT, page, size, sortField, dir)` භාවිතා කරන්න.

## 6. fileHash
Lowercase කරලා query කරන්න (`^[a-f0-9]{64}$`). `existsByFileHash` race condition එක නවත්වන්නේ නෑ — unique index + `DuplicateKeyException` → HTTP 409 (T-003C/T-006).

## 7. Security
Document එකක් හමු වීම = access අවසර නොවේ. Service එක role + department බලන්න ඕනේ. `storageRef` API එකට නොයැවිය යුතුයි.

## 8. Mistakes / Debug
`findByDepartmentAndStatuss` typo; `Instant` ඒක timezone-free (UTC); range එකේ `to` ඇතුළත් නොවේ. Debug: `RepositoryContractTest`.

## 9. V4 / Limits
V4 department document lists, status/language filters, triage queue. Free-text search implement කර නැහැ; live queries verify කර නැහැ.
