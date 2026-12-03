# 14 — SHARED SERVICE CONTRACT PLAN (T-003-PRE)

Allows `PS/2022/152` to build & test all owned backend modules independently before activating `PS/2022/046` & `PS/2022/219`:
1. **`DuplicateDetectionPort`** (`PS/2022/046` implements production SHA-256; `PS/2022/152` owns DB unique index + test-only `@Profile("test")` SHA-256 stub). Never allow mock to bypass production validation.
2. **`DocumentClassificationPort`** (`PS/2022/046` implements rules; returns `ClassificationResult(Department, DocumentCategory, confidence)` — CVs/job apps → `HR`).
3. **`DocumentIngestionService`** (already in `T-002`; `PS/2022/152` implements orchestration).
4. **`AuditEventPublisher`** (`PS/2022/152` persists `AuditLog`; `PS/2022/046` wires `@Audited` AOP aspect).
