# 05 — Source Checksum and Copy Verification Report

## 1. Historical (`HISTORICAL_REPORTED`)
`SHA256_FILES_CHECKED=44`, `SHA256_DIFF_COUNT=0`, `ROBOCOPY_EXIT=1`. An earlier isolated-workspace check in T-003A-CLOSE reported 43/43 identical (`T-003A-CLOSE/evidence/EXECUTION_EVIDENCE_SUMMARY.md`, 1,279 bytes — a *summary*, not a raw manifest; `HISTORICAL_RAW_EVIDENCE_VERIFIED` only as to the existence of that summary).

**Original checksum manifests: not found** (`NOT_VERIFIED`).

## 2. Current verification
| Check | Result |
|---|---|
| SHA-256 manifest of all 335 tracked files in `C:\Projects\DocuMind` | Generated: `evidence/current_tracked_files_sha256_manifest.txt` (`CURRENTLY_REVERIFIED`) — a *self-consistency baseline*, usable for future comparison |
| Tracked files modified by Stage B | 0 for source/config (register edits are listed in report 22; manifest was generated before those edits) |
| Current-vs-original (OneDrive) byte comparison | **`NOT_VERIFIED`** — the first attempt (sandbox access denied → every file reported "missing") was discarded as invalid, not as a real difference; no bypass was used to read the original folder |

## 3. Interpretation
A current source-integrity failure would block implementation; none was observed (clean tree, `fsck` 0, successful build, unchanged tracked files). The historical 44-file equality is accepted as *reported*. If the owner wants independent proof, run the same hash loop with the owner's own permissions on both folders and compare with `evidence/current_tracked_files_sha256_manifest.txt`.
