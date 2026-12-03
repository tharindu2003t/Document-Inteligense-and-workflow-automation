# 18 — Repository Activation and Configuration Report

## 1. Current mechanism (inspected, unchanged)
`application.yml` excludes four auto-configurations: `MongoAutoConfiguration`, `DataMongoAutoConfiguration`, `DataMongoRepositoriesAutoConfiguration`, `MongoHealthContributorAutoConfiguration`; and sets `spring.data.mongodb.auto-index-creation: false`. `DocuMindApplication` uses a plain `@SpringBootApplication` (no `@EnableMongoRepositories`).

## 2. Effect of adding repository interfaces
Spring Data repositories are scanned/proxied by `DataMongoRepositoriesAutoConfiguration`. Because that class is excluded, the four interfaces are **ordinary unused interfaces**: no proxies, no `MongoClient`, no `MongoTemplate`, no localhost/Atlas connection, no index creation. Verified by:
- `RepositoryActivationSafetyTest` (full `@SpringBootTest`, profile `test`): zero beans of the 4 repository types, `MongoClient`, `MongoTemplate`; `auto-index-creation=false`.
- Final runtime log inspection: no `27017`, no Mongo driver cluster messages, 0 exception lines.

## 3. Deliberate non-actions
No `@EnableMongoRepositories`, no new profile, no fake/no-op repository beans, no change to `application*.yml`. When persistence is disabled the application therefore exposes **no** repository bean at all (a service injecting one would fail at startup — fail-safe, not a pretend success).

## 4. Proposed T-003C activation strategy (not implemented)
Introduce a dedicated profile (e.g. `mongo`) whose configuration (a) removes the four exclusions for that profile only, (b) requires `MONGODB_URI` from the environment with no default (startup fails if missing), (c) keeps `auto-index-creation=false` until indexes are reviewed, (d) is exercised by integration tests using a throw-away database. The default/`test` profiles stay foundation-only. Because exclusions live in `application.yml` under `spring.autoconfigure.exclude`, a profile file must override that list — verify list-override semantics in T-003C (`NOT_VERIFIED` here).
