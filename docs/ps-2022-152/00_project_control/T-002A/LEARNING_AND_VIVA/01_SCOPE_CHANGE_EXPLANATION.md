# 01 — SCOPE CHANGE EXPLANATION (සිංහල & English)

## 1. ATS ඉවත් කිරීම සහ CV Processing රැක ගැනීම (Why ATS Was Removed)
DocuMind Enterprise ව්‍යාපෘතියේ ප්‍රධාන අරමුණ වන්නේ **AI-Powered Document Intelligence සහ Enterprise Workflow Automation** වේ.
- **ඉවත් කළ කොටස් (ATS)**: Job vacancy management, 50/30/20 candidate scoring, 70% shortlisting, සහ candidate ranking ඉවත් කර ඇත (`PROPOSED_SCOPE_REMOVAL`). එමඟින් පද්ධතිය සරල හා ප්‍රධාන ලේඛන සැකසීමේ කාර්යයට පමණක් අවධානය යොමු කරයි.
- **ආරක්ෂා කළ කොටස් (CV Routing)**: CVs සහ job applications තවමත් පිළිගන්නා ලේඛන වර්ග වේ. ඒවා Ingestion → SHA-256 Duplicate Detection → Trilingual OCR → Classification → Smart Gatekeeper → **HR Department Review** → Audit Logging හරහා ස්වයංක්‍රීයව HR දෙපාර්තමේන්තුවට යොමු වේ (ලකුණු දීම හෝ shortlist කිරීම සිදු නොවේ).
