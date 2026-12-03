# 05 — CLEAN BUILD AND ONEDRIVE DEBUGGING GUIDE

- **Problem (`BUG-008`)**: Project එක `C:\Users\banda\OneDrive\Desktop\...` ඇතුළේ තිබෙන නිසා Windows OneDrive sync මගින් `backend\target\classes\...` files lock කරයි. එවිට `.\mvnw.cmd clean verify` fail වේ.
- **Verification**:
  - Original OneDrive folder: `.\mvnw.cmd clean verify` failed on `clean`; `.\mvnw.cmd verify` passed (`32/32`).
  - Isolated non-OneDrive folder (`C:\Users\banda\Projects\DocuMind_Verification\t003a_close_verify`): SHA-256 checksums `43/43` identical; `.\mvnw.cmd clean verify` passed (`32/32`, `BUILD SUCCESS`).
- **Lesson**: Active Java/Maven projects OneDrive sync folder එකෙන් පිටත (`C:\Projects\...`) තැබීමෙන් file lock ගැටළු වළක්වා ගත හැක.
