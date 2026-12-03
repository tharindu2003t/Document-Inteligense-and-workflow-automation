# 08 — Repository Architecture and Identifier Report

## 1. Inspected stack (`CURRENTLY_REVERIFIED`)
Spring Boot 4.1.3 · Spring Data MongoDB **5.1.3** · Spring Data Commons 4.1.3 · MongoDB driver 5.8.1 · Java 21. Synchronous API only; no reactive or Spring Data REST dependency added; `pom.xml` unchanged.

## 2. Decision: narrow `Repository<T, ID>` base
Alternatives considered: `MongoRepository` (adds `findAll`, `deleteAll`, `saveAll`… unbounded/destructive), `ListCrudRepository`, `PagingAndSortingRepository` (`findAll(Pageable)` = collection-wide). Chosen: marker `org.springframework.data.repository.Repository` + explicitly declared methods only. Enforced by test `noDestructiveOrUnboundedMethodsAreExposed` and `exactlyFourRepositoriesBind…`.

## 3. Four repositories (package `com.documind.enterprise.repository`)
| Interface | Entity | Collection | `@Id` type |
|---|---|---|---|
| `UserRepository` | `UserEntity` | `users` | `String id` |
| `DocumentRepository` | `DocumentEntity` | `documents` | `String id` |
| `WorkflowLogRepository` | `WorkflowLogEntity` | `workflow_logs` | `String id` |
| `AuditLogRepository` | `AuditLogEntity` | `audit_logs` | `String id` |

No additional collections or models were added (EDL-010). Helpers live in `repository.query` (`SafePageRequest`, `SortPolicy`, `UtcTimeRange`).

## 4. Identifier taxonomy
| Kind | Field | Notes |
|---|---|---|
| Internal persistence id | `id` (String, `@Id`) | MongoDB `_id`; entity declares String, mapped to ObjectId if the value is a valid hex ObjectId, otherwise stored as string. Strategy unchanged. |
| Staff identifier | `UserEntity.staffId` | unique index declared |
| Email | `UserEntity.email` | unique index declared; not lowercase-normalised by entity |
| Document code | `DocumentEntity.documentCode` | unique index declared |
| File hash | `DocumentEntity.fileHash` | 64 lowercase hex (SHA-256), unique index declared |
| Workflow code | `WorkflowLogEntity.wfCode` | unique index declared |
| Audit event id | `AuditLogEntity.eventId` | unique index declared |
| Cross references | `WorkflowLogEntity.documentId`, `AuditLogEntity.targetId` | plain Strings, no `@DBRef` |

`WorkflowLogEntity.documentId` holds the *document's internal `id`* (per entity Javadoc "Referenced by documentId") — fixtures follow this (`doc-<code>`).

## 5. Foundation-only startup
See report 18: no repository bean is created while the Mongo auto-configurations remain excluded.
