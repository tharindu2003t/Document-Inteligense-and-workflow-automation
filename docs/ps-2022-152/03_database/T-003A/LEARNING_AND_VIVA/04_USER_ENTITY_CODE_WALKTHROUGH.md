# 04 — USER ENTITY CODE WALKTHROUGH (`UserEntity.java`)

- **Location**: `backend/src/main/java/com/documind/enterprise/model/UserEntity.java` (lines 1–82)
- **Collection**: `users`

## 1. ඇයි මේ Class එක තියෙන්නේ?
System එකට login වන staff members ලාගේ සහ system admins ලාගේ account විස්තර, department එක (`Department`), සහ authorization roles (`UserRole`) MongoDB හි store කිරීමට.

## 2. Fields & Validation
- `id` (`@Id`): Internal MongoDB ID.
- `staffId` (`@NotBlank`, `@Size(max=64)`, `@Indexed(unique=true)`): Staff ID (`EMP-1001`).
- `email` (`@NotBlank`, `@Email`, `@Size(max=254)`, `@Indexed(unique=true)`): Corporate email.
- `passwordHash` (`@NotBlank`, `@Size(max=255)`, `@JsonIgnore`): BCrypt hash (Phase 04 JWT හිදී භාවිතා වේ; plaintext password කවදාවත් save නොකරයි).
- `fullName` (`@NotBlank`, `@Size(max=120)`), `department` (`@NotNull Department`).
- `roles` (`@NotEmpty`, `@Size(min=1, max=7)`, `Set<@NotNull UserRole>`): Open decision `EDL-011` යටතේ single vs multi-role තීරණය වන තෙක් `Set<UserRole>` preserve කර ඇත.
- `enabled` (`boolean`, default `true`), `createdAt`, `updatedAt` (`@AssertTrue isTemporalOrderValid()`).
- `toString()`: `passwordHash` සහ `email` ඇතුළත් නොකර safe string එකක් return කරයි.

## 3. Common Mistakes & Security
- **Mistake**: `UserEntity` එක direct REST controller එකෙන් return කිරීම. **Fix**: සැමවිටම `UserSummaryDto` return කරන්න (`passwordHash` නැත).
