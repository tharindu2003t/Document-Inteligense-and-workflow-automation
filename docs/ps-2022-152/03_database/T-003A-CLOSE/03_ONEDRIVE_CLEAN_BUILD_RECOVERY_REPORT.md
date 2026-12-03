# 03 — ONEDRIVE CLEAN BUILD RECOVERY REPORT (`T-003A-CLOSE`)

- **Root Cause (`BUG-008`)**: Project resides inside `C:\Users\banda\OneDrive\Desktop\...`. Windows OneDrive synchronization holds transient file locks on `backend\target\classes\...`, causing `maven-clean-plugin:3.5.0:clean` to fail (`Failed to delete ...\target\classes\com\documind\enterprise\audit`).
- **Strategy A (Original Workspace)**: `.\mvnw.cmd clean verify` failed on `clean` (exit code `1`); `.\mvnw.cmd verify` succeeded (`32/32`, `BUILD SUCCESS`).
- **Strategy B (Isolated Non-OneDrive Workspace)**: Copied `backend` (excluding `target`/`.git`) to `C:\Users\banda\Projects\DocuMind_Verification\t003a_close_verify\backend`. Verified `EQUIVALENCE_DIFF_COUNT=0` across `43` files via SHA-256. Executed `.\mvnw.cmd clean verify` -> Exit Code `0`, `32/32` tests passed (`16.589 s`).
- **Strategy C (Recommendation)**: `ISOLATED_CLEAN_BUILD_VERIFIED` / `ORIGINAL_WORKSPACE_LOCK_REMAINS`. Recommend owner-approved migration of local working clone to `C:\Projects\Document-Inteligense-and-workflow-automation` (outside OneDrive) while preserving Git history, branch `PS-2022-152`, and uncommitted changes.
