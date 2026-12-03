# 04 — VIVA QUESTIONS AND ANSWERS (T-002C-FINAL)

### Q1: Why did we use `git worktree add --detach` to verify `origin/develop` instead of `git checkout develop`?
**Answer**: Using a detached temporary Git worktree let us compile, run all `11` JUnit 5 tests, and execute live HTTP health checks directly against the merged `origin/develop` snapshot (`f850f3e`) without switching branches or disturbing our working tree on `PS-2022-152`.

### Q2: Why did we refine `.gitignore` from `*.zip` to `/docs.zip` and `docs/**/*.zip`?
**Answer**: A blanket `*.zip` rule could silently ignore legitimate `.zip` test fixtures in `backend/src/test/resources/` during future testing phases. Scoping the ignore rule to `/docs.zip` and `docs/**/*.zip` prevents report archive commits without blocking test data.

### Q3: How are teammates synchronized after Pull Request #1 (`f850f3e`)?
**Answer**: Both `PS/2022/219` and `PS/2022/046` run `git fetch origin` and `git checkout -b PS-2022-xxx origin/develop`, giving them the exact verified `backend/` foundation, Maven Wrapper, and shared contracts to work in parallel while `PS/2022/152` builds Phase 03 MongoDB Atlas persistence.
