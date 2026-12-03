# 04 — SPRING SECURITY CONFIGURATION GUIDE (සිංහල & English)

`SecurityConfig.java` හි `securityFilterChain()` මඟින් `/api/v1/health` සහ `/actuator/health` පමණක් public කර, අනෙක් සියලු endpoints `401 Unauthorized` ලෙස අවහිර කරයි (Deny-by-default). `userDetailsService()` bean එක මඟින් default password generate වීම වළක්වයි.
