# 01 — SINGLE ROLE RBAC ARCHITECTURE EXPLAINED (සරල සිංහල + English Guide)

- **Source**: `backend/src/main/java/com/documind/enterprise/model/UserEntity.java` (lines 62–63, 76–79), `UserSummaryDto.java` (line 17).
- **Before vs After (`EDL-011`)**:
  - *Before*: `private Set<@NotNull UserRole> roles;`
  - *After*: `@NotNull private UserRole role;`
- **ඇයි මේ වෙනස කළේ?**
  - V4 UI එක සහ DocuMind project requirements අනුව එක් staff member කෙනෙකුට එක් පැහැදිලි role එකක් (`DEPT_OFFICER`, `DEPT_REVIEWER`, `DEPT_MANAGER`, etc.) ලබා දීමෙන් authorization logic එක සරල සහ ආරක්ෂිත වේ.
- **වැදගත් Security Boundary එක**:
  - `UserEntity.role` යනු database field එකක් පමණි. එය තනිවම access control (RBAC) enforce නොකරයි.
  - Phase 04 හිදී JWT + Spring Security `GrantedAuthority` + `Department` check එකතු වූ පසු සැබෑ RBAC ක්‍රියාත්මක වේ.
