# 07 — OCR DATA MODEL REPORT (`T-003A`)

- **Sources**: `DocumentEntity.OcrData`, `DocumentEntity.ExtractedField`, `OcrBoundingBox.java`, `SupportedLanguage.java`

## 1. Trilingual & Verification Design
- Supports `EN`, `SI` (Sinhala), `TA` (Tamil) UTF-8 strings in `extractedText` (`@Size(max=200000)`), `label` (`<=100`), `originalValue` (`<=4000`), and `verifiedValue` (`<=4000`).
- Preserves both `originalValue` (OCR output) and `verifiedValue` (human-corrected value in V4 Verification Studio), plus `fieldsVerified`, `verifiedBy`, `verifiedAt`.
- Confidence scale is uniformly `[0.0, 100.0]` (`@DecimalMin("0.0") @DecimalMax("100.0")` + `Double.isFinite` guard).

## 2. Bounding Box Contract (`OcrBoundingBox`)
- 1-based `page` (`@Min(1)`), top-left origin `(0,0)`, normalized `[0.0, 1.0]` `x`, `y`, `width`, `height`.
- `T-003A-FIX` added `@AssertTrue isWithinNormalizedPageBounds()` enforcing `Double.isFinite` and `x + width <= 1.0`, `y + height <= 1.0`.
