$d = 'C:\Projects\DocuMind\docs\ps-2022-152\00_project_control'
$enc = New-Object System.Text.UTF8Encoding($false)
function AppendRow($file, $row) {
  $p = Join-Path $d $file
  $t = [IO.File]::ReadAllText($p, [Text.Encoding]::UTF8).TrimEnd()
  [IO.File]::WriteAllText($p, $t + "`r`n" + $row + "`r`n", $enc)
}
function Replace($file, $old, $new) {
  $p = Join-Path $d $file
  $t = [IO.File]::ReadAllText($p, [Text.Encoding]::UTF8)
  if (-not $t.Contains($old)) { throw "target not found in $file : $old" }
  [IO.File]::WriteAllText($p, $t.Replace($old, $new), $enc)
}

# Tracker: new row inserted before T-004
Replace 'MASTER_DEVELOPMENT_TRACKER.md' '| T-004 | Phase 04 |' ('| T-003B | Stage 03B | Repository Engineering (4 repositories, pagination/sort safeguards, synthetic fixtures, offline verification) | PS/2022/152 | PARTIAL (implementation + offline verification PASS: 64/64 tests, clean build, runtime; live DB query verification, CVE scan and Maven checksum NOT_VERIFIED; T-003C CONDITIONALLY_READY; awaiting owner review; NOT committed) | `docs/ps-2022-152/03_database/T-003B/` |' + "`r`n" + '| T-004 | Phase 04 |')
Replace 'MASTER_DEVELOPMENT_TRACKER.md' '**Last Updated**: 2026-12-03' ('**Last Updated**: 2026-12-03  ' + "`r`n" + '**Verified active project root (T-003B)**: `C:\Projects\DocuMind` (migrated from OneDrive on owner approval; original OneDrive copy retained, unmodified, not authoritative)')

# Bug register: BUG-008 status update (history preserved)
Replace 'MASTER_BUG_REGISTER.md' 'Permanent move outside OneDrive awaits owner approval. |' 'Permanent move outside OneDrive awaits owner approval. **T-003B update:** workspace migrated to `C:\Projects\DocuMind` (owner-approved, Stage A historical 17/17 PASS reported); `clean verify` SUCCESS twice there (32/32 baseline, 64/64 final) = OPERATIONALLY_MITIGATED_BY_MIGRATION. Original OneDrive lock NOT repaired and NOT re-tested. |'

# Decision log
AppendRow 'ENGINEERING_DECISION_LOG.md' '| EDL-013 | 2026-12-03 | Repository Layer Design (`T-003B`) | Narrow `Repository<T,String>` interfaces (no delete/findAll); `Page` for users/documents, `Slice` for workflow/audit; allowlisted sorting with `id` tie-breaker; `[from,to)` UTC ranges; `findByTargetEntityAndTargetId` replaces bare `findByTargetId`; `findByEmailIgnoreCase` kept (email not normalised); repositories remain inactive while Mongo auto-config exclusions stay | Safe, testable data-access contracts without live DB; defaults 20/100/10000/366 days are DEV DEFAULTS pending owner approval | PROPOSED (pending owner review) |'

# Handover register
AppendRow 'TEAM_HANDOVER_REGISTER.md' '| HO-009 | PS/2022/219 and PS/2022/046 | `PS-2022-219` / `PS-2022-046` | T-003B status check | READY_BUT_DEFERRED_BY_OWNER (unchanged) | 2026-12-03 | Not activated in T-003B. Repository contracts exist locally (uncommitted) but no service/controller/live DB; see `T-003B/23_T_003C_ATLAS_AND_INDEX_READINESS_REPORT.md`. |'

# Prompt history
AppendRow 'PROMPT_HISTORY.md' '| T-003B | 2026-12-03 | Stage 03B - Repository Engineering (FINAL-V2.0 standalone prompt) | Verified workspace `C:\Projects\DocuMind` @ `d54e217` clean; baseline clean build 32/32 + runtime; implemented 4 repositories + 3 query helpers, 5 test classes (32 new tests, 64/64 total), synthetic fixtures (9 users / 14 documents / 3 workflows / 4 audits), final clean build + runtime PASS; 24 engineering + 12 learning reports + evidence; 48 gates evaluated. No commit/push/merge, no DB connection. | PARTIAL (see `T-003B/24_FINAL_TASK_COMPLETION_REPORT.md`; T-003C CONDITIONALLY_READY). |'
"registers updated"
