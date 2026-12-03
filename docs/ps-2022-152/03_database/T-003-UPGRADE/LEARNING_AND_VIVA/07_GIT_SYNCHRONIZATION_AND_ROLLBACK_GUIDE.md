# 07 — GIT SYNCHRONIZATION AND ROLLBACK GUIDE (සිංහල & English)

- **Sync (`f40ac1e`)**: `git fetch origin` + `git merge origin/develop` මඟින් `develop` හි ඇති PR #1 (`f850f3e`) `PS-2022-152` වෙත ගෙන එන ලදී.
- **Rollback**: Migration එක අසාර්ථක වුවහොත් `git reset --hard` වෙනුවට `git revert <commit-sha>` භාවිතා කර ආරක්ෂිතව `3.3.11` වෙත ආපසු යා හැක.
