# 06 — OCR DATA MODEL CODE WALKTHROUGH

- **Locations**: `DocumentEntity.OcrData`, `DocumentEntity.ExtractedField`, `OcrBoundingBox.java`

## 1. Trilingual Support (English, Sinhala, Tamil)
Java `String` සහ MongoDB BSON UTF-8 encoding මගින් `English`, `සිංහල`, `தமிழ்` characters නිවැරදිව store කරයි.
**වැදගත්**: සිංහල/දෙමළ character එකක් UTF-8 වලදී bytes 3ක් ගන්නවා! ඒ නිසා `@Size(max=200000)` characters කියන්නේ ~600 KB UTF-8 — 16 MiB BSON limit එකට වඩා ගොඩක් අඩුයි.

## 2. Original vs Verified Values (V4 Verification Studio)
- `originalValue` (`@Size(max=4000)`): Tesseract OCR මගින් ලැබුණු මුල් text එක (audit සඳහා preserve වේ).
- `verifiedValue` (`@Size(max=4000)`): Verification Studio එකේදී officer විසින් නිවැරදි කළ text එක.
- `fieldsVerified`, `verifiedBy`, `verifiedAt`: එක් එක් document එකේ independent verification state එක.

## 3. Bounding Box (`OcrBoundingBox`)
- 1-based `page` (`@Min(1)`), top-left `(0,0)`, normalized `[0.0, 1.0]` `x, y, width, height`.
- `isWithinNormalizedPageBounds()` මගින් `x + width <= 1.0`, `y + height <= 1.0`, සහ `Double.isFinite()` enforce කරයි.
