# 05 — DATABASE ARCHITECTURE REVIEW (T-003-PRE)

- **Task ID**: `T-003-PRE` | **Owner**: `PS/2022/152` | **Status**: `PLANNED`

## 1. Collection Evaluation (Derived from Actual Requirements)
1. **Keep 4 Core Collections**:
   - `users`: Auth, roles, department membership (`staffId`, `email`, `passwordHash`, `department`, `roles`).
   - `documents`: Document metadata, SHA-256 `fileHash`, storage reference, trilingual OCR output/corrections, Gatekeeper/routing/approval state (`@Version`).
   - `workflow_logs`: Cross-department handoffs and multi-step workflow execution history (referenced by `documentId` to avoid unbounded arrays inside `documents`).
   - `audit_logs`: Append-oriented audit trail (referenced by `targetId`/`actorId` to avoid unbounded document growth).
2. **Exclude**: `job_roles` (`PROPOSED_SCOPE_REMOVAL` per `T-002A`).
3. **Additional Candidate Collections Evaluated & Rejected/Embedded**:
   - `departments` & `roles`: Fixed finite enums (`Department`, `UserRole`) in Java; separate collections add unnecessary joins/queries.
   - `document_categories`, `routing_rules`, `approval_rules`, `workflow_definitions`: Better represented as typed application configuration / SpEL rule definitions (read-only `SimpleEvaluationContext`) rather than mutable DB collections that could introduce unsafe expression injection risks.
   - `ocr_results` & `ingestion_metadata`: Embed bounded `OcrData` & `IngestionMetadata` sub-documents inside `documents` (1:1 with document, bounded size).
