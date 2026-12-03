# 06 — BUG FIX REPORT (T-002)

- **Task ID**: `T-002` | **Branch**: `PS-2022-152` | **Student**: `PS/2022/152`

## Defects Discovered & Fixed
1. **Maven Wrapper PowerShell Argument Splitting (`BUG-006`)**:
   - *Symptom*: `mvn -N wrapper:wrapper -Dmaven=3.9.16` in PowerShell split `.9.16` as a lifecycle phase, writing an invalid `distributionUrl`.
   - *Fix*: Re-ran with quoted `"-Dmaven=3.9.16"` and verified `.mvn/wrapper/maven-wrapper.properties` + `.\mvnw.cmd -version`.
2. **Default Generated Security Password (`BUG-007`)**:
   - *Symptom*: Initial test run logged `Using generated security password` from `UserDetailsServiceAutoConfiguration`.
   - *Fix*: Excluded `UserDetailsServiceAutoConfiguration.class` in `DocuMindApplication.java` and re-ran `.\mvnw.cmd clean verify -o` (`11/11` passed, zero generated passwords).

- **Unresolved Defects in Phase 02 Scope**: `0`.
