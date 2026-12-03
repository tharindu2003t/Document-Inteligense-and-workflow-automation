# 08 — OCR AND BSON SIZE SAFETY AUDIT (`T-003A-FIX`)

- **BSON Limit**: MongoDB single-document limit is `16 MiB` (`16,777,216` bytes, confirmed in `runtime_stdout.log` `maxDocumentSize=16777216`).
- **UTF-8 Multilingual Accounting**: Sinhala (`U+0D80–U+0DFF`) and Tamil (`U+0B80–U+0BFF`) characters require 3 bytes/char in UTF-8.
- **Bounded Limits Applied**:
  - `extractedText`: `<= 200,000` chars (~600 KB worst-case 3-byte UTF-8).
  - `extractedFields`: `<= 50` entries, key `<= 64`, `label <= 100`, `originalValue <= 4,000`, `verifiedValue <= 4,000` (~1.2 MB worst-case).
  - Total worst-case `DocumentEntity` BSON size remains well under `2 MiB` (leaving > 14 MiB margin below `16 MiB`).
- **OcrBoundingBox & Confidence**: `isWithinNormalizedPageBounds()` enforces `Double.isFinite` and `x + width <= 1.0`, `y + height <= 1.0`. `isOcrConfidenceFinite()` and `isConfidenceFinite()` guard `[0.0, 100.0]`.
