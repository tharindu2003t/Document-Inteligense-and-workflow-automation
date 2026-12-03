# MEMBER ACTIVATION GUIDE — PS/2022/046 (T-002C)

- **Student**: `PS/2022/046` | **Target Branch**: `PS-2022-046`
- **Prerequisite**: Wait until `PS-2022-152` → `develop` Pull Request is merged on GitHub.

## 1. Branch Synchronization Commands
```bash
git fetch origin
git checkout -b PS-2022-046 origin/develop
git push -u origin PS-2022-046
```

## 2. Immediate Parallel Work (Use [09_PS_2022_046_HANDOVER_PROMPT.md](file:///c:/Users/banda/OneDrive/Desktop/Documind%20workflow/Document-Inteligense-and-workflow-automation/docs/ps-2022-152/00_project_control/T-002A/09_PS_2022_046_HANDOVER_PROMPT.md))
1. Implement pure SHA-256 hashing utility + JUnit 5 unit tests.
2. Implement disabled-by-default `SharedFolderWatcher` and `ImapEmailWatcher` skeletons invoking `DocumentIngestionService`.
3. Implement `@Audited` `AuditAspect` skeleton (in-memory/log sink until Phase 03 `AuditLogRepository`), document classification rules (incl. CV/job application → `HR`), and QA/Postman fixtures.
4. Do NOT create `@Document` entities or `MongoRepository` interfaces (owned exclusively by `PS/2022/152`).
