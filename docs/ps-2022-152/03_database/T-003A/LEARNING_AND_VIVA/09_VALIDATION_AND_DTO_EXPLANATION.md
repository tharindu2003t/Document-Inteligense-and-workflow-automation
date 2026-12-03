# 09 — VALIDATION AND DTO EXPLANATION (සරල සිංහල + English Guide)

## 1. Entity vs DTO (Data Transfer Object)
- **Entity (`@Document`)**: Database එකේ store වෙන සම්පූර්ණ object එක (`passwordHash`, `storageRef`, `@Version` ඇතුළත්).
- **DTO (`record` in `dto/db/`)**: API responses හෝ search filters සඳහා භාවිතා කරන safe, immutable Java 21 `record` objects (`UserSummaryDto`, `DocumentSummaryDto`, `DocumentDetailDto`, `DocumentFilterCriteria`, `WorkflowLogDto`, `AuditLogDto`).
- **Rule**: Controller එකකින් කවදාවත් Entity එකක් direct return නොකරන්න; සැමවිටම DTO එකකට map කර return කරන්න.

## 2. Bean Validation vs Database Constraints
- Bean Validation (`jakarta.validation`) run වෙන්නේ Java application layer එකේදී (`Validator.validate(...)` හෝ Spring `@Valid` call කළ විට) පමණයි.
- Database unique constraints (`staffId`, `email`, `documentCode`, `fileHash`) enforce වෙන්නේ MongoDB Atlas හි unique indexes create කළ පසුවයි (`T-003C`).
