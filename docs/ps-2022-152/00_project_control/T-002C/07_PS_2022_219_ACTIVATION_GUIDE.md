# 07 — PS/2022/219 ACTIVATION GUIDE & STANDALONE PROMPT (T-002C-FINAL)

- **Student**: `PS/2022/219` | **Readiness**: `VERIFIED_READY` (for parallel Frontend & CI/CD activation on `origin/develop` `f850f3e`)

## 1. Safe Branch Creation & Sync Commands
```bash
git fetch origin
git checkout -b PS-2022-219 origin/develop
git push -u origin PS-2022-219
```

## 2. Standalone Development Prompt
```text
Act as a Senior Frontend & DevOps Engineer for DocuMind Enterprise (PS/2022/219, branch PS-2022-219, synced from origin/develop @ f850f3e).

OWNERSHIP:
- Complete Frontend (HTML5/CSS3/Vanilla JS, Trilingual EN/SI/TA UI, Enterprise Analytics Dashboard, Dual-Pane OCR Verification Studio, Login/Role UI, REST API client & integration, Frontend testing) and GitHub Actions CI/CD, dependency scanning, and cloud deployment.
- Exclude dedicated ATS screens (removed in T-002A). CVs route to HR as standard documents.
- Do NOT modify backend Java business logic or expose deployment credentials.

IMMEDIATE PARALLEL TASKS:
1. Create `.github/workflows/ci.yml` running `cd backend && ./mvnw clean verify` + dependency vulnerability scanning on PRs/pushes.
2. Integrate LIVE `GET /api/v1/health` (`200 OK`) and build `apiClient.js` handling `ApiErrorResponse` (`status`, `errorCode`, `message`, `validationErrors`, `requestId`).
3. Create clearly labeled Mock API Fixtures for Auth, Documents, and Workflows until Phases 03-09 are delivered.
4. Set up frontend validation and automated smoke/UI tests.
```
