# 02 — DOMAIN SCHEMA SPECIFICATION (T-003A)

- **Collections (`4` Approved per `EDL-010`)**:
  1. `users` (`UserEntity`): Unique `staffId` & `email`, BCrypt `passwordHash`, `Department`, `Set<UserRole>`.
  2. `documents` (`DocumentEntity`): Unique `documentCode` & 64-hex SHA-256 `fileHash`, UUID `storageRef`, `@Version`, `@CompoundIndex(idx_docs_dept_status_created)`, bounded `OcrData` (original vs verified values + `OcrBoundingBox`) & bounded `ApprovalState`.
  3. `workflow_logs` (`WorkflowLogEntity`): Unique `wfCode`, indexed `documentId`, bounded `List<WorkflowStep>`, `@CompoundIndex(idx_wf_doc_updated, idx_wf_status_updated)`.
  4. `audit_logs` (`AuditLogEntity`): Unique `eventId`, indexed `timestamp`, `@CompoundIndex(idx_audit_target_ts, idx_audit_actor_ts)`, `safeMetadata` (no secrets/passwords/raw PII).
