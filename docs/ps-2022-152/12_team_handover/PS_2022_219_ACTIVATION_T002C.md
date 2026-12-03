# MEMBER ACTIVATION GUIDE — PS/2022/219 (T-002C)

- **Student**: `PS/2022/219` | **Target Branch**: `PS-2022-219`
- **Prerequisite**: Wait until `PS-2022-152` → `develop` Pull Request is merged on GitHub.

## 1. Branch Synchronization Commands
```bash
git fetch origin
git checkout -b PS-2022-219 origin/develop
git push -u origin PS-2022-219
```

## 2. Immediate Parallel Work (Use [08_PS_2022_219_HANDOVER_PROMPT.md](file:///c:/Users/banda/OneDrive/Desktop/Documind%20workflow/Document-Inteligense-and-workflow-automation/docs/ps-2022-152/00_project_control/T-002A/08_PS_2022_219_HANDOVER_PROMPT.md))
1. Create `.github/workflows/ci.yml` running `cd backend && ./mvnw clean verify` + dependency scanning.
2. Integrate live `GET /api/v1/health` and `apiClient.js` with `ApiErrorResponse` handling.
3. Build non-ATS mock fixtures and Trilingual UI / Studio `OcrBoundingBox` overlay prep.
