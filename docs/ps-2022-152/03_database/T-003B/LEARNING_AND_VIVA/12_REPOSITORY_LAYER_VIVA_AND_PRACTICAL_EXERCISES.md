# 12 — Repository Layer Viva and Practical Exercises

Format: **Q** — *English answer* — සිංහල — `ref`. Follow-up (FU) where useful. Live Atlas connectivity and CRUD services are **not** implemented; answers say so where relevant.

## A. Repository pattern & Spring Data
1. **What is the repository pattern?** *A layer that isolates data access behind an interface.* — Database එකට කතා කරන තැන එක layer එකකට සීමා කිරීම. `UserRepository.java#L21`. FU: Service එකෙන් වෙනස?
2. **Repository vs service?** *Repository fetches/saves; service applies business rules and authorization.* — Repository දත්ත ගන්නවා; අවසර/ව්‍යාපාර නීති service එකේ. `UserRepository` Javadoc.
3. **Why interfaces only?** *Spring Data generates the implementation proxy at runtime.* — Implementation එක Spring Data හදනවා. FU: Proxy දැන් හැදෙනවාද? **No** — auto-config excluded (`application.yml`).
4. **Why `Repository` not `MongoRepository`?** *Narrowest contract: no `findAll`/`delete*`.* — අනවශ්‍ය/අනතුරුදායක methods නැති නිසා. `RepositoryContractTest#noDestructiveOrUnboundedMethodsAreExposed`.
5. **What do the generics `<UserEntity, String>` mean?** *Entity type and `@Id` type.* — Entity සහ id type. `UserEntity.java#L34-L35`.
6. **What is a derived query?** *Query generated from the method name.* — Method නමෙන් query හැදීම. report 09.
7. **What happens with a misspelled property?** *`PropertyReferenceException` at repository creation.* — Repository හදද්දී error. `RepositoryContractTest#negativeControlRepositoryWithBadPropertyFailsFactoryCreation`.
8. **How did you test parsing without MongoDB?** *`MongoRepositoryFactory` with a mocked `MongoOperations`; no connection is made.* — Mock operations; DB connection නැත. `RepositoryContractTest#offlineOperations`.
9. **Does that prove queries return correct data?** *No; only structure/parsing. Live tests are T-003C.* — නැහැ; ප්‍රතිඵල ඔප්පු නොවේ.
10. **What is a `default` method in a repository?** *Java interface method with a body, e.g. `findManualTriageQueue`.* — Body එකක් ඇති interface method. `DocumentRepository#L65`.

## B. Optional, identifiers, uniqueness
11. **Why `Optional`?** *Explicit "0 or 1" result, avoids null.* — null වෙනුවට පැහැදිලි empty. 
12. **How should `Optional` be consumed?** *`orElseThrow`, `map`, `isPresent`; avoid `get()` blindly.* — `orElseThrow` භාවිතා කරන්න.
13. **Internal id vs business id?** *`id` is Mongo `_id`; `documentCode`, `staffId`, `wfCode`, `eventId` are public business identifiers.* — `id` internal; code/staffId public. report 08.
14. **What if two records share a "unique" value?** *`IncorrectResultSizeDataAccessException`; we never silently pick the first.* — Exception.
15. **Does `@Indexed(unique=true)` enforce uniqueness now?** *No: `auto-index-creation=false`, index not created; enforcement is a T-003C task.* — දැන් enforce නොවේ.
16. **Why is `existsByFileHash` not enough for duplicate detection?** *Check-then-insert race; need unique index + `DuplicateKeyException` → 409.* — Race condition. `DocumentRepository#L36`.
17. **Why `findByEmailIgnoreCase`?** *Email isn't normalised; regex `/i` is used.* — Email normalise නැති නිසා. FU: downside? Index not used well; unique index case-sensitive.
18. **What is the single-role rule?** *EDL-011: one `UserRole` per user; `findByRole`.* — එක් user කෙනෙකුට එක් role. `RepositoryContractTest#userRepositoryUsesSingularRoleProperty`.

