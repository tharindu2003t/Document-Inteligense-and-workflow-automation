# 12 — DATABASE BACKUP AND RECOVERY PLAN (T-003-PRE)

- **Atlas M0 Limitation**: Automated managed Cloud Backups are unavailable on M0 free tier.
- **Manual Backup Procedure**:
  - Use `mongodump --uri="$env:MONGODB_URI" --out="backups/$(Get-Date -Format yyyyMMdd_HHmm)"` for MongoDB collections (`users`, `documents`, `workflow_logs`, `audit_logs`) + archive `DOCUMIND_STORAGE_DIR` alongside metadata.
- **Frequency & Retention**: Before/after major demo milestones and schema migrations; keep encrypted/local outside Git (`.gitignore` excludes `backups/`).
- **Restore & Validation**: `mongorestore --uri="$env:MONGODB_URI" --drop <backup_dir>` tested exclusively with synthetic data in Phase 03 (`T-003E`) before claiming backup readiness.
