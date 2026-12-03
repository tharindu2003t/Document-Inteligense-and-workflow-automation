# 12 — INDEX AND MONGODB CONFIGURATION AUDIT (`T-003A-FIX`)

- **Index Metadata Verified**: `users` (`staffId`, `email` unique), `documents` (`documentCode`, `fileHash` unique, `idx_docs_dept_status_created`), `workflow_logs` (`wfCode` unique, `idx_wf_doc_updated`, `idx_wf_status_updated`), `audit_logs` (`eventId` unique, `timestamp`, `idx_audit_target_ts`, `idx_audit_actor_ts`).
- **Configuration Fix (`BUG-022`)**: First runtime test revealed `MongoAutoConfiguration` connecting to `localhost:27017`. `application.yml` now sets `spring.data.mongodb.auto-index-creation: false` and excludes the 4 MongoDB auto-configurations (`MongoAutoConfiguration`, `DataMongoAutoConfiguration`, `DataMongoRepositoriesAutoConfiguration`, `MongoHealthContributorAutoConfiguration`) until `T-003C` provisions Atlas.
- **T-003C Plan**: Remove temporary auto-config excludes, configure `${MONGODB_URI}`, create unique & compound indexes explicitly, and verify `db.<coll>.getIndexes()`.
