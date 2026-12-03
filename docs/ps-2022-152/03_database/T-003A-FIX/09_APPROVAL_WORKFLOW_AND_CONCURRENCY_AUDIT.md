# 09 — APPROVAL WORKFLOW AND CONCURRENCY AUDIT (`T-003A-FIX`)

- **ApprovalState Hardening**: `totalAmount` (`BigDecimal`, `@DecimalMin("0.00")`, `@Digits(integer=15, fraction=2)`), `stages` (`List<@NotBlank @Size(max=80) String>`, max 5), `isCurrentStageIndexWithinBounds()`, `ApprovalStepRecord.comment` (`<= 500`).
- **WorkflowLogEntity Hardening**: Added `@Version Long version`, `@Size` bounds on codes/titles/steps, and `isTemporalOrderValid()`.
- **Optimistic Locking Correction**: `@Version` detects conflicting updates during acknowledged Spring Data MongoDB writes (`OptimisticLockingFailureException`), **not** all business concurrency races. Full concurrency safety requires application-level conflict handling (HTTP `409`), business invariants, and MongoDB transactions (`T-003D`).
