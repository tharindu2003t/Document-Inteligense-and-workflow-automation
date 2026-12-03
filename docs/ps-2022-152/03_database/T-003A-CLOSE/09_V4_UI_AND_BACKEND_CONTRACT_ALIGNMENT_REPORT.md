# 09 — V4 UI AND BACKEND CONTRACT ALIGNMENT REPORT (`T-003A-CLOSE`)

- **Reconciled**:
  - Single-role users (`EDL-011`) now match V4 UI's 1-role-per-user model.
  - `20 MiB` (`20,971,520` bytes) individual file limit (`EDL-012`) now matches V4 UI's `20 MB` upload label.
  - Manual triage (`EDL-003`) maps V4's `"Needs Routing"` / `"UNASSIGNED"` queue to `DocumentStatus.NEEDS_ROUTING` + `Department.UNCLASSIFIED`.
- **Frontend Handover Note for `PS/2022/219` (Deferred per `EDL-009`)**:
  - Update `/api/v2/ingest/webhook` label (`BUG-003`) to `/api/v1/ingest/webhook`.
  - Map `"UNASSIGNED"` UI label to backend `UNCLASSIFIED` + `NEEDS_ROUTING`.
  - Expect HTTP `409 Conflict` for duplicate SHA-256 uploads (`PS/2022/046`) and optimistic locking conflicts (`@Version`).
  - Do not copy V4's client-side permission checks or sample OCR values into production.
