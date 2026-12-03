# 04 — VIVA QUESTIONS AND ANSWERS (T-002A)

### Q1: Why was the ATS subsystem removed from DocuMind Enterprise, and how are CVs handled now?
**Answer**: The ATS scoring and shortlisting subsystem was removed (`PROPOSED_SCOPE_REMOVAL`) to keep the platform strictly focused on AI-powered document intelligence and enterprise workflow automation. CVs and job applications are still ingested, deduplicated via SHA-256, OCR-processed, classified, validated by the Smart Gatekeeper, and automatically routed to the HR department for human review without automated scoring or ranking.

### Q2: How does dependency-first planning prevent team bottlenecks?
**Answer**: By delivering shared Java interfaces (`DocumentIngestionService`, `@Audited`), standardized DTOs (`ApiErrorResponse`, `OcrBoundingBox`), and a live `/api/v1/health` endpoint in Phase 02, `PS/2022/219` can build CI/CD and the REST client while `PS/2022/046` builds SHA-256 hashing, watchers, and classification rules in parallel before Phase 03 MongoDB persistence is complete.

### Q3: Why is MongoDB ownership centralized under `PS/2022/152`?
**Answer**: Centralizing schema design, unique `fileHash` indexes, `@Transactional` boundaries, and repositories under one owner prevents conflicting entity definitions and guarantees ACID integrity across duplicate detection and cross-department workflow handoffs.
