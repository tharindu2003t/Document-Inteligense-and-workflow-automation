# 21 — SECURITY AND RISK REPORT (T-003-PRE)

| Risk ID | Description | Prob. | Impact | Owner | Mitigation |
|---|---|---|---|---|---|
| **RSK-01** | Delayed FE / Automation start under sequential strategy | High | Med | 152 | Deliver stable OpenAPI/Postman & shared interfaces by `Stage 09C` so `219`/`046` integrate rapidly without rework. |
| **RSK-02** | Late integration defects / interface mismatch | Med | High | ALL | Use contract tests (`14_SHARED_SERVICE_CONTRACT_PLAN.md`) & test doubles during `PS/2022/152` stages. |
| **RSK-03** | Spring Boot `3.3.11` OSS EOL (`EDL-008`) | High | High | 152 | Propose `Stage 03-UPGRADE` to Spring Boot `4.1.x` (OSS to July 31, 2027) for owner approval. |
| **RSK-04** | Unverified CVE exposure (no local scanner) | High | High | 219/152 | Integrate Trivy / OWASP Dependency-Check in CI/CD before public deployment. |
| **RSK-05** | Atlas M0 512 MiB storage / 60-day pause | Low | Med | 152 | Store binaries in controlled local storage, keep M0 metadata ~15.5 MB, and maintain periodic health/dump checks. |
| **RSK-06** | Academic approval delay on ATS removal (`EDL-007`) | Med | High | ALL | Preserve `PROPOSED_SCOPE_REMOVAL` traceability; seek lecturer sign-off early. |
