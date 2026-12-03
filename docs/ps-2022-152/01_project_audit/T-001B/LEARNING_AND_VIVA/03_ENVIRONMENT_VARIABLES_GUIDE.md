# 03 — ENVIRONMENT VARIABLES GUIDE (සිංහල & English)

## 1. `JAVA_HOME` යනු කුමක්ද?
`JAVA_HOME` යනු Java JDK install කර ඇති ප්‍රධාන folder එකේ path එක පෙන්වන Environment Variable එකයි (උදා: `C:\Users\banda\tools\jdk-21.x.x`). Maven සහ Spring Boot වැනි tools Java සොයාගන්නේ `JAVA_HOME` මඟිනි.

## 2. `PATH` යනු කුමක්ද?
Terminal එකේ ඕනෑම තැනක සිට `java`, `javac`, හෝ `mvn` වැනි විධාන ධාවනය කළ විට Windows විසින් එම `.exe` හෝ `.cmd` ගොනු සොයන folder ලැයිස්තුව `PATH` වේ. ඒ සඳහා `%JAVA_HOME%\bin` සහ `<MAVEN_HOME>\bin` `PATH` එකට එකතු කරයි.

## 3. Process vs User vs Machine Scope (Windows)
- **Process Scope**: දැනට විවෘත කර ඇති terminal එකට පමණක් බලපායි (වසා දැමූ පසු නැති වේ).
- **User Scope**: වත්මන් Windows පරිශීලකයාට (User account) පමණක් ස්ථිරව බලපායි; Administrator අවසර අවශ්‍ය නොවේ.
- **Machine Scope**: මුළු පරිගණකයේම සියලු users ලට බලපායි (Administrator අවසර අවශ්‍ය වේ). User Scope මඟින් Machine Scope අගයන් (උදා: JDK 24) ආරක්ෂිතව override කළ හැක.
