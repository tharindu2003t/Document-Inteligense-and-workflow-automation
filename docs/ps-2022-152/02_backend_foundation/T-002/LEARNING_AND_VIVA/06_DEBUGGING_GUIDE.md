# 06 — DEBUGGING GUIDE (T-002 — සිංහල & English)

1. **`mvnw.cmd` fails with wrong Java version**: `echo %JAVA_HOME%` සහ `where.exe java` පරීක්ෂා කර User `JAVA_HOME` JDK 21 වෙත යොමු වී ඇත්දැයි තහවුරු කරන්න.
2. **Port `8080` already in use**: `SERVER_PORT=8081 .\mvnw.cmd spring-boot:run` භාවිතා කර වෙනත් port එකකින් start කරන්න.
3. **`401 Unauthorized` on new endpoints**: Phase 02 හිදී `/api/v1/health` සහ `/actuator/health` හැර අනෙක් සියලු paths deny-by-default වේ. Phase 04 JWT implementation තෙක් මෙය අපේක්ෂිත හැසිරීමකි.
4. **`requestId` tracking**: දෝෂයක් (`500` / `400`) ආ විට response JSON හි ඇති `requestId` අගය server logs වල සෙවීමෙන් stack trace නොමැතිවම දෝෂය සොයාගත හැක.
