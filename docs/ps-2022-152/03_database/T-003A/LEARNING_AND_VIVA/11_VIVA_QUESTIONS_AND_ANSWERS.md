# 11 — VIVA QUESTIONS AND ANSWERS (42 Questions — English + සිංහල)

## Architecture & MongoDB Fundamentals (Q1–Q10)
1. **Q1: Why did DocuMind Enterprise choose MongoDB over a relational database?**
   - **EN**: Documents have variable department-specific OCR `extractedFields`, nested `ApprovalState`, and trilingual UTF-8 text that map naturally to BSON documents without rigid schema migrations.
   - **SI**: Document වර්ග අනුව extract වන fields වෙනස් වන නිසාත්, OCR data සහ approval stages nested JSON/BSON ලෙස store කිරීම පහසු නිසාත් MongoDB තෝරා ගන්නා ලදී. (`DocumentEntity.java`)
2. **Q2: Why are there exactly 4 collections?**
   - **EN**: `users`, `documents`, `workflow_logs`, and `audit_logs` cover identity, document metadata/OCR/approvals, cross-dept handoffs, and compliance audits (`EDL-010`). `job_roles` was removed per `EDL-007`.
   - **SI**: `users`, `documents`, `workflow_logs`, `audit_logs` යන collections 4 මගින් සියලු core අවශ්‍යතා ආවරණය වේ; ATS `job_roles` collection එක `EDL-007` යටතේ ඉවත් කර ඇත.
3. **Q3: What is BSON and what is its maximum document size?**
   - **EN**: Binary JSON used by MongoDB; single-document size limit is 16 MiB.
   - **SI**: BSON යනු MongoDB භාවිතා කරන Binary JSON format එකයි. එක් document එකක උපරිම size එක 16 MiB වේ.
4. **Q4: Why are uploaded PDFs/images NOT stored inside MongoDB?**
   - **EN**: Storing binaries in MongoDB would quickly hit the 16 MiB BSON limit and 512 MiB Atlas M0 free-tier quota; files use controlled local UUID storage referenced by `storageRef`.
   - **SI**: Binary files database එකේ දැම්මොත් 16 MiB BSON limit එක සහ 512 MiB Atlas M0 free tier ඉඩ ඉක්මනින් පිරෙනවා. ඒ නිසා UUID-named local storage භාවිතා කර `storageRef` පමණක් DB හි තබයි. (`DocumentEntity.java:76`)
5. **Q5: Why is `workflow_logs` a separate collection instead of an array inside `documents`?**
   - **EN**: Separating `workflow_logs` (linked by `documentId`) prevents unbounded array growth inside `documents` and supports independent status queries (`idx_wf_status_updated`).
   - **SI**: Cross-department handoffs `documents` ඇතුළේ array එකක් ලෙස තැබුවොත් document එක අසීමිතව විශාල විය හැක. එය වළක්වා ගැනීමට `workflow_logs` වෙනම collection එකක් ලෙස තබා ඇත. (`WorkflowLogEntity.java:37`)
6. **Q6: What is the difference between `@Id String id` and `documentCode`?**
   - **EN**: `id` is the internal MongoDB `_id` (ObjectId hex), whereas `documentCode` (e.g. `DOC-4103`) is the human-readable unique business identifier.
   - **SI**: `id` යනු MongoDB හි internal primary key එකයි. `documentCode` යනු UI එකේ සහ audit logs වල පෙන්වන public business code එකයි.
7. **Q7: Why use String for `@Id` in Spring Data MongoDB?**
   - **EN**: Spring Data MongoDB automatically converts between `String` and `ObjectId` when storing/reading `_id`, keeping domain models decoupled from `org.bson.types.ObjectId`.
   - **SI**: `String` `@Id` භාවිතා කිරීමෙන් domain model එක BSON `ObjectId` class එක මත direct depend නොවී cleanly map වේ.
8. **Q8: Why are DTOs implemented as Java 21 `record` classes?**
   - **EN**: Records provide concise, immutable data carriers with automatic constructors, getters, `equals`, and `hashCode` for API projections (`UserSummaryDto`, `DocumentSummaryDto`).
   - **SI**: DTOs වෙනස් නොවන (immutable) data containers වන නිසා Java 21 `record` භාවිතයෙන් boilerplate code අඩු වී safety වැඩි වේ.
