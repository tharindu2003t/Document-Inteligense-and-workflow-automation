# 03 — Repository Pattern Fundamentals

## Repository එක මොකක්ද?
Database එකට කතා කරන **එකම තැන** (data-access layer). Service එකට "user එකක් හොයන්න" කියලා ඉල්ලන්න පුළුවන්; MongoDB query එක ලියන්නේ repository එකේ (Spring Data විසින් generate කරයි).

```text
Controller -> Service (business rules + authorization) -> Repository (data access) -> MongoDB
```

## ඇයි repository?
1. Query logic එක එක තැනක (maintain කරන්න ලේසියි).
2. Test කරන්න ලේසියි (mock කරන්න පුළුවන්).
3. Database වෙනස් වුණොත් service වෙනස් වෙන්නේ නෑ.

## අපේ project එකේ
| Repository | Entity | Collection |
|---|---|---|
| [UserRepository](file:///C:/Projects/DocuMind/backend/src/main/java/com/documind/enterprise/repository/UserRepository.java) | `UserEntity` | `users` |
| [DocumentRepository](file:///C:/Projects/DocuMind/backend/src/main/java/com/documind/enterprise/repository/DocumentRepository.java) | `DocumentEntity` | `documents` |
| [WorkflowLogRepository](file:///C:/Projects/DocuMind/backend/src/main/java/com/documind/enterprise/repository/WorkflowLogRepository.java) | `WorkflowLogEntity` | `workflow_logs` |
| [AuditLogRepository](file:///C:/Projects/DocuMind/backend/src/main/java/com/documind/enterprise/repository/AuditLogRepository.java) | `AuditLogEntity` | `audit_logs` |

## Repository ≠ Service
Repository **authorize** කරන්නේ නෑ. "මේ user ට මේ document බලන්න අවසරද?" කියන එක **service** එකේ වගකීම (T-004 වලදී).

## Interface විතරද?
ඔව් — අපි ලියන්නේ interface. Spring Data runtime එකේ proxy class එකක් හදයි. **නමුත් දැන් proxy හැදෙන්නේ නෑ**, මොකද `application.yml` හි Mongo auto-configuration exclude කර ඇත (report 18).

## Current limitation
Live database නෑ, ඒ නිසා queries ඇත්තටම run කර නැහැ (T-003C).
