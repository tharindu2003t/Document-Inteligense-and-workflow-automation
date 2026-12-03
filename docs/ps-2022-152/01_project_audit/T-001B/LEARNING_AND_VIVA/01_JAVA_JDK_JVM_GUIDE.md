# 01 — JAVA, JDK, AND JVM GUIDE (සිංහල & English)

## 1. JVM vs JRE vs JDK (සරල සිංහල පැහැදිලි කිරීම)
- **JVM (Java Virtual Machine)**: Java කේතය (Bytecode `.class`) ධාවනය කරන අතථ්‍ය යන්ත්‍රයයි. Windows, Linux, macOS ඕනෑම පද්ධතියක එකම Java වැඩසටහන ක්‍රියාත්මක වීමට ("Write Once, Run Anywhere") උදව් වන්නේ JVM එකයි.
- **JRE (Java Runtime Environment)**: JVM + සාමාන්‍ය Java libraries. වැඩසටහනක් **run** කිරීමට පමණක් ප්‍රමාණවත් වේ.
- **JDK (Java Development Kit)**: JRE + `javac` (Compiler) + Developer tools. Java කේත **ලිවීමට සහ compile කිරීමට** අනිවාර්යයෙන්ම JDK අවශ්‍ය වේ.

## 2. Why DocuMind Enterprise Uses Java 21 LTS
- **LTS (Long-Term Support)**: Java 21 යනු දිගුකාලීන සහාය ඇති ස්ථාවර සංස්කරණයකි.
- **Spring Boot 3.3 Compatibility**: අපගේ Proposal එකේ සඳහන් Spring Boot 3.3, Lombok, සහ Tess4J සඳහා Java 21 ඉතා සුදුසුය (Java 24 වැනි අලුත් සංස්කරණ සමඟ සමහර libraries ගැටලු ඇති කළ හැක).

## 3. `java` vs `javac`
- `javac`: `.java` source code එක `.class` bytecode බවට compile කරයි.
- `java`: එම `.class` bytecode එක JVM මත run කරයි.