9. **Q9: Why does `DocumentEntity` NOT use Lombok `@Data`?**
   - **EN**: `@Data` generates `equals`/`hashCode` on mutable fields and `toString()` exposing all fields; explicit `@Getter`/`@Setter`/`@Builder` avoids accidental sensitive-field `toString()` leaks and entity equality bugs.
   - **SI**: `@Data` මගින් සියලු fields `toString()` වලට දමන නිසාත් mutable fields මත `equals`/`hashCode` හදන නිසාත් explicit `@Getter`/`@Setter` භාවිතා කර ඇත.
10. **Q10: Why is `MongoAutoConfiguration` excluded in `application.yml` right now?**
    - **EN**: To prevent Spring Boot from silently connecting to `localhost:27017` during `T-003A-FIX` before `T-003C` provisions MongoDB Atlas.
    - **SI**: `T-003C` හිදී Atlas URI configure කරන තෙක් Spring Boot විසින් `localhost:27017` වෙත අනවශ්‍ය ලෙස connect වීම වැළැක්වීමටයි. (`application.yml:7-12`)

## Validation, Security & Data Integrity (Q11–Q24)
11. **Q11: What is the difference between Bean Validation and MongoDB schema/index constraints?**
    - **EN**: Bean Validation runs in Java memory when `Validator` or `@Valid` is invoked; MongoDB unique indexes and schema rules enforce integrity at the database server (`T-003C`).
    - **SI**: Bean Validation Java layer එකේදී run වේ; unique index checks සහ DB constraints MongoDB server එකේදී (`T-003C`) enforce වේ.
12. **Q12: Why is `@Valid` required on `ocrData`, `approvalState`, and `steps`?**
    - **EN**: Without `@Valid`, Jakarta Bean Validation only validates top-level fields and skips constraints inside embedded objects and collections.
    - **SI**: `@Valid` නොමැතිව nested objects (`OcrData`, `ApprovalState`, `WorkflowStep`) ඇතුළේ තියෙන validation annotations run නොවේ. (`DocumentEntity.java:108-112`)
13. **Q13: How is `UserEntity.passwordHash` protected from accidental exposure?**
    - **EN**: Annotated with `@JsonIgnore`, omitted from `UserEntity.toString()`, and excluded from `UserSummaryDto`.
    - **SI**: `@JsonIgnore` යොදා, `toString()` වලින් ඉවත් කර, `UserSummaryDto` තුළ නොතැබීමෙන් `passwordHash` leak වීම වළකා ඇත. (`UserEntity.java:46-81`)
14. **Q14: Does `@JsonIgnore` break MongoDB persistence of `passwordHash`?**
    - **EN**: No. Spring Data MongoDB uses its own `MongoConverter` / `PersistentEntity` metadata, not Jackson, so `passwordHash` still persists to MongoDB.
    - **SI**: නැත. MongoDB persistence සඳහා Spring Data MongoDB භාවිතා කරන්නේ Jackson නොව `MongoConverter` නිසා `passwordHash` database එකේ නිවැරදිව save වේ.
15. **Q15: Why is `originalFilename` never used as a filesystem path?**
    - **EN**: User-supplied filenames can contain `../` path traversal or OS-reserved characters; `storageRef` enforces `YYYY/MM/<uuid>[.ext]`.
    - **SI**: User දෙන filename එකේ `../` වැනි path traversal attacks තිබිය හැකි නිසා UUID-based `storageRef` regex pattern එකක් enforce කර ඇත. (`DocumentEntity.java:78-82`)
16. **Q16: Does `@Pattern("^[a-f0-9]{64}$")` on `fileHash` prove duplicate detection works?**
    - **EN**: No. It validates lowercase 64-char hex format only; SHA-256 computation (`PS/2022/046`), unique index enforcement (`T-003C`), and HTTP `409` handling (`T-003D`) are separate layers.
    - **SI**: නැත. එය format එක පමණක් check කරයි; සැබෑ SHA-256 ගණනය (`PS/2022/046`) සහ HTTP `409` duplicate handling පසුව implement වේ.
