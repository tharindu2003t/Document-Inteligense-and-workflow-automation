# 05 — JACKSON AND JSON SERIALIZATION GUIDE (සිංහල & English)

Spring Boot `4.1.3` හි Jackson 3 (`tools.jackson.databind.ObjectMapper`, v3.1.8) භාවිතා වේ. `SecurityConfig.java` (line 21) හි `ObjectMapper` මඟින් `401`/`403` errors සඳහා `ApiErrorResponse` JSON body එක නිර්මාණය කරයි.
