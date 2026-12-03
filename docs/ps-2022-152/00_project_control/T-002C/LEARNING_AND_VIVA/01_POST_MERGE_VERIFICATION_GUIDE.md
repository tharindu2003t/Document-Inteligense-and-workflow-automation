# 01 — POST-MERGE VERIFICATION GUIDE (සිංහල & English)

Pull Request #1 (`PS-2022-152` → `develop`) merge වූ පසු (`f850f3e`), `origin/develop` branch එකේ සත්‍ය තත්ත්වය පරීක්ෂා කිරීම **Post-Merge Verification** ලෙස හැඳින්වේ.
- `git fetch origin` මඟින් අලුත්ම remote commits ලබා ගනී.
- `git merge-base --is-ancestor f850f3e origin/develop` මඟින් merge commit එක `origin/develop` තුළ ඇති බව තහවුරු කරයි.
- `.\mvnw.cmd clean verify` සහ live HTTP `/api/v1/health` (`200 OK`) මඟින් `develop` branch එක build වන බව සනාථ කරයි.
