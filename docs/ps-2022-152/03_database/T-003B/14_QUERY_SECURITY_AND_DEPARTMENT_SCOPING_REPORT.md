# 14 — Query Security and Department Scoping Report

## 1. Query security review (every repository query)
| Risk | Finding |
|---|---|
| String concatenation / raw JSON | None. No `@Query`, no `MongoTemplate`, no `Criteria` from input. Only derived queries; parameters are bound values. |
| Regex injection | Only `…IgnoreCase` on `email` (2 methods). Spring Data quotes the literal, so user input is not interpreted as a pattern. No caller-supplied regex is possible. |
| Unbounded results | Every multi-result method takes `Pageable` and returns `Page`/`Slice` (test `everyMultiResultQueryIsPagedAndUniqueLookupsUseOptional`). Helper caps size 100. |
| Collection-wide queries | `findAll`/`delete*` not exposed (test-enforced). `findByStatus` is cross-department by design but used by the triage default method; it should be wired only behind reviewer authorization. |
| Sort-field injection | Allowlist helper (report 13). |
| Sensitive retrieval | `UserEntity` includes `passwordHash` — services must map to DTOs. `DocumentEntity` includes `storageRef` (internal path) and OCR text; `DocumentDetailDto`/`DocumentSummaryDto` must remain the API surface. |
| Null handling | Derived equality queries with a `null` argument match documents where the field is null/missing — services must validate non-null inputs. Not enforced at repository level (`NOT_VERIFIED` live). |
| Unique `Optional` with duplicates | Would throw `IncorrectResultSizeDataAccessException`; not silently first-match. |

**Safe ≠ authorized.** Nothing here checks who is calling.

## 2. Department-scoped contracts implemented
`findByDepartment`, `…AndStatus`, `…AndDetectedLanguage`, `…AndCategory`, `…AndCreatedAt[range]` (documents); `findByDepartment`, `…AndEnabled` (users); `findByToDepartmentAndStatus` (workflow). Optional filters are handled by choosing among these methods in the service (no dynamic query builder, avoiding method explosion). Combined filters (e.g., department + status + language) are **deferred** to avoid a combinatorial API; a Criteria-based custom repository is the documented future path (needs live verification).

`Department.ALL` and `UNCLASSIFIED` are valid enum values; a director/admin scope ("ALL") must be interpreted by the service, not the repository.

## 3. Search contract (`DocumentFilterCriteria`)
Fields: `department`, `language`, `status`, `query` (≤100 chars). Department+status and department+language are supported; **status-only** supports triage; `query` (free text) is **not implemented** — exact filename/code lookups exist but wildcard search was rejected (unbounded scan, regex risk). Deferred behaviour: combined multi-filter + keyword search → future custom repository with escaped, anchored, length-limited patterns and a text/prefix index.

## 4. V4 UI traceability (V4 file scanned: 168,014 bytes; keyword counts Triage 20, Workflow 49, Audit 17, CSV 15, System Admin 20; V4 not modified)
| V4 feature | Repository contract | Offline-verified | Live query | Service | Notes |
|---|---|---|---|---|---|
| Document lists per department | `findByDepartment[AndStatus…]` | Parsed ✔ | Pending | Pending | |
| Status / language filters | `AndStatus`, `AndDetectedLanguage` | ✔ | Pending | Pending | |
| Manual triage queue ("Needs Routing") | `findManualTriageQueue` | ✔ | Pending | Pending | reviewer auth pending |
| Workflow history | `findByDocumentId` | ✔ | Pending | Pending | |
| Activity history / audit view | `findByTargetEntityAndTargetId`, `findByActorId` | ✔ | Pending | Pending | |
| Audit CSV export | none | — | — | Deferred (PS/2022/046) | not implemented |
| Dashboard statistics | none (no count/aggregate queries) | — | — | Pending | repository queries ≠ dashboards |
| Verification Studio | `findById`/`findByDocumentCode` (OCR embedded) | ✔ | Pending | Pending | |
| System administration | `UserRepository` queries | ✔ | Pending | Pending | auth pending (T-004) |
| Global keyword search | not implemented | — | — | Deferred | see §3 |
