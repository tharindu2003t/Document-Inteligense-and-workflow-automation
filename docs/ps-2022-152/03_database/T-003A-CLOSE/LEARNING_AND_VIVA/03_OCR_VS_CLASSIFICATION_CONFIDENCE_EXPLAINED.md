# 03 — OCR VS CLASSIFICATION CONFIDENCE EXPLAINED (සරල සිංහල + English Guide)

- **Location**: `DocumentEntity.java` (lines 95–103, 120–128).
- **වෙනස කුමක්ද?**
  - `ocrConfidence` (`0.0–100.0`): Tesseract OCR මගින් document එකේ අකුරු කොතරම් පැහැදිලිව කියෙව්වාද යන්න.
  - `classificationConfidence` (`0.0–100.0`): Document එක `FINANCE` ද `HR` ද `LEGAL` ද යන්න predict කිරීමේ විශ්වාසය.
- **උදාහරණයක්**: පැහැදිලිව scan කළ letter එකක `ocrConfidence = 95%` විය හැක, නමුත් එහි content එක අලුත් format එකක් නම් `classificationConfidence = 55%` (`NEEDS_ROUTING`) විය හැක! ඒ දෙක එකක් නොවේ.
- **Common Mistake**: Unapproved numeric thresholds (උදා: `60%`, `74%`) code එකේ hardcode කිරීම. Owner/academic approval ලැබෙන තෙක් thresholds hardcode නොකරයි.
