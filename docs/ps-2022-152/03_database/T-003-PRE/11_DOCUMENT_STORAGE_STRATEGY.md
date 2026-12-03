# 11 — DOCUMENT STORAGE STRATEGY (T-003-PRE)

- **Comparison**:
  - *BSON inside `documents`*: Rejected (16 MB doc limit + exhausts 512 MiB M0 tier rapidly).
  - *MongoDB GridFS*: Shares the same 512 MiB M0 quota with metadata/indexes.
  - *Paid S3/GCS*: Excluded (no paid services).
  - **Recommended Strategy**: **Controlled Local File Storage** (`./storage/documents/{yyyy}/{MM}/{uuid}.{ext}` configurable via `DOCUMIND_STORAGE_DIR`) with metadata (`storageRef`, `originalFilename`, `mimeType`, `fileSizeBytes`, `fileHash`) persisted in MongoDB `documents`.
- **Security Controls**:
  - Never trust client filenames for disk paths; store using UUID + validated extension.
  - Validate magic bytes (`%PDF-`, `\x89PNG`, `\xFF\xD8\xFF`) + `10 MB` max file size.
  - Serve downloads/previews only through authenticated controller checking JWT `department` claim (`Path.normalize()` + `.startsWith(root)` traversal guard).
