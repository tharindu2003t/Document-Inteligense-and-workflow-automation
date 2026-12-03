# 16 — ROLLBACK AND RECOVERY PLAN (T-003-UPGRADE)

- **Pre-Migration Checkpoint**: Commit `f40ac1e` (`PS-2022-152` synced with `origin/develop` `f850f3e`, Spring Boot `3.3.11`, `11/11` baseline tests).
- **Safe Rollback Procedure** (never `git reset --hard` or `git push --force`):
  - If committed: `git revert <migration-commit-sha>` and `git push origin PS-2022-152`.
  - Re-verify `.\mvnw.cmd clean verify` returns `11/11` on `3.3.11`.
- **Status**: `READY`
