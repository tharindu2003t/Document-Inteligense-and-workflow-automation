# 01 — CONCEPT GUIDE (T-002 — සිංහල & English)

## 1. Spring Boot & Auto-Configuration (`@SpringBootApplication`)
Spring Boot යනු Java enterprise යෙදුම් ඉක්මනින් හා පිරිසිදුව සෑදීමට උදව් වන framework එකකි. `DocuMindApplication.java` හි ඇති `@SpringBootApplication` annotation එක මඟින්:
- `@Configuration`: Bean definitions හඳුනා ගනී.
- `@EnableAutoConfiguration`: `pom.xml` හි ඇති Web, Security, Validation libraries ස්වයංක්‍රීයව සකසයි.
- `@ComponentScan`: `com.documind.enterprise` යටතේ ඇති සියලුම controllers, configs, සහ handlers සොයා ගනී.

## 2. Dependency Injection (Constructor Injection)
`SecurityConfig.java` හි `CorsProperties` සහ `ObjectMapper` constructor එක හරහා ලබා ගැනීම **Constructor-based Dependency Injection** ලෙස හැඳින්වේ. මෙමඟින් class එක immutable වන අතර unit testing ඉතා පහසු වේ.

## 3. Stateless Security Baseline
REST APIs stateless විය යුතුය (`SessionCreationPolicy.STATELESS`). එනම් server එකේ user session එකක් ගබඩා නොකරයි. Phase 02 හිදී `/api/v1/health` සහ `/actuator/health` පමණක් public කර, අනෙක් සියලු endpoints `401 Unauthorized` ලෙස ආරක්ෂා කර ඇත.
