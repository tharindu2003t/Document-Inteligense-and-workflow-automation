# 22 — Code Change, Bug and Risk Report

## 1. Changed source (all new files; patch: `evidence/source_change.patch`, 12 files)
Main (`backend/src/main/java/com/documind/enterprise/repository/`): `UserRepository`, `DocumentRepository`, `WorkflowLogRepository`, `AuditLogRepository`; `query/SafePageRequest`, `query/SortPolicy`, `query/UtcTimeRange`.
Test: `fixture/SyntheticFixtures`, `fixture/SyntheticFixtureValidationTest`, `repository/RepositoryContractTest`, `repository/PaginationSortingAndRangeTest`, `repository/RepositoryActivationSafetyTest`.
**No existing source, test, `pom.xml` or YAML file was modified.**

## 2. Changed documentation
36 reports + evidence under `docs/ps-2022-152/03_database/T-003B/`; register edits in `docs/ps-2022-152/00_project_control/`: `MASTER_DEVELOPMENT_TRACKER.md`, `MASTER_BUG_REGISTER.md`, `ENGINEERING_DECISION_LOG.md`, `TEAM_HANDOVER_REGISTER.md`, `PROMPT_HISTORY.md` (appended; history preserved).

## 3. Code review (§56)
Package layout follows existing `com.documind.enterprise.*`; Java 21 compatible; narrow interfaces; `Optional`/`Page`/`Slice` used consistently; no unused imports found in review of new files (compiler clean); no logging in new code; no Lombok needed; no dead code. One deliberate overlap: `SortPolicy.USER` and `findByRole` exist beyond the minimal matrix (small, tested).

## 4. Bugs
**No new defects were confirmed in existing code**, so no bug IDs were created (none invented).
Observation (documentation inconsistency, not a code defect): historical `BUG-011` text still says `10MB (10_485_760L)`, whereas EDL-012 and the code use 20 MiB (20,971,520). Left unedited (historical entry); noted for owner.

**BUG-008 status split**
| Aspect | Status |
|---|---|
| Original OneDrive lock | **Not repaired / not re-tested** (original untouched) |
| Migrated workspace clean build | `clean verify` SUCCESS ×2 (baseline and final) in `C:\Projects\DocuMind` |
| Operational mitigation | Mitigated by migration — supported by the two successful clean builds |

## 5. Risks (this task)
| ID | Risk | Severity | Mitigation / owner |
|---|---|---|---|
| R-B01 | Email lookup is case-insensitive regex; uniqueness is case-sensitive | Medium | normalise email + collation index in T-003C/auth |
| R-B02 | Audit repository not tamper-proof (`save` can update) | Medium | DB privileges + insert-only adapter (later) |
| R-B03 | Offline tests don't prove live query behaviour/index use | Medium | T-003C live tests |
| R-B04 | Dependency CVE scan and Maven distribution checksum NOT_VERIFIED | Medium | owner-approved scan; wrapper checksum |
| R-B05 | `NEEDS_ROUTING`-only triage may miss `UNCLASSIFIED`-department docs with other statuses | Low–Med | EDL-003/BUG-004 clarification |
| R-B06 | Pagination limits (20/100/10 000, 366 days) are unapproved dev defaults | Low | owner decision |
| R-B07 | Repositories accept any `Pageable`; bypass of `SafePageRequest` possible | Low | code review/service rule; controllers must not bind `Pageable` |
| R-B08 | Mockito self-attach warning on future JDKs | Low | configure agent later |
| R-B09 | Stage A original raw evidence unavailable | Low | recorded NOT_VERIFIED |
