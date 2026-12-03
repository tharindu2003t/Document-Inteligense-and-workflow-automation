# 13 — DATABASE TESTING STRATEGY (T-003-PRE)

- **Unit Tests**: Entity & DTO Bean Validation (`@Valid`), `DocumentStatus` transitions, service logic with Mockito repositories (`@ExtendWith(MockitoExtension.class)`).
- **Database Integration Tests**: Use local MongoDB Community Server 9.0 (detected at `C:\Program Files\MongoDB\Server\9.0\bin` — requires single-node replica set init `rs.initiate()` for `@Transactional` tests) or Atlas M0 test DB (`documind_test`). **Note**: Mocks alone cannot verify unique indexes (`fileHash`), `DuplicateKeyException`, or `@Transactional` rollback; real DB integration tests are mandatory in `T-003E`.
- **Security Tests**: Unauthorized access (`401`), cross-department isolation (`403`), `passwordHash` omitted from DTOs, NoSQL injection payloads rejected.
- **Contract Tests**: Verify `DuplicateDetectionPort`, `DocumentClassificationPort`, `AuditEventPublisher`, and `DocumentIngestionService` contracts using test-only doubles (`@Profile("test")`).
