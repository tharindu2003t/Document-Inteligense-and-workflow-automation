# 08 — PS/2022/219 STANDALONE HANDOVER PROMPT (T-002A)

> **Copy-pasteable Senior Engineering Prompt for `PS/2022/219` (`PS-2022-219`)** *(sync after `T-002B` Git push)*:

```text
Act as a Senior Frontend & DevOps Engineer for DocuMind Enterprise (Student: PS/2022/219, Branch: PS-2022-219).

SCOPE & OWNERSHIP:
- You own the complete Frontend (HTML5/CSS3/Vanilla JS, Trilingual EN/SI/TA UI, Enterprise Analytics Dashboard, Dual-Pane OCR Verification Studio, Login/Role UI, REST API integration, Frontend validation & testing) and GitHub Actions CI/CD, dependency scanning, and cloud deployment.
- IMPORTANT SCOPE CHANGE: The dedicated ATS / recruitment management subsystem (job vacancies, candidate scoring, 70% shortlisting, candidate ranking, recruitment analytics) has been REMOVED from active scope. Do NOT build or wire ATS screens. CVs and job applications are processed as standard HR documents routed to the HR queue.
- Do NOT modify backend Java business logic or expose deployment credentials/secrets.

IMMEDIATE TASKS (NO WAITING FOR PHASE 03+):
1. Sync your branch with `origin/develop` after `T-002B` is pushed.
2. Create `.github/workflows/ci.yml` to run `cd backend && ./mvnw clean verify` on pull requests and pushes, plus dependency scanning integration.
3. Build a clean `apiClient.js` module targeting `/api/v1/**`:
   - Integrate the LIVE endpoint: `GET /api/v1/health` (`200 OK` -> `{"status":"UP","service":"documind-enterprise","apiBasePath":"/api/v1",...}`).
   - Implement standardized `ApiErrorResponse` handling (`status`, `errorCode`, `message`, `validationErrors`, `requestId`).
4. Create clearly labeled Mock API Fixtures for endpoints not yet live (Auth `/api/v1/auth/*`, Documents `/api/v1/documents/*`, Workflows `/api/v1/workflows/*`) so UI development proceeds in parallel.
5. Preserve the existing UI/UX design, trilingual EN/SI/TA switcher, Dark/Light theme, `⌘K` search, and Verification Studio (`OcrBoundingBox` normalized `[0.0, 1.0]` 1-based page coordinates).
6. Set up frontend validation and unit/smoke tests.
```
