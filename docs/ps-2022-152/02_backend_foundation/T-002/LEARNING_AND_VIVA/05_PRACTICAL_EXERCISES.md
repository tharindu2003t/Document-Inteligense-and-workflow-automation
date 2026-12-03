# 05 — PRACTICAL EXERCISES (T-002 — සිංහල & English)

1. **Exercise 1**: `backend/` directory එක තුළ `.\mvnw.cmd clean test` ධාවනය කර සියලු JUnit 5 tests (`DocuMindApplicationTests`, `HealthAndSecurityBaselineTest`, `GlobalExceptionHandlerTest`) pass වන ආකාරය නිරීක්ෂණය කරන්න.
2. **Exercise 2**: `.\mvnw.cmd spring-boot:run` මඟින් server එක start කර, `curl.exe -i http://localhost:8080/api/v1/health` (expect `200 OK`) සහ `curl.exe -i http://localhost:8080/api/v1/documents` (expect `401 Unauthorized`) පරීක්ෂා කරන්න.
3. **Exercise 3**: `application-example.yml` පරීක්ෂා කර, Spring profiles (`dev` vs `test`) `CORS_ALLOWED_ORIGINS` වෙනස් කරන ආකාරය අධ්‍යයනය කරන්න.
