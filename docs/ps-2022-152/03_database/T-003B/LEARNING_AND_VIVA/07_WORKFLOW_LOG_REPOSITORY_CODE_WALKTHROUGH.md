# 07 — Workflow Log Repository Code Walkthrough

**Source:** [WorkflowLogRepository.java](file:///C:/Projects/DocuMind/backend/src/main/java/com/documind/enterprise/repository/WorkflowLogRepository.java) (L22–L44)

## 1. ඇයි?
Department එකකින් තවත් එකකට document handoff වන විට log (`workflow_logs`) සොයන්න. Workflow **run** කරන්නේ නෑ (T-009).

## 2. Declaration
`extends Repository<WorkflowLogEntity, String>`; imports `Department`, `WorkflowStatus`, `Slice`, `Pageable`, `Instant`.

## 3. Methods
| L | Method | Returns | Index |
|---|---|---|---|
| 27 | `findByWfCode` | Optional | unique `wfCode` |
| 29 | `existsByWfCode` | boolean | |
| 32 | `findByDocumentId(String, Pageable)` | `Slice` | `idx_wf_doc_updated` |
| 35 | `findByStatus(WorkflowStatus, Pageable)` | `Slice` | `idx_wf_status_updated` |
| 38 | `findByToDepartmentAndStatus` | `Slice` | නව index යෝජනා |
| 42 | `findByStatus…UpdatedAt range` | `Slice` | `idx_wf_status_updated` |

## 4. Slice vs Page
`Slice` → total count query නෑ → ලොග් වැඩි වුණත් වේගවත්. UI එකට "Next" button පමණයි ඕනේ නම් Slice ඇති.

## 5. Document එකකට workflow කිහිපයක්
`findByDocumentId` list එකක් (Slice) දෙයි — **එක් document = එක් workflow** කියා උපකල්පනය නොකරයි. Fixtures වල `DOC-SYN-0003` ට logs දෙකක් ඇත.

## 6. `documentId` යනු?
Document එකේ **internal `id`** (document code නොවේ). Fixture: `doc-doc-syn-0003`.

## 7. Mistakes / Debug / Future
Mistake: `documentCode` එක `documentId` ලෙස යැවීම. Debug: `SyntheticFixtures.workflowLogs()` බලන්න. Future: workflow engine (T-009) `save` භාවිතා කරයි; V4 Workflow history (document detail). Live verification නැත.
