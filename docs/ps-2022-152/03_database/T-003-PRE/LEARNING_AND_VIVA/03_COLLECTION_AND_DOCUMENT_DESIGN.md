# 03 — COLLECTION AND DOCUMENT DESIGN (සිංහල & English)

*(Note: Planned for Phase 03 — not yet implemented in `backend/src/`.)*
- **`users`**: පද්ධතියට login වන සේවකයින් හා Admins (`email`, `passwordHash`, `department`, `roles`).
- **`documents`**: උඩුගත කරන ලද ලේඛන, `fileHash` (SHA-256), `storageRef`, `ocrData`, `status`.
- **`workflow_logs`**: දෙපාර්තමේන්තු අතර ලේඛන හුවමාරු ඉතිහාසය (`documentId` මඟින් සම්බන්ධ වේ).
- **`audit_logs`**: පද්ධතියේ සිදුවන ආරක්ෂක හා ක්‍රියාකාරී සටහන් (`actorId`, `action`, `targetId`).