17. **Q17: Why is `DocumentEntity.MAX_FILE_SIZE_BYTES` set to `10_485_760L`?**
    - **EN**: Matches `spring.servlet.multipart.max-file-size: 10MB` (`10 MiB`) in `application.yml`; V4 UI's `20 MB` is a prototype-only limit (`GAP-01`).
    - **SI**: `application.yml` හි ඇති `10MB` (`10 * 1024 * 1024`) policy එකට සමාන කිරීමටයි; V4 UI හි `20 MB` යනු demo limit එකක් පමණි.
18. **Q18: How does `AuditLogEntity` protect `safeMetadata` beyond the 20-entry limit?**
    - **EN**: Keys are bounded to 64 chars, values to 512 chars, and `isSafeMetadataClean()` rejects credential/token/raw-OCR keys and `Bearer ` values.
    - **SI**: Entries 20ට සීමා කිරීමට අමතරව key/value length limits සහ `password`, `token`, `jwt`, `rawOcr` වැනි forbidden keys block කර ඇත. (`AuditLogEntity.java:81-101`)
19. **Q19: Are `audit_logs` automatically immutable because they are append-oriented?**
    - **EN**: No. Application convention alone does not prevent updates/deletes; database RBAC/write-once permissions are needed in Atlas.
    - **SI**: නැත. Code එකේ append-oriented ලෙස තිබුණත් database level permissions නැතිව ඒවා සම්පූර්ණයෙන් immutable නොවේ.
20. **Q20: Why does `DocumentFilterCriteria` cap `query` at `@Size(max = 100)`?**
    - **EN**: Prevents oversized search strings and mitigates ReDoS/regex abuse in future repository queries (`T-003B`).
    - **SI**: Search query එක characters 100කට සීමා කිරීමෙන් අනවශ්‍ය regex load/ReDoS අවදානම් අඩු වේ. (`DocumentFilterCriteria.java:15`)
21. **Q21: Why are `DocumentSummaryDto` and `DocumentDetailDto` separate?**
    - **EN**: List queues only need summary metadata (`DocumentSummaryDto`), while the Verification Studio needs extracted fields and bounding boxes (`DocumentDetailDto`), reducing payload size.
    - **SI**: List view එකට අවශ්‍ය කෙටි දත්ත `DocumentSummaryDto` මගින්ද, Verification Studio එකට අවශ්‍ය සම්පූර්ණ fields `DocumentDetailDto` මගින්ද ලබා දේ.
22. **Q22: Why are `storageRef` and `extractedText` omitted from `DocumentDetailDto`?**
    - **EN**: `storageRef` is an internal filesystem path; `extractedText` can be up to 200,000 chars and is not needed when structured `extractedFields` are shown.
    - **SI**: `storageRef` internal path එකක් නිසාත්, `extractedText` ඉතා විශාල විය හැකි නිසාත් public DTO වලින් ඉවත් කර ඇත.
23. **Q23: Why do entities use `Instant` instead of `LocalDateTime`?**
    - **EN**: `Instant` represents an unambiguous UTC point on the timeline, avoiding server-timezone bugs across Sri Lanka (`+05:30`) and cloud servers (`UTC`).
    - **SI**: `LocalDateTime` වල timezone නොමැති නිසා cloud server (`UTC`) සහ local (`+05:30`) අතර වෙනස්කම් ඇති වේ; `Instant` සැමවිටම UTC timestamp එකක් ලෙස ක්‍රියා කරයි.
24. **Q24: What does `isTemporalOrderValid()` check?**
    - **EN**: Ensures `updatedAt` is never earlier than `createdAt` when both are non-null.
    - **SI**: `updatedAt` timestamp එක `createdAt` ට වඩා පෙර කාලයක් නොවන බව තහවුරු කරයි.

## Trilingual OCR, Approvals & Concurrency (Q25–Q35)
25. **Q25: How are Sinhala and Tamil OCR texts supported in Java and MongoDB?**
    - **EN**: Java `String` (UTF-16) and MongoDB BSON (UTF-8) natively store Unicode Sinhala (`U+0D80–U+0DFF`) and Tamil (`U+0B80–U+0BFF`).
    - **SI**: Java `String` සහ MongoDB BSON UTF-8 මගින් සිංහල සහ දෙමළ Unicode අකුරු සෘජුවම store කරයි.
