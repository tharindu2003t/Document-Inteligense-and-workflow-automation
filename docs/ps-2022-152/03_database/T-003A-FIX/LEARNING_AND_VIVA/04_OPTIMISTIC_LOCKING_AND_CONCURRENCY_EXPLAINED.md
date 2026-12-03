# 04 — OPTIMISTIC LOCKING AND CONCURRENCY EXPLAINED

## නිවැරදි පැහැදිලි කිරීම (`@Version`)
- පෙර ලිපියක `@Version` මගින් concurrent approvals සම්පූර්ණයෙන් වළක්වන බව කීවත්, නිවැරදි තාක්ෂණික කරුණ නම්:
  1. `@Version` (`DocumentEntity.version`, `WorkflowLogEntity.version`) යනු **optimistic concurrency detection** mechanism එකකි.
  2. Users දෙදෙනෙක් එකම document එක එකවර approve කිරීමට ගියහොත්, පළමු save එක `version: 1 -> 2` ලෙස සාර්ථක වේ; දෙවැනි save එක `version: 1` expect කරන නිසා Spring Data MongoDB `OptimisticLockingFailureException` throw කරයි.
  3. නමුත් එය සම්පූර්ණ වීමට: acknowledged writes, application-level HTTP `409` conflict handling, business-level state checks (`PENDING_APPROVAL`), සහ multi-document transactions (`T-003D`) අවශ්‍ය වේ.
