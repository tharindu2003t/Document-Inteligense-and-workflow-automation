# 08 — TEST ACCEPTANCE PLAN

**Status**: PLANNED (Audit-Only Phase — 0 tests executed).  
All tests below are mandatory acceptance criteria for `PS/2022/152` implementation phases.

## 1. OCR Confidence & Gatekeeper Boundary Tests
| Test ID | Input Condition | Expected Result |
|---|---|---|
| AT-OCR-01 | OCR confidence `29.9%` (`< 30%`) | Tier 0 Gatekeeper triggers `AUTO_REJECTED` |
| AT-OCR-02 | OCR confidence `30.0%` (`== 30%`) | Passes Tier 0; routed to Tier 1 (`EXTRACTED`, `< 90%`) for Dual-Pane Studio review |
| AT-OCR-03 | OCR confidence `89.9%` (`< 90%`) | Routed to Tier 1 (`DEPT_REVIEWER`) |
| AT-OCR-04 | OCR confidence `90.0%` (`== 90%`) | Bypasses Tier 1 manual OCR review; proceeds to amount/ATS routing |
| AT-OCR-05 | Valid Sinhala (`sin`) & Tamil (`tam`) PDF/PNG | `detectedLanguage` = `SI` / `TA`, UTF-8 text preserved |

## 2. Document Classification & Gatekeeper Tests
| Test ID | Input Condition | Expected Result |
|---|---|---|
| AT-CLS-01 | Valid Invoice / CV keywords | Assigned valid department (`FINANCE`, `HR`, etc.) |
| AT-CLS-02 | Out-of-scope / `UNCLASSIFIED` document | Tier 0 Gatekeeper sets status `AUTO_REJECTED` |

## 3. SHA-256 Deduplication Tests
| Test ID | Input Condition | Expected Result |
|---|---|---|
| AT-DUP-01 | First upload of unique file | `201 Created`, 64-char `fileHash` persisted |
| AT-DUP-02 | Sequential re-upload of identical bytes | `409 Conflict`, no duplicate record in `documents` |
| AT-DUP-03 | Two concurrent identical uploads | Exactly one `201 Created`, one `409 Conflict` |

## 4. HR ATS Weighted Scoring Tests (`50% Skills + 30% Exp + 20% Edu`)
| Test ID | Input Condition | Expected Result |
|---|---|---|
| AT-ATS-01 | Weighted score `69.9%` (`< 70%`) | Status = `ATS_REJECTED` |
| AT-ATS-02 | Weighted score `70.0%` (`== 70%`) | Status = `HR_SHORTLISTED` |
| AT-ATS-03 | Weighted score `85.0%` (`> 70%`) | Status = `HR_SHORTLISTED` |
| AT-ATS-04 | Weight verification: 100% skills only (0% exp, 0% edu) | Score = `50.0%` (`ATS_REJECTED`) |
| AT-ATS-05 | Weight verification: 100% skills + 100% exp + 0% edu | Score = `80.0%` (`HR_SHORTLISTED`) |

## 5. Invoice SpEL Multi-Tier Approval Tests
| Test ID | Invoice Total (LKR) | Expected Tier & Approver Chain |
|---|---|---|
| AT-INV-01 | `49,999.99` (`< 50,000`) | Tier 2: `DEPT_MANAGER` (1-level) |
| AT-INV-02 | `50,000.00` (`== 50,000`) | Tier 2: `DEPT_MANAGER` (1-level) |
| AT-INV-03 | `50,000.01` (`> 50,000`) | Tier 3: `DEPT_MANAGER` → `FINANCE_HEAD` (2-level) |
| AT-INV-04 | `500,000.00` (`== 500,000`) | Tier 3: `DEPT_MANAGER` → `FINANCE_HEAD` (2-level) |
| AT-INV-05 | `500,000.01` (`> 500,000`) | Tier 4: `DEPT_MANAGER` → `FINANCE_HEAD` → `DIRECTOR` (3-level) |

## 6. Workflow, Concurrency & Transaction Rollback Tests
| Test ID | Scenario | Expected Result |
|---|---|---|
| AT-WF-01 | Valid sequential Tier 3 approval (`DEPT_MANAGER` then `FINANCE_HEAD`) | Stage advances `0 → 1 → Approved`, `workflow_logs` updated atomically |
| AT-WF-02 | Out-of-order approval (`FINANCE_HEAD` approves before `DEPT_MANAGER`) | `409 Conflict` / `403 Forbidden`, stage unchanged |
| AT-WF-03 | Unauthorized approver (HR user approves Finance invoice) | `403 Forbidden` |
| AT-WF-04 | Invalid transition (approving an `AUTO_REJECTED` document) | `400 Bad Request` / `409 Conflict` |
| AT-WF-05 | Simulated DB failure mid-`@Transactional` bulk upload or approval | Full rollback; partial documents/logs not persisted |
| AT-WF-06 | Concurrent approval requests on same document stage | Optimistic lock (`@Version`) allows 1st, rejects 2nd (`409 Conflict`) |
