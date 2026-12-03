# 05 — User Repository Code Walkthrough

**Source:** [UserRepository.java](file:///C:/Projects/DocuMind/backend/src/main/java/com/documind/enterprise/repository/UserRepository.java) (47 lines)

## 1. ඇයි? (Why)
Staff accounts (`users` collection) හොයන්න/සුරකින්න data-access contract එක. Login/password logic **නැහැ** (T-004).

## 2. Imports (L3–L11) සහ declaration (L21)
`Department`, `UserRole` (enums), `UserEntity`, `Page`, `Pageable`, `Repository`, `Optional`.
```java
public interface UserRepository extends Repository<UserEntity, String> {
```
Parent = `Repository` (narrow). Generic: entity `UserEntity`, id `String`.

## 3. Methods
| L | Code | Parameters | Returns | Mongo query |
|---|---|---|---|---|
| 22 | `<S extends UserEntity> S save(S user)` | entity | saved entity | insert/replace |
| 24 | `Optional<UserEntity> findById(String id)` | `_id` | Optional | `{_id:?}` |
| 27 | `findByStaffId(String)` | staff id | Optional (unique) | `{staffId:?}` |
| 34 | `findByEmailIgnoreCase(String)` | email | Optional | `{email:/^…$/i}` |
| 36/38 | `existsByStaffId`, `existsByEmailIgnoreCase` | | boolean | exists |
| 40 | `findByDepartment(Department, Pageable)` | dept, page | `Page` | `{department:?}` |
| 42 | `findByDepartmentAndEnabled(...)` | dept, flag, page | `Page` | `{department,enabled}` |
| 45 | `findByRole(UserRole, Pageable)` | single role | `Page` | `{role:?}` |

## 4. Optional
Unique lookup එකකදී user නැත්නම් `Optional.empty()` (null නොවේ). `.orElseThrow(...)` හෝ `.isPresent()` භාවිතා කරන්න. Duplicate records දෙකක් තිබුණොත් `IncorrectResultSizeDataAccessException`.

## 5. Email warning
Email lowercase කරලා save කරන බවට entity එක තහවුරු කරන්නේ නෑ, ඒ නිසා `IgnoreCase`. Regex නිසා index එක හොඳින් භාවිතා නොවේ; unique index එක case-sensitive (reports 09, 16).

## 6. Security
Entity එකේ `passwordHash` ඇත → API එකට යවන්න **එපා**; `UserSummaryDto` වෙත map කරන්න. Role/department filter = data access පමණයි, **authorization නොවේ**.

## 7. Common mistakes
`findByRoles` (typo — field නම `role`); `Optional.get()` empty වෙලාවට; password hash log කිරීම.

## 8. Debug
`RepositoryContractTest.repositoryFactoryParsesEveryDerivedQueryAgainstActualEntityProperties` fail වෙනවා නම් — method name එකේ property නම බලන්න. Live: Mongo shell `db.users.find({staffId:"X"}).explain()`.

## 9. Future / V4 / Limits
Auth service (T-004) `findByEmailIgnoreCase` භාවිතා කරයි. V4 හි System Administration පිටුව `findByDepartment`/`findByRole` භාවිතා කළ හැක. **Live DB verification නැත.**
