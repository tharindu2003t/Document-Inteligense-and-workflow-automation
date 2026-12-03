# 03 — DATABASE VALIDATION AND SECURITY EXPLAINED

## Defense-in-Depth Layers in DocuMind Enterprise
1. **DTO Projection Layer (`dto/db/`)**: `UserSummaryDto` හි `passwordHash` නැත; `DocumentSummaryDto` හි `storageRef` නැත.
2. **Entity Serialization & Logging Layer**: `@JsonIgnore` on `passwordHash` + safe `toString()` in `UserEntity` & `AuditLogEntity`.
3. **Bean Validation Layer (`jakarta.validation`)**: Regex (`storageRef`, `fileHash`), length/size bounds (`@Size`, `@Max`), and cross-field `@AssertTrue` invariants.
4. **MongoDB Index & RBAC Layer (Pending `T-003C`)**: Unique indexes (`staffId`, `email`, `documentCode`, `fileHash`) + Atlas user permissions.
5. **Service & Security Layer (Pending `T-003D` / Phase 04)**: JWT auth, department-scoped authorization, BCrypt, SHA-256 computation.
