# 17 — Synthetic Test Fixture Report

Source: [SyntheticFixtures.java](file:///C:/Projects/DocuMind/backend/src/test/java/com/documind/enterprise/fixture/SyntheticFixtures.java) (test tree only; no startup seeder, no production seed data). Validation: `SyntheticFixtureValidationTest` (6 tests) runs Jakarta validation on every fixture.

## Determinism
`BASE = 2026-01-15T09:00:00Z`; all timestamps are offsets of `BASE`. File hash = SHA-256 of the synthetic text `"synthetic-content:" + documentCode` (reproducible; corresponds to no real file). `storageRef` = `2026/01/<8hex>-0000-4000-8000-<12hex>.pdf` (satisfies the entity pattern). No files are created on disk.

## Inventory
| Group | Count | Details |
|---|---|---|
| Users | 9 | `SYN-HR-001/002, SYN-FIN-001/002, SYN-PRC-001, SYN-LEG-001 (disabled), SYN-OPS-001, SYN-IT-001, SYN-DIR-001`; all 7 `UserRole`s, 7 departments; one role each; `@example.com`; password hash is the placeholder `SYNTHETIC-NOT-A-REAL-HASH-0000`; **no default administrator account** |
| Documents | 14 | HR CV (VERIFIED), job application (PENDING_VERIFICATION, SI), finance invoice (PENDING_APPROVAL with TIER_2 approval state), procurement PO (APPROVED, TA), legal agreement (IN_REVIEW), operations waybill (RECEIVED), IT service renewal (EXTRACTED), newly received (INGESTED), awaiting OCR (RECEIVED, UNCLASSIFIED), awaiting verification (PENDING_VERIFICATION + unverified OCR), awaiting manual triage (NEEDS_ROUTING, classificationConfidence 41, triageReason), processing-failed, rejected (AUTO_REJECTED), verified invoice |
| OCR | per document | English, Sinhala, Tamil and mixed-Unicode fields; original vs corrected value (`correctedField()`); bounding boxes (page 1–2); field confidence 0–100 vs separate document `ocrConfidence` and `classificationConfidence`; `fieldsVerified` true/false |
| Workflow logs | 3 | ACTIVE_HANDOFF, COMPLETED, CANCELLED; two logs share one document |
| Audit logs | 4 | SUCCESS / SUCCESS / DENIED / FAILURE; safe metadata only (`channel`, `note`) |

No deprecated ATS statuses are used. No real names, CVs, credentials, tokens, private paths. "Mixed" fixture field shows the unverified state with `verifiedValue = null`.

## Limits
Fixtures prove validity and are inputs for future live repository tests (T-003C); this task executes no database query with them. Sinhala/Tamil strings are sample phrases, not linguistically reviewed OCR output.
