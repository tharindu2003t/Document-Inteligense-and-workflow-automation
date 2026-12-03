# 02 — Source Workspace Inventory Report

## 1. Workspaces
| Role | Path | Status |
|---|---|---|
| Authoritative active | `C:\Projects\DocuMind` | `CURRENTLY_REVERIFIED` (git toplevel, branch `PS-2022-152`, HEAD `d54e217`) |
| Retained recovery copy | `C:\Users\banda\OneDrive\Desktop\Documind workflow\Document-Inteligense-and-workflow-automation` | Not modified, not deleted, not synchronised. Existence confirmed by `Test-Path` = True. Contents **`NOT_VERIFIED`** in this task (sandbox denied further read access; no bypass used for it). |

## 2. Current inventory at task start (`CURRENTLY_REVERIFIED`)
- 335 tracked files (`evidence/current_tracked_files_sha256_manifest.txt`, SHA-256, generated after Stage B changes; tracked files were not modified, so it equals the checkpoint content).
- Backend: 38 `*.java` files under `backend/src` (32 main, 6 test), 4 YAML profiles (`application.yml`, `-dev`, `-example`, `-test`), `pom.xml`, Maven Wrapper (`wrapperVersion=3.3.4`).
- Root: `.gitignore`, `README.md`, `DocuMind_UI_Mockup_V4.html`, bilingual proposal PDF.
- Docs: `docs/ps-2022-152/{00_project_control,01_project_audit,02_backend_foundation,03_database,12_team_handover}`.
- Existing tests at start: 6 classes, 32 tests.

## 3. Source materials inspected
| Material | Inspected? |
|---|---|
| Four entities, embedded models, enums, `DocumentFilterCriteria`, DTO package listing, `application*.yml`, `pom.xml`, wrapper properties, existing test `MongoMappingVerificationTest`, `SecurityConfig` header | Yes (source read directly) |
| Master registers (tracker, bug, decision, handover) | Yes |
| Proposal PDF | Present, **not re-read** (binary; requirements taken from prompt + registers) |
| V4 mockup HTML | Present in root; used only as traceability reference in report 14/22; **not modified** |
| Prior T-002/T-003* reports | Listed, only registers and `T-003A-CLOSE/evidence` consulted |
| Risk register | No separate risk register file exists (`NOT_VERIFIED`/absent) — risks recorded in report 22 and bug register |

## 4. Missing materials and impact
- No standalone risk register → risks added to report 22 only.
- Previous Antigravity conversation logs → unavailable; Stage A raw evidence absent (see 03/05).
