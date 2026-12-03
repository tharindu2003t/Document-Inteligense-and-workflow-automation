# 10 — DATABASE SECURITY ARCHITECTURE (T-003-PRE)

- **Task ID**: `T-003-PRE` | **Owner**: `PS/2022/152` | **Status**: `PLANNED`

1. **Secrets**: `${MONGODB_URI}` injected exclusively via environment variables (`application-local.yml` gitignored); never hardcoded in `pom.xml`, `application.yml`, logs, or Postman.
2. **TLS & Network**: Enforce `mongodb+srv://` TLS; restrict Atlas Network Access to developer/CI IPs (avoid permanent `0.0.0.0/0` where possible).
3. **Least-Privilege DB User**: Application user granted `readWrite` on `documind_db` only (not Atlas `atlasAdmin`).
4. **NoSQL Injection Prevention**: Use Spring Data `MongoRepository` parameterized queries and strict Bean Validation (`@Pattern`, `@NotBlank`); never concatenate raw BSON/JSON strings.
5. **Sensitive Fields**: Store BCrypt password hashes only (`BCryptPasswordEncoder`); exclude `passwordHash` from all DTOs; enforce department isolation (`principal.department == doc.department || SYSTEM_ADMIN`).
