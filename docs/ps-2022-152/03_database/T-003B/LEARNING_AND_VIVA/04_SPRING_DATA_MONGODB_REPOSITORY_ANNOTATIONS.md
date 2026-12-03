# 04 — Spring Data MongoDB Repository Annotations and Types

## Entity annotations (දැනටමත් ඇති — [DocumentEntity.java](file:///C:/Projects/DocuMind/backend/src/main/java/com/documind/enterprise/model/DocumentEntity.java#L49-L69))
| Annotation | වැඩේ |
|---|---|
| `@Document(collection="documents")` | class එක collection එකකට map කරයි |
| `@Id` | primary key (`_id`) |
| `@Indexed(unique = true)` | unique index **metadata** — `auto-index-creation=false` නිසා **තවම හැදෙන්නේ නෑ** |
| `@CompoundIndex(...)` | බහු-field index metadata |
| `@Version` | optimistic locking |

## Repository types
| Type | අපි භාවිතා කළාද? |
|---|---|
| `Repository<T, ID>` | **ඔව්** — marker interface, අපි ඉල්ලන methods පමණක් |
| `MongoRepository` | නැහැ — `findAll()`, `deleteAll()` ඇතුළත් (අනවශ්‍ය, අනතුරුදායකයි) |
| `Page<T>` | items + total count (extra count query) |
| `Slice<T>` | items + "ඊළඟ page එකක් තියෙනවාද" (count නෑ) |
| `Pageable` | page number + size + sort |
| `Optional<T>` | 0 හෝ 1 result |

## Generic types
```java
public interface UserRepository extends Repository<UserEntity, String>
```
`UserEntity` = entity type, `String` = `@Id` field එකේ type (`private String id;`). වැරදි type දැම්මොත් startup එකේදී error.

## Method rules
- Spring Data **method name** parse කරයි: `findBy` + property + operator.
- Property නම entity එකේ field එකට හරියටම ගැළපිය යුතුයි (`role`, `roles` නොවේ).
- Annotation `@Query` භාවිතා කර නැහැ — injection අවදානම අඩු කිරීමට.
