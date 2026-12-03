# 01 — Safe Workspace Migration Explained (ආරක්ෂිත workspace migration)

## මෙය මොකක්ද?
Project එක **OneDrive** folder එකක තිබුණා. OneDrive files "sync" කරන නිසා `mvn clean` වගේ command එකකදී file lock වෙලා `BUG-008` error එක ආවා. ඒ නිසා project එක `C:\Projects\DocuMind` වෙත **copy** කළා (Stage A). පරණ folder එක **මකලා නෑ** — ඒක recovery copy එකක් ලෙස තියෙනවා.

## ඇයි copy කළේ, move කළේ නැත්තේ?
- Copy කරොත් original එක ආරක්ෂිතයි; copy එකේ වැරදුණොත් ආපහු යන්න පුළුවන්.
- Move කරොත් මැදදී fail වුණොත් දෙකම අවුල් වෙන්න පුළුවන්.

## Verify කළ ආකාරය (historical, reported)
1. `robocopy` (exit code `1` = files copy වුණා, errors නෑ).
2. SHA-256 checksum 44 files — වෙනස්කම් 0.
3. `git fsck --full` — Git එක හොඳයි.
4. `clean verify` සහ tests 32/32.

> **වැදගත්:** මේ පියවර වල **raw logs** අපිට දැන් නෑ, ඒ නිසා ඒවා `HISTORICAL_REPORTED` ලෙස පමණයි. දැන් අපි නැවත verify කළේ: Git state, `fsck`, clean build, runtime (T-003B reports 04, 06, 07).

## පරිස්සම් වෙන්න
- එකම project එක folder දෙකකම develop කරන්න එපා (දෙකම diverge වෙනවා).
- පරණ folder එකට changes sync කරන්න එපා.
- "BUG-008 repair වුණා" කියන්න එපා — **mitigated by migration** පමණයි.

## Practice
`Get-Location` සහ `git rev-parse --show-toplevel` run කරලා ඔබ ඉන්නේ `C:\Projects\DocuMind` ද කියා බලන්න.
