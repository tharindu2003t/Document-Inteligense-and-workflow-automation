# 12 — DEBUGGING AND TROUBLESHOOTING GUIDE (T-003-UPGRADE — සිංහල & English)

1. **`Failed to delete target\maven-archiver` during `clean`**: OneDrive sync lock නිසා ඇතිවේ; `.\mvnw.cmd verify` ධාවනය කිරීමෙන් හෝ OneDrive sync pause කිරීමෙන් විසඳිය හැක.
2. **`@WithMockUser` returns `401` in Spring Boot 4**: `spring-security-test` වෙනුවට `spring-boot-starter-security-test` භාවිතා කරන්න.
3. **`ObjectMapper` not found**: Spring Boot 4 හි `tools.jackson.databind.ObjectMapper` import කරන්න.
