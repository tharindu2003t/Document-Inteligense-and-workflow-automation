# 08 — VIVA REVISION AND PRACTICAL EXERCISES (22 Questions — EN + සිංහල)

## Viva Questions (Q1–Q22)
1. **Q1 (`EDL-011`)**: Why did `UserEntity` change from `Set<UserRole> roles` to `UserRole role`?
   - **EN**: Owner approved single-role-per-user (`EDL-011`) to match V4 UI and simplify RBAC; `role` is `@NotNull` with no implicit admin fallback.
   - **SI**: V4 UI හා requirements අනුව එක් user කෙනෙකුට එක් role එකක් (`EDL-011`) approve වූ බැවින් `UserRole role` ලෙස සරල කළෙමු.
2. **Q2**: Does `UserEntity.role` enforce RBAC by itself?
   - **EN**: No, it is domain metadata only; JWT + Spring Security `GrantedAuthority` + department isolation come in Phase 04.
3. **Q3**: How does `UserSummaryDto` reflect `EDL-011`?
   - **EN**: `UserSummaryDto` now exposes `UserRole role` and omits `passwordHash`.
4. **Q4**: Why should a migration never pick an arbitrary role if legacy multi-role data existed?
   - **EN**: Arbitrary selection could cause unintended privilege escalation or break access; ambiguous records require authorized review.
5. **Q5 (`EDL-003`)**: What is the approved hybrid triage policy?
   - **EN**: Unsafe files -> reject; reliable classification -> auto-route; uncertain valid documents -> `NEEDS_ROUTING` manual triage; OCR errors -> `PROCESSING_FAILED`.
6. **Q6**: Why are `60%`/`74%` thresholds NOT in `DocumentEntity`?
   - **EN**: They were unapproved proposals; numeric routing thresholds require separate owner/academic approval.
7. **Q7**: What is the difference between `ocrConfidence` and `classificationConfidence`?
   - **EN**: `ocrConfidence` measures text extraction quality; `classificationConfidence` measures category/department prediction certainty.
8. **Q8**: Why is `triageReason` (`@Size(max=500)`) on `DocumentEntity`?
   - **EN**: Records why a document is in `NEEDS_ROUTING`, `AUTO_REJECTED`, or `PROCESSING_FAILED` without adding a new collection.
9. **Q9**: Why is `UNCLASSIFIED` not treated as an ordinary employee department?
   - **EN**: Unclassified documents must not leak into normal department queues; `NEEDS_ROUTING` isolates them for authorized triage.
10. **Q10 (`EDL-012`)**: Why is `MAX_FILE_SIZE_BYTES` `20,971,520L`?
    - **EN**: Owner approved `20 MiB` (`20 * 1024 * 1024` bytes), matching `spring.servlet.multipart.max-file-size: 20MB` in `application.yml`.
11. **Q11**: Why is `max-request-size` `25MB` when `max-file-size` is `20MB`?
    - **EN**: Allows multipart form boundaries/metadata overhead around a single 20 MiB file; batch limits require separate policy.
12. **Q12**: Does a 20 MiB upload violate MongoDB's 16 MiB BSON limit?
    - **EN**: No, because binaries are stored in controlled local UUID storage (`storageRef`), never inside MongoDB documents.
13. **Q13**: How did we verify `application.yml` and `DocumentEntity` size limits match?
    - **EN**: `DomainSecurityAndBoundaryTest` asserts `MAX_FILE_SIZE_BYTES == 20_971_520L` and checks `application.yml` contains `max-file-size: 20MB`.
14. **Q14**: Why did `.\mvnw.cmd clean verify` fail in the original workspace?
    - **EN**: Windows OneDrive sync locked files under `backend/target/classes` (`BUG-008`).
15. **Q15**: How did we prove `clean verify` works cleanly?
    - **EN**: Copied `backend` to `C:\Users\banda\Projects\DocuMind_Verification\t003a_close_verify` (outside OneDrive), verified `43/43` files SHA-256 identical, and ran `.\mvnw.cmd clean verify` (`32/32` PASS).
16. **Q16**: Does an isolated clean build mean `BUG-008` is fixed in OneDrive?
    - **EN**: No; `ORIGINAL_WORKSPACE_LOCK_REMAINS` until the repo is moved outside OneDrive (with owner approval).
17. **Q17**: Why did we check `runtime_close_stdout.log` for `localhost:27017`?
    - **EN**: To confirm our `application.yml` auto-config exclude prevents unintended MongoDB connections before `T-003C`.
18. **Q18**: Why was `maxDocumentSize=16777216` in `T-003A-FIX` flagged in Section 31?
    - **EN**: It came from an earlier pre-fix run before `MongoAutoConfiguration` was excluded; corrected to cite official MongoDB spec.
19. **Q19**: Why is Maven Wrapper checksum `NOT_VERIFIED`?
    - **EN**: Maven Central returned `404` for `.sha256` (only `.sha512` is published), and substituting SHA-512 into `distributionSha256Sum` is invalid.
20. **Q20**: Why is `T-003A-CLOSE` classified `PARTIAL` and `T-003B` `CONDITIONALLY_READY`?
    - **EN**: Code, `32/32` tests, isolated clean build, runtime, and reports passed, but CVE scan & wrapper SHA-256 are `NOT_VERIFIED` and OneDrive locks `clean` in the original folder.
21. **Q21**: Are `PS/2022/219` or `PS/2022/046` activated yet?
    - **EN**: No, both remain `READY_BUT_DEFERRED_BY_OWNER` per `EDL-009`.
22. **Q22**: What is the next step after owner review?
    - **EN**: `T-003B` (MongoDB Repository interfaces: `UserRepository`, `DocumentRepository`, `WorkflowLogRepository`, `AuditLogRepository`).

## Practical Exercises
1. Run `.\mvnw.cmd verify` in `backend/` and inspect `DomainSecurityAndBoundaryTest` (`14/14`).
2. Inspect `MongoMappingVerificationTest` to see how `MongoMappingContext` verifies `UserEntity.role` without a live database.
