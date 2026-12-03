# 07 — WORKFLOW AND APPROVAL CODE WALKTHROUGH

- **Locations**: `DocumentEntity.ApprovalState`, `DocumentEntity.ApprovalStepRecord`, `WorkflowLogEntity.java`

## 1. ApprovalState (Embedded inside `DocumentEntity`)
- `tier` (`ApprovalTier`): Tier 0–4 routing level.
- `totalAmount` (`BigDecimal`): Money සඳහා `double`/`float` වෙනුවට `BigDecimal` භාවිතා කරන්නේ floating-point rounding errors (උදා: `0.1 + 0.2 != 0.3`) වළක්වා ගැනීමටයි (`@DecimalMin("0.00")`, `@Digits(integer=15, fraction=2)`).
- `stages` (`<= 5`), `currentStageIndex`, `decisions` (`<= 5`): Sequential stage advancement. `isCurrentStageIndexWithinBounds()` මගින් `currentStageIndex < stages.size()` check කරයි.

## 2. WorkflowLogEntity (`workflow_logs` collection)
- Cross-department handoffs (උදා: `OPERATIONS` -> `FINANCE`) `DocumentEntity` ඇතුළේ unbounded array එකක් ලෙස නොතබා වෙනම `workflow_logs` collection එකේ `documentId` මගින් link කරයි.
- `steps`: `@NotEmpty @Size(max=10)` bounded step list.
- `version` (`@Version Long`): `T-003A-FIX` හිදී එකතු කළ optimistic locking field එක.
