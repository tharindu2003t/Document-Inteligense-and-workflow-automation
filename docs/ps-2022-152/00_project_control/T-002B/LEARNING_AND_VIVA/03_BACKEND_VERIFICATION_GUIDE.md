# 03 — BACKEND VERIFICATION GUIDE (සිංහල & English)

1. `.\mvnw.cmd clean verify`: Java 21 මඟින් code compile කර, JUnit 5 tests `11/11` ධාවනය කර, `.jar` ගොනුව සාදයි.
2. **Live HTTP Check**: `java -jar target\documind-enterprise-0.1.0-SNAPSHOT.jar` start කර `GET /api/v1/health` (`200 OK`) සහ unauthorized `GET /api/v1/documents` (`401 Unauthorized`) පරීක්ෂා කරයි.
