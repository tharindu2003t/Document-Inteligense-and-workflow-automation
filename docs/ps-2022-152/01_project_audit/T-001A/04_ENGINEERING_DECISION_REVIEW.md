# 04 — ENGINEERING DECISION REVIEW (T-001A)

All decisions below remain `PENDING_HUMAN_APPROVAL` until explicitly authorized by the project owner / academic supervisor.

| ID | Topic | Recommendation | Rationale & Risk | Status |
|---|---|---|---|---|
| **EDL-001** | Java Version Target | Target **Java 21** in `pom.xml`, local User `JAVA_HOME`, and GitHub Actions CI. | Proposal Page 1 mandates Java 21 + Spring Boot 3.3. Existing Machine `JAVA_HOME` (JDK 24) risks Lombok/ByteBuddy incompatibility; keep JDK 24 intact and install Temurin JDK 21. | PENDING_HUMAN_APPROVAL |
| **EDL-002** | REST API Versioning | Standardize all backend endpoints on **`/api/v1/**`**. | Proposal Pages 3–4 define `/api/v1/auth/...`, `/api/v1/documents/...`, `/api/v1/hr/jobs`. Frontend line 2274 static label `POST /api/v2/ingest/webhook` should be aligned to `/api/v1/ingest/webhook` by `PS/2022/219`. | PENDING_HUMAN_APPROVAL |
| **EDL-003** | `UNCLASSIFIED` vs `UNASSIGNED` | Preserve proposal's **Tier 0 `#doc.dept == 'UNCLASSIFIED'` → `AUTO_REJECTED`** rule. Do NOT silently add an exception for frontend's `UNASSIGNED` mock (`DOC-9001`). | Proposal Page 3 explicitly specifies Tier 0 auto-rejects `UNCLASSIFIED` documents. If an Admin Triage queue (`UNASSIGNED` for `30%–89.9%` confidence) is desired, human approval is required to define that distinction explicitly. | PENDING_HUMAN_APPROVAL |
| **EDL-004** | SpEL Security Sandbox | Use **`SimpleEvaluationContext.forReadOnlyDataBinding()`** with fixed application-controlled SpEL expressions. | Prevents SpEL injection / RCE. Never evaluate user-supplied strings as SpEL. | PENDING_HUMAN_APPROVAL |
| **EDL-005** | OCR Bounding Boxes | Return normalized **`OcrBoundingBox`** (`page` 1-based, `x`, `y`, `width`, `height` in `[0.0, 1.0]` top-left origin) per extracted field. | Supports multi-page PDFs and resolution-independent highlighting in `PS/2022/219`'s Dual-Pane Verification Studio. | PENDING_HUMAN_APPROVAL |
