# 02 — MONGODB DEPENDENCY INTEGRATION REPORT (`T-003A`)

- **Task ID**: `T-003A` / `T-003A-FIX`
- **File Modified**: `backend/pom.xml` (lines 44–47), `backend/src/main/resources/application.yml`

## 1. Dependency Added
Added `org.springframework.boot:spring-boot-starter-data-mongodb` managed by `spring-boot-starter-parent:4.1.3`.

## 2. Verified Resolved Versions (`mvnw dependency:tree -o`)
| Artifact | Resolved Version | Purpose |
|---|---|---|
| `spring-boot-starter-data-mongodb` | `4.1.3` | Spring Data MongoDB starter |
| `spring-data-mongodb` | `5.1.3` | `@Document`, `@Indexed`, `@Version`, `MongoMappingContext` |
| `mongodb-driver-sync` | `5.8.1` | Official MongoDB synchronous Java driver |
| `org.mongodb:bson` | `5.8.1` | BSON serialization & `ObjectId`/codec support |

## 3. Fail-Safe Auto-Configuration Guard (`T-003A-FIX`)
During `T-003A-FIX` runtime verification, `MongoAutoConfiguration` defaulted to `localhost:27017` when no `MONGODB_URI` was configured. `application.yml` now sets `spring.data.mongodb.auto-index-creation: false` and temporarily excludes `MongoAutoConfiguration`, `DataMongoAutoConfiguration`, `DataMongoRepositoriesAutoConfiguration`, and `MongoHealthContributorAutoConfiguration` until `T-003C` provisions Atlas.
