# 07 — MONGODB ATLAS FREE-TIER FEASIBILITY (T-003-PRE)

- **Source**: Official MongoDB Atlas Documentation (`mongodb.com`, accessed `2026-12-03`)
- **Cluster Tier**: Atlas Free Tier (**M0**)

## 1. Official M0 Limits Verified
- **Logical Storage**: **512 MiB** hard ceiling (writes fail if exceeded).
- **Connections & Transfer**: Max **500 concurrent connections**; rolling 7-day transfer limit **10 GB in / 10 GB out**.
- **Transactions**: Multi-document ACID transactions **are supported** (3-node replica set).
- **Backups**: Native automated Cloud Backups are **not included** (M10+); manual `mongodump` / `mongoexport` supported.
- **Inactivity Policy**: Auto-pauses after **60 days** of zero connections (7-day email warning; data preserved & resumable).

## 2. Demo Storage Estimate
- Assumptions: `20` users (~10 KB), `500` synthetic/demo documents × ~15 KB metadata/OCR text (~7.5 MB), `500` workflow logs × ~2 KB (~1 MB), `2,000` audit events × ~1 KB (~2 MB), indexes (~5 MB) → **~15.5 MB total** (~3% of 512 MiB).
- **Feasibility**: **HIGHLY FEASIBLE**, provided raw binary PDFs/images are NOT stored inside `documents` BSON fields.
