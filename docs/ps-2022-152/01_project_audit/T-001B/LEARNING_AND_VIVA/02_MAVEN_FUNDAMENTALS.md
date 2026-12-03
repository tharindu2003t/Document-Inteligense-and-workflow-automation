# 02 — MAVEN FUNDAMENTALS (සිංහල & English)

## 1. What is Apache Maven? (Maven යනු කුමක්ද?)
Maven යනු Java ව්‍යාපෘතිවල **Build Automation** සහ **Dependency Management** සිදු කරන ප්‍රධාන මෙවලමයි.
- **`pom.xml` (Project Object Model)**: ව්‍යාපෘතියේ නම, Java සංස්කරණය (`21`), සහ අවශ්‍ය libraries (Spring Boot, MongoDB, JWT, Tess4J, Lombok) සඳහන් කරන ප්‍රධාන XML ගොනුවයි.
- **Dependencies**: අපට අවශ්‍ය `.jar` ගොනු අතින් download නොකර, Maven විසින් Maven Central වෙතින් ස්වයංක්‍රීයව බාගත කරයි.

## 2. Common Maven Lifecycle Commands
- `mvn clean`: කලින් build කළ `target/` folder එක මකා පිරිසිදු කරයි.
- `mvn compile`: Java source code compile කරයි.
- `mvn test`: JUnit 5 unit tests සියල්ල ධාවනය කරයි.
- `mvn package`: Tests සමත් වූ පසු deploy කළ හැකි `.jar` ගොනුවක් සාදයි.

## 3. Maven Wrapper (`mvnw` / `mvnw.cmd`)
කණ්ඩායමේ සෑම සාමාජිකයෙකුටම (PS/2022/152, 219, 046) සහ GitHub Actions CI/CD වලට එකම Maven සංස්කරණයෙන් project එක build කිරීමට Maven Wrapper භාවිතා කරයි.
