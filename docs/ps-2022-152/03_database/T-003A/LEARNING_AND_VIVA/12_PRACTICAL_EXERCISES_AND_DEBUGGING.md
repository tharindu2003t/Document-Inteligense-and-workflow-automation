# 12 — PRACTICAL EXERCISES AND DEBUGGING (සරල සිංහල + English Guide)

## Exercise 1: Run All Backend Tests
```powershell
cd backend
.\mvnw.cmd verify
```
Expected: `Tests run: 31, Failures: 0, Errors: 0, Skipped: 0`, `BUILD SUCCESS`.

## Exercise 2: Spot a Path Traversal Bug
`DocumentEntity.storageRef` හි `"../etc/passwd"` ලබා දී `DomainSecurityAndBoundaryTest` run කර බලන්න. `@Pattern` මගින් constraint violation එකක් ලැබෙන ආකාරය නිරීක්ෂණය කරන්න.

## Exercise 3: Debugging `InaccessibleObjectException` in `MongoMappingContext`
`MongoMappingVerificationTest` හි `setSimpleTypeHolder(...)` line එක comment කළහොත් Java 21 `java.time.Instant` reflection error එකක් එන ආකාරය සහ `MongoCustomConversions` එය විසඳන ආකාරය බලන්න.

## Exercise 4: Runtime Health & Security Check
Packaged JAR එක `--server.port=18080` මත run කර `/api/v1/health` (`200`) සහ `/api/v1/documents` (`401`) status codes check කරන්න.
