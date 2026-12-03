# 08 — DEPENDENCY SECURITY GUIDE (සිංහල & English)

Vulnerability scanner එකක් (`trivy`, `grype`, `dependency-check`) නොමැති විට "zero vulnerabilities" යැයි ප්‍රකාශ කළ නොහැක (`VULNERABILITY_SCAN_NOT_VERIFIED`). එබැවින් CI/CD හිදී ස්වයංක්‍රීය CVE scan එකක් සක්‍රීය කිරීම අත්‍යවශ්‍ය වේ.