26. **Q26: Why can't we assume 200,000 characters = 200,000 bytes in MongoDB?**
    - **EN**: Sinhala and Tamil UTF-8 characters take 3 bytes each, so 200,000 characters require ~600,000 bytes (~586 KB), still safely within 16 MiB.
    - **SI**: සිංහල/දෙමළ අකුරක් UTF-8 හිදී bytes 3ක් ගන්නා නිසා character count එක byte count එකට සමාන නොවේ.
27. **Q27: Why store both `originalValue` and `verifiedValue` in `ExtractedField`?**
    - **EN**: Preserves the raw OCR output for auditability while recording human corrections made in the V4 Verification Studio.
    - **SI**: OCR මගින් ලැබුණු මුල් අගය (`originalValue`) audit සඳහා තබාගෙන, officer නිවැරදි කළ අගය (`verifiedValue`) වෙනම save කරයි.
28. **Q28: What coordinate system does `OcrBoundingBox` use?**
    - **EN**: 1-based `page`, top-left origin `(0,0)`, normalized `[0.0, 1.0]` `x`, `y`, `width`, `height`, with `x + width <= 1.0` and `y + height <= 1.0`.
    - **SI**: Page 1 සිට, top-left `(0,0)` සිට `0.0–1.0` normalized coordinates භාවිතා කරන අතර box එක page එකෙන් පිටතට නොයන බව validate කරයි. (`OcrBoundingBox.java:19-28`)
29. **Q29: Why is `ocrConfidence` validated with `[0.0, 100.0]` and `Double.isFinite()`?**
    - **EN**: Aligns with percentage confidence (`0–100%`) across V4 UI and `DocumentIngestionResult`, while blocking `Double.NaN` and `Infinity`.
    - **SI**: Confidence එක `0–100%` scale එකේ තබා ගැනීමටත් `NaN`/`Infinity` වැනි invalid numbers block කිරීමටත්ය.
30. **Q30: Why use `BigDecimal` for `ApprovalState.totalAmount`?**
    - **EN**: `BigDecimal` avoids binary floating-point rounding inaccuracies in financial approval thresholds (`@DecimalMin("0.00")`, `@Digits(integer=15, fraction=2)`).
    - **SI**: මුදල් අගයන් වලදී `double` වල ඇති වන decimal rounding errors වළක්වා නිවැරදි financial calculations කිරීමට `BigDecimal` භාවිතා කරයි.
31. **Q31: How does `@Version` optimistic locking work in Spring Data MongoDB?**
    - **EN**: Spring Data increments `@Version` on save and includes the expected version in the MongoDB update filter; if another writer changed it first, `OptimisticLockingFailureException` is thrown.
    - **SI**: Document එකක් save කරන විට `@Version` අගය match වේදැයි check කරයි; වෙනත් කෙනෙක් ඊට පෙර update කර ඇත්නම් `OptimisticLockingFailureException` ලැබේ.
32. **Q32: Does `@Version` alone prevent all concurrent approval bugs?**
    - **EN**: No. `@Version` detects conflicting writes during acknowledged persistence, but business-level invariants, retry/conflict HTTP `409` handling, and multi-document transactions (`T-003D`) are still required.
    - **SI**: නැත. `@Version` මගින් write conflict එක detect කළත්, එය handle කරන service logic, retry/409 responses, සහ transactions `T-003D` හිදී implement කළ යුතුය.
33. **Q33: Why are `HR_SHORTLISTED` and `ATS_REJECTED` still in `DocumentStatus` if ATS was removed?**
    - **EN**: Academic approval for `EDL-007` is still pending, so they are marked `@Deprecated(forRemoval = true)` with `isDeprecatedAtsStatus()` rather than removed in a breaking change.
    - **SI**: `EDL-007` සඳහා academic approval තවම ලැබී නැති නිසා code break නොවී `@Deprecated(forRemoval = true)` ලෙස තබා ඇත. (`DocumentStatus.java:25-41`)
34. **Q34: What is the `EDL-003` (`UNCLASSIFIED` vs `UNASSIGNED`) conflict?**
    - **EN**: Proposal Tier 0 SpEL uses `UNCLASSIFIED` -> `AUTO_REJECTED`, whereas V4 UI has a manual triage queue (`UNASSIGNED` / `Needs Routing`). Preserved as `OPEN_DECISION` for owner resolution.
    - **SI**: Proposal එකේ `UNCLASSIFIED` auto-reject වන අතර V4 UI එකේ manual triage (`UNASSIGNED`) පෙන්වයි; මෙය owner decision (`EDL-003`) සඳහා විවෘතව තබා ඇත.
