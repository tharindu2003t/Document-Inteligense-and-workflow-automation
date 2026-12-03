# 08 — WORKFLOW AND APPROVAL MODEL REPORT (`T-003A`)

- **Sources**: `DocumentEntity.ApprovalState`, `DocumentEntity.ApprovalStepRecord`, `WorkflowLogEntity.java`, `ApprovalTier.java`, `ApprovalDecision.java`, `WorkflowStatus.java`

## 1. Embedded Sequential Approval State (`DocumentEntity.ApprovalState`)
- `tier` (`ApprovalTier`: `TIER_0_AUTO_REJECT` .. `TIER_4_EXECUTIVE_BOARD`).
- `totalAmount` (`BigDecimal`, `@DecimalMin("0.00")`, `@Digits(integer=15, fraction=2)` in `T-003A-FIX`).
- `stages` (`@Size(max=5)` of `@NotBlank @Size(max=80)`), `currentStageIndex` (`@Min(0)` + `@AssertTrue isCurrentStageIndexWithinBounds()`).
- `decisions` (`@Size(max=5)` of `@NotNull @Valid ApprovalStepRecord`).

## 2. Cross-Department Workflow Log (`WorkflowLogEntity`)
- Collection `workflow_logs`, linked by `documentId` + `documentCode` to avoid unbounded arrays inside `documents`.
- Bounded `steps` (`@NotEmpty`, `@Size(max=10)` of `@NotNull @Valid WorkflowStep`).
- `T-003A-FIX` added `@Version Long version` and `isTemporalOrderValid()`.
