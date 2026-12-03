# 02 — MAVEN AND DEPENDENCY MANAGEMENT (සිංහල & English)

`backend/pom.xml` හි `<parent>` tag එක (`spring-boot-starter-parent:4.1.3`) මඟින් සියලුම Spring, Jackson, Tomcat, සහ JUnit libraries වල ගැළපෙන versions (BOM) ස්වයංක්‍රීයව පාලනය කරයි. එම නිසා අපට Java 21 සඳහා අතින් version numbers දැමීමට අවශ්‍ය නොවේ.
