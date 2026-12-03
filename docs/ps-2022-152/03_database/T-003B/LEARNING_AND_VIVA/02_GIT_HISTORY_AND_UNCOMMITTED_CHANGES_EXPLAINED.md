# 02 — Git History and Uncommitted Changes Explained

## මූලික අදහස (Basic ideas)
| Term | සිංහලෙන් |
|---|---|
| commit | project එකේ snapshot එකක් (මෙහි `d54e217`) |
| branch | වෙනම development රේඛාවක් (`PS-2022-152`) |
| working tree | දැන් disk එකේ තියෙන files |
| staged | `git add` කළ, ඊළඟ commit එකට යන changes |
| unstaged | වෙනස් කළ නමුත් add නොකළ changes |
| untracked | Git වලට තවම හඳුනන්නේ නැති අලුත් files |

## T-003B ආරම්භයේදී
`git status --porcelain=v1 -uall` → හිස්. එනම් staged/unstaged/untracked කිසිවක් නෑ; project එක `d54e217` හි clean.

## දැන් (T-003B අවසානයේ)
- **Untracked (අලුත්)**: `repository/*.java`, test files, `docs/.../T-003B/`.
- **Modified**: `00_project_control/` හි registers 5ක් (පේළි එකතු කිරීම් පමණි — `git diff --stat` බලන්න).
- **Commit නැහැ, push නැහැ.** Commit කිරීම owner ගේ තීරණයක්.

## භාවිතා නොකළ අනතුරුදායක commands
`git reset --hard` (changes මකයි), `git clean` (untracked මකයි), `git stash` (සඟවයි), `git push --force`.

## Practice
```powershell
cd "C:\Projects\DocuMind"
git status --short
git diff --stat
git log --oneline -5
```
`git diff` modified files පෙන්වයි; untracked files පෙන්වන්නේ `git status` පමණි.