## C. Pagination, Page vs Slice, sorting
19. **Why paginate?** *Bound memory/time and prevent bulk data exposure.* — සීමා රහිත results වළක්වයි.
20. **Default and max page size?** *20 and 100 — dev defaults awaiting owner approval.* — 20 / 100 (අනුමත නොවේ). `SafePageRequest#L16-L20`.
21. **Page numbering?** *Zero-based.* — 0 සිට.
22. **Page vs Slice?** *Page runs an extra count query; Slice only knows if another slice exists.* — Count extra; Slice ලාභයි.
23. **Why Slice for audit/workflow?** *Growing collections; avoid costly counts.* — ලොග් වේගයෙන් වැඩි වේ.
24. **Deep pagination risk?** *`skip` cost grows with offset; we cap page index at 10 000.* — Offset වැඩි වෙද්දී මන්දගාමී.
25. **Why a secondary sort key `id`?** *Deterministic order across pages.* — Page අතර stable order. `SortPolicy#L65`.
26. **Why a sort allowlist?** *Prevent arbitrary/sensitive field sorting and injection-style input.* — `passwordHash` වැනි fields වළක්වයි. `PaginationSortingAndRangeTest`.
27. **Can a caller bypass `SafePageRequest`?** *Repositories accept any `Pageable`; services/controllers must construct it safely (risk R-B07).* — Service එක බලාගත යුතුයි.

## D. Query safety & authorization
28. **How do you prevent query injection?** *Only derived queries with bound parameters; no `@Query`/concatenation.* — Parameters bind.
29. **Is regex used?** *Only `IgnoreCase` on email, literal-escaped.* — Escape කළ literal පමණයි.
30. **Does department scoping equal authorization?** *No; services must validate role and department.* — නැහැ.
31. **Role-based authorization — where?** *Service layer, T-004 (JWT/RBAC) — not implemented.* — T-004.
32. **Why not expose repositories as REST?** *No Spring Data REST; would bypass authorization and DTOs.* — Security.
33. **Which data must never leave the service layer?** *`passwordHash`, `storageRef`, raw OCR text.* — API එකට නොයැවිය යුතු දේ.

## E. Triage, dates, audit
34. **How is manual triage queried?** *`findManualTriageQueue` → status `NEEDS_ROUTING`, excluding failures/rejections, no threshold.* — Status `NEEDS_ROUTING`. report 15.
35. **Known gap?** *`UNCLASSIFIED` documents with other statuses aren't in the queue (R-B05).* — එවැනි documents නැත.
36. **Date range semantics?** *`from ≤ t < to`, UTC `Instant`.* — from ඇතුළත්, to ඇතුළත් නොවේ. `UtcTimeRange`.
37. **Why not `Between`?** *Boundary semantics unclear.* — Boundary අවිනිශ්චිත.
38. **Is the audit repository immutable?** *No; `save` can update; needs DB permissions/insert-only adapter.* — නැහැ.
39. **Why `findByTargetEntityAndTargetId`?** *`targetId` unique only per entity type.* — Type අනුව.

## F. Indexes, activation, testing, Git
40. **What is a compound index and field order?** *Equality fields, then sort, then range (ESR); e.g. `{department,status,createdAt}`.* — Order වැදගත්. report 16.
41. **Were indexes created?** *No; metadata only; proposals in report 16.* — නැහැ.
42. **Why does the app still start without MongoDB?** *Mongo auto-configurations are excluded; repositories are not proxied.* — Auto-config exclude. `RepositoryActivationSafetyTest`.
43. **How would T-003C activate repositories?** *A dedicated profile removing exclusions, `MONGODB_URI` from env, indexes explicit.* — Profile එකක්. report 18.
44. **Why synthetic fixtures?** *Safe, deterministic, valid test data without real personal data.* — ව්‍යාජ දත්ත.
45. **Unit vs integration test?** *Unit = offline; integration = real DB (T-003C).* — වෙනස.
46. **Why was the workspace migrated?** *OneDrive file locks (BUG-008); copy, not move; original retained.* — Lock නිසා.
47. **Why `clean verify`?** *Deletes old build output and runs all tests — proves reproducibility.* — පැරණි output මකා tests run කරයි.
48. **What are the current limits?** *No live DB, no CVE scan, no checksum, no services/controllers.* — මේවා නැත.

## Practical exercises (ප්‍රායෝගික)
1. Open `UserRepository`, add `findByFullName` mentally — run `RepositoryContractTest`; explain why it would need an index and why we avoided it.
2. Change `MAX_PAGE_SIZE` to 50 in a scratch copy and list tests that fail.
3. Write the Mongo filter for `findByDepartmentAndCreatedAtGreaterThanEqualAndCreatedAtLessThan`.
4. Explain, using `explain()` ideas, why `findByDepartmentAndStatus` uses `idx_docs_dept_status_created`.
5. Run `.\mvnw.cmd clean verify` and match `Tests run: 64` to the table in report 19.
6. Draw the layers: Controller → Service → Repository → MongoDB, and mark which are implemented today (only repository interfaces).
