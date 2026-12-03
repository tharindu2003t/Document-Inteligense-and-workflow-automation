# 19 — Automated Test and Query Verification Report

## Result (final clean build, `evidence/final_build.log`)
**64 tests · 0 failures · 0 errors · 0 skipped · BUILD SUCCESS** (32 baseline + 32 new).

| Class | Tests | New? |
|---|---|---|
| DocuMindApplicationTests | 1 | baseline |
| GlobalExceptionHandlerTest | 4 | baseline |
| HealthAndSecurityBaselineTest | 6 | baseline |
| DomainEntityValidationTest | 5 | baseline |
| DomainSecurityAndBoundaryTest | 14 | baseline |
| MongoMappingVerificationTest | 2 | baseline |
| RepositoryContractTest | 10 | **new** |
| PaginationSortingAndRangeTest | 14 | **new** |
| SyntheticFixtureValidationTest | 6 | **new** |
| RepositoryActivationSafetyTest | 2 | **new** |

## Verification layers (prompt §46)
| # | Layer | Status |
|---|---|---|
| 1 | Interface compilation | ✔ build |
| 2 | Generic types (entity + `String` id, narrow `Repository`) | ✔ `exactlyFourRepositoriesBind…` |
| 3 | Entity property paths | ✔ via 4 |
| 4 | Derived-query parsing | ✔ `MongoRepositoryFactory` with a **mocked** `MongoOperations` (real `MongoMappingContext`/converter); `getRepository` builds every `PartTreeMongoQuery`, so a bad property fails creation. No connection, no `MongoClient`. |
| 4b | Negative controls | ✔ `BrokenRepository.findByNoSuchProperty` fails; `PartTree("findByStaffIdx"/"findByRoles"/"findByDepartmentAndStatuss")` throws |
| 5 | Explicit query binding | N/A — no `@Query` used |
| 6 | Mapping | ✔ baseline `MongoMappingVerificationTest` preserved |
| 7 | Pagination helper | ✔ |
| 8 | Sort allowlists | ✔ incl. injection-style names |
| 9 | Fixture validity | ✔ |
| 10 | Application context | ✔ `RepositoryActivationSafetyTest`, `DocuMindApplicationTests` |
| 11 | Actual query execution | **NOT_VERIFIED — pending T-003C** |

Return-type/shape tests: multi-result → `Page`/`Slice` with `Pageable`; unique → `Optional`; existence → `boolean`; no `delete*`/`findAll*`/`saveAll`; singular `findByRole`; triage default method.

## Honest limits
- The mocked-operations approach proves *parsing and structure*, not that MongoDB returns the right rows, uses the intended index, or that `IgnoreCase`/range boundaries behave as documented. Date-range boundary semantics are asserted for the `UtcTimeRange` helper and by method *name* (`GreaterThanEqual…LessThan`), not by data.
- Mockito self-attaches an agent (JDK warning in the log); harmless today, to be configured before a future JDK blocks it.
- Surefire XML: `evidence/surefire/` (10 files).
