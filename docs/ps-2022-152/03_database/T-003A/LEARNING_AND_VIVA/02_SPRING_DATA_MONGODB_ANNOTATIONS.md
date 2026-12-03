# 02 — SPRING DATA MONGODB ANNOTATIONS (සරල සිංහල + English Guide)

## ප්‍රධාන Annotations සහ ඒවායේ කාර්යයන්

| Annotation | Package | සරල සිංහල පැහැදිලි කිරීම |
|---|---|---|
| `@Document(collection = "...")` | `o.s.d.mongodb.core.mapping` | Class එක MongoDB collection එකකට map කරයි. |
| `@Id` | `o.s.d.annotation` | Document එකේ primary key (`_id`) field එක හඳුන්වයි. |
| `@Version` | `o.s.d.annotation` | Optimistic locking සඳහා version number එක තබා ගනී (`DocumentEntity`, `WorkflowLogEntity`). |
| `@Indexed(unique = true)` | `o.s.d.mongodb.core.index` | Unique index metadata (උදා: `staffId`, `email`, `documentCode`, `fileHash`). **සටහන**: Index එක සැබවින්ම Atlas හි හැදෙන්නේ `T-003C` හිදීය (`auto-index-creation: false`). |
| `@CompoundIndex(...)` | `o.s.d.mongodb.core.index` | Fields කිහිපයක් එකට එකතු කර fast query index metadata සාදයි (උදා: `idx_docs_dept_status_created`). |
| `@Valid` | `jakarta.validation` | Nested object එකක් (උදා: `ocrData`, `approvalState`) ඇතුළේ තියෙන validation rules ද run කරවයි. |
| `@AssertTrue` | `jakarta.validation` | Cross-field business rules check කරයි (උදා: `isWithinNormalizedPageBounds()`, `isSafeMetadataClean()`). |

## වැදගත් Security Note එකක්
`@JsonIgnore` (`com.fasterxml.jackson.annotation.JsonIgnore`) annotation එක `UserEntity.passwordHash` මත යෙදීමෙන් Jackson JSON serialization වලදී `passwordHash` leak වීම වළකයි, නමුත් Spring Data MongoDB persistence වලට බාධා නොකරයි.
