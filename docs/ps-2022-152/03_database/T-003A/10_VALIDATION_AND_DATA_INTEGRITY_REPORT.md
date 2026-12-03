# 10 — VALIDATION AND DATA INTEGRITY REPORT (`T-003A`)

- **API**: Jakarta Bean Validation `3.1.1` (Hibernate Validator via `spring-boot-starter-validation:4.1.3`).

## 1. Validation Layers Distinguished
1. **Java Bean Validation** (`@NotNull`, `@Pattern`, `@Valid`, `@AssertTrue`): Enforced when `Validator.validate(...)` or Spring `@Valid` is invoked.
2. **Domain Invariants**: Cross-field checks (`isWithinNormalizedPageBounds`, `isCurrentStageIndexWithinBounds`, `isTemporalOrderValid`, `isSafeMetadataClean`).
3. **MongoDB Unique Indexes / Schema Validation**: Deferred to `T-003C` (Atlas).
4. **Service-Layer Business Validation & Authorization**: Deferred to `T-003D` / Phase 04+.

## 2. Key Integrity Rules Verified
- SHA-256 format (`^[a-f0-9]{64}$`) validates syntax only; cryptographic hashing is `PS/2022/046` scope.
- `storageRef` strict `YYYY/MM/<uuid>[.ext]` regex blocks path traversal.
- `fileSizeBytes <= 10_485_760L` matches `application.yml` (`10MB`).
