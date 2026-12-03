# 04 — VIVA QUESTIONS AND ANSWERS (T-002B)

### Q1: Why couldn't `PS/2022/219` and `PS/2022/046` immediately pull `backend/` from `develop` during T-002B?
**Answer**: Our Git audit revealed that `PS-2022-152` was 3 commits ahead of `develop` (`be5a2c5`), and `origin/develop` had not yet received the Pull Request merge. Documenting this gap prevented teammates from branching off an empty `develop`.

### Q2: Why did we exclude `.zip` archives from the proposed commit?
**Answer**: Committing binary `.zip` archives bloats Git history and violates repository hygiene. Keeping only source code, Maven Wrapper scripts, and Markdown documentation keeps PRs clean and reviewable.

### Q3: What did our Spring Boot lifecycle audit discover?
**Answer**: Spring Boot `3.3.11` (and `3.3.x`–`3.5.x`) have reached OSS End-of-Life as of late 2026; `4.0.x` and `4.1.x` are currently OSS-supported with Java 21. We documented this transparently without silently overriding the proposal's version.