35. **Q35: What is the `EDL-011` (`Set<UserRole>` vs single `UserRole`) conflict?**
    - **EN**: `T-003-PRE` designed `Set<UserRole>` while V4 UI uses one role per demo user. `Set<UserRole>` is preserved pending owner approval.
    - **SI**: `T-003-PRE` හි `Set<UserRole>` ඇති අතර V4 UI හි single role පෙන්වයි; owner තීරණය ලැබෙන තෙක් `Set<UserRole>` preserve කර ඇත.

## Testing, Runtime, Security & Limitations (Q36–Q42)
36. **Q36: How did we test MongoDB entity mapping without a live MongoDB server?**
    - **EN**: `MongoMappingVerificationTest` uses `MongoMappingContext` with `MongoCustomConversions` to verify collection names, `@Id`, `@Version`, and embedded types in memory.
    - **SI**: Live DB එකක් නැතිව `MongoMappingContext` භාවිතා කර collection names, `@Id`, `@Version` නිවැරදිව map වේදැයි test කර ඇත.
37. **Q37: Why did bare `new MongoMappingContext()` initially fail on `java.time.Instant`?**
    - **EN**: Without `MongoCustomConversions.getSimpleTypeHolder()`, `MongoMappingContext` treated `Instant` as an entity class and failed Java 21 module reflection; configuring `SimpleTypeHolder` fixed it.
    - **SI**: `MongoCustomConversions` නොමැතිව `Instant` simple type එකක් ලෙස හඳුනා නොගත් නිසා Java 21 reflection error එකක් ආ අතර, `SimpleTypeHolder` set කිරීමෙන් එය නිවැරදි විය.
38. **Q38: What happens if someone sends `GET /api/v1/documents` right now?**
    - **EN**: Spring Security returns HTTP `401 Unauthorized` (`SecurityConfig.java`), proving the endpoint is protected; it does NOT mean a document controller exists yet.
    - **SI**: `SecurityConfig` මගින් `401 Unauthorized` return කරයි; නමුත් document controller එක තවම implement කර නැත.
39. **Q39: Why did `.\mvnw.cmd clean verify` fail on `clean`?**
    - **EN**: Windows OneDrive sync occasionally locks files inside `backend/target/classes` (`BUG-008`), causing `maven-clean-plugin` deletion to fail while `.\mvnw.cmd verify` succeeds (`31/31` tests).
    - **SI**: Windows OneDrive sync මගින් `target` folder එකේ files lock කිරීම නිසා (`BUG-008`) `clean` fail විය.
40. **Q40: What is the current dependency vulnerability scan & Maven Wrapper integrity status?**
    - **EN**: Both are `NOT_VERIFIED` because `trivy`/`grype`/`dependency-check` are not installed locally and `maven-wrapper.properties` lacks `distributionSha256Sum`.
    - **SI**: Vulnerability scanner එකක් local නොමැති නිසාත් wrapper SHA-256 sum pin කර නොමැති නිසාත් ඒවා `NOT_VERIFIED` ලෙස වාර්තා කර ඇත.
41. **Q41: Are repositories, OCR, JWT, or CRUD services implemented yet?**
    - **EN**: No. `T-003A-FIX` covers domain models, validation, DTOs, mapping verification, and security hardening only; repositories begin in `T-003B`.
    - **SI**: නැත. Repositories (`T-003B`), Atlas (`T-003C`), CRUD (`T-003D`), JWT (Phase 04), සහ OCR (Phase 05) ඉදිරි පියවර වලදී implement වේ.
42. **Q42: Why are `PS/2022/219` and `PS/2022/046` still `READY_BUT_DEFERRED_BY_OWNER`?**
    - **EN**: Per `EDL-009` Backend-First Sequential Development, `PS/2022/152` completes the database and core backend stages before activating teammates.
    - **SI**: `EDL-009` අනුව backend foundation සහ database stages සම්පූර්ණ වූ පසු teammates ලා activate කරන බැවිනි.
