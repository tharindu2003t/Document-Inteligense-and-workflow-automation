# 10 — PHASE 03 DEPENDENCY CHECKPOINTS (T-002B)

Incremental database handover checkpoints owned by `PS/2022/152` (no DB implemented in `T-002B`):

| Checkpoint | Providing | Receiving | Required Files | Acceptance Tests | Remaining Dependencies | Earliest Handover |
|---|---|---|---|---|---|---|
| **A: Shared Schema & Entity Contracts** | 152 | 046, 219 | `User`, `DocumentRecord`, `WorkflowLog`, `AuditLog`, DB DTOs | Bean Validation & JSON serialization unit tests | Phase 03 start approval | Phase 03 Step 1 |
| **B: Repository Interfaces & Test Fixtures** | 152 | 046 | `UserRepository`, `DocumentRepository`, `WorkflowLogRepository`, `AuditLogRepository` | Mocked repository contract tests | Checkpoint A | Phase 03 Step 2 |
| **C: MongoDB Connectivity & Indexes** | 152 | 046 | `MongoConfig`, `application*.yml` (`${MONGODB_URI}`), `@Indexed(unique=true)` on `fileHash` | Atlas connection & unique index creation test | Atlas M0 URI + Checkpoint B | Phase 03 Step 3 |
| **D: DB Services & Integration Tests** | 152 | 046, 219 | CRUD services, `MongoTransactionManager`, backup/restore script | `@Transactional` rollback & `DuplicateKeyException` (`409`) tests | Checkpoint C | Phase 03 Step 4 |
| **E: Verified Database Foundation** | 152 | ALL | Full `mvn verify` + DB integration suite | All Phase 03 tests pass; PR merged to `develop` | Checkpoint D | End of Phase 03 |
