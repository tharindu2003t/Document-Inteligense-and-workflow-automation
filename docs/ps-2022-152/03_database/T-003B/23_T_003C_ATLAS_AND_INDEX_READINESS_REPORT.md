# 23 — T-003C Atlas and Index Readiness Report (planning only)

**Readiness: CONDITIONALLY_READY.** Nothing from T-003C was started: no Atlas account, cluster, credentials, URI or connection.

## 1. Inventory handed over
- Repositories (4) — see reports 09–12; declared methods (each includes `save` and `findById`): User 9, Document 13 (incl. 1 default method), Workflow 8, Audit 7 = **37 declared**, of which 33 are queries (derived or default) and 4 are `save`. (`findById` counted as a query.)
- Collections (4): `users`, `documents`, `workflow_logs`, `audit_logs`. Id type `String` for all.
- Indexes: report 16 (declared vs proposed, ESR order).

## 2. Unique indexes to verify/create
`users.staffId`, `users.email` (decide case handling first), `documents.documentCode`, `documents.fileHash`, `workflow_logs.wfCode`, `audit_logs.eventId`. Verification plan: insert duplicate → expect `DuplicateKeyException`; prove `Optional` lookups with seeded duplicates fail loudly in a scratch database only.

## 3. Configuration requirements
Environment variable `MONGODB_URI` (no default, never committed); dedicated `mongo` profile removing the four auto-config exclusions for that profile only (report 18); `auto-index-creation=false` retained, indexes created by an explicit reviewed step; database name explicit in URI; health indicator re-enabled only in that profile.

## 4. Connection security
TLS (Atlas default), least-privilege DB user (readWrite on the app DB only; audit user later insert/find only), IP allow-list for the developer, no credentials in repo/logs/reports, URI via env or secret store, no `0.0.0.0/0` unless owner accepts the risk. Free tier: Atlas M0 = 512 MiB, limited connections and no backup features — fits 4 collections but audit growth and indexes must be monitored.

## 5. Live verification requirements
Run every repository method against a scratch Atlas database with fixtures (`SyntheticFixtures`); check `explain()` for index usage per report 16; verify range boundaries (`>= from`, `< to`), `IgnoreCase` behaviour, null handling, `Slice`/`Page` counts, sort tie-breaker stability, optimistic-lock `@Version` behaviour on documents/workflows, and that `@Indexed` metadata matches created indexes.

## 6. Conditions that keep readiness "conditional"
1. Owner approval to begin T-003C, to create an Atlas account and to handle credentials safely.
2. Dependency vulnerability scan (NOT_VERIFIED) — recommended before first live connection.
3. Owner decisions: email normalisation, pagination defaults, triage queue scope, audit access roles.
4. Maven distribution checksum policy (optional).
5. Stage A raw evidence remains unavailable (recorded, non-blocking).

## 7. Known risks
R-B01 … R-B09 (report 22).
