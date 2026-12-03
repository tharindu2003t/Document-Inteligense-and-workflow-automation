# 02 — CODE WALKTHROUGH (T-002 — සිංහල & English)

## 1. `DocuMindApplication.java` (`backend/src/main/java/com/documind/enterprise/DocuMindApplication.java`)
- Lines 10–15: `SpringApplication.run(DocuMindApplication.class, args)` මඟින් embedded Tomcat server එක port `8080` හි ආරම්භ කරයි.

## 2. `HealthController.java` (`.../controller/HealthController.java`)
- `@RestController` + `@RequestMapping("/api/v1/health")` (Lines 12–14): JSON ප්‍රතිචාර ලබා දෙන REST controller එකකි.
- `health()` method (Lines 16–21): `HealthResponse` record එක `200 OK` සමඟ ආපසු යවයි (`status="UP"`, `service="documind-enterprise"`, `apiBasePath="/api/v1"`).

## 3. `SecurityConfig.java` (`.../security/SecurityConfig.java`)
- `securityFilterChain()` (Lines 39–57):
  - CSRF disable කර stateless session policy (`STATELESS`) සකසයි.
  - `GET /api/v1/health` සහ `GET /actuator/health` පමණක් `permitAll()` කරයි.
  - `.anyRequest().authenticated()` මඟින් අනෙක් සියලු requests අවහිර කරයි.
  - `authenticationEntryPoint` සහ `accessDeniedHandler` මඟින් `ApiErrorResponse` JSON (`401`/`403`) ලබා දෙයි.

## 4. `GlobalExceptionHandler.java` (`.../exception/GlobalExceptionHandler.java`)
- `@RestControllerAdvice`: සියලුම controllers වල ඇති වන errors එකම ස්ථානයකදී හසුරුවයි.
- `MethodArgumentNotValidException` (`400`), `HttpMessageNotReadableException` (`400`), `HttpRequestMethodNotSupportedException` (`405`), `HttpMediaTypeNotSupportedException` (`415`), `NoResourceFoundException` (`404`), සහ `Exception` (`500` — stack trace හෝ secrets කිසිවක් පිටතට නොයවයි).
