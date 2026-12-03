# 13 — UI TO DATABASE ARCHITECTURE EXPLANATION (සිංහල & English)

`DocuMind_UI_Mockup_V4.html` හි පරිශීලකයා දකින සෑම කොටසක්ම පසුබිමේ (Backend) ඇති DTOs, Java Domain Models, සහ MongoDB Collections වලට සම්බන්ධ වන ආකාරය:

1. **Frontend UI (`DocuMind_UI_Mockup_V4.html`)**: පරිශීලකයාට පෙනෙන ලේඛන ලැයිස්තුව, Verification Studio, සහ Approval cards. (දැනට මෙය **Simulated** prototype එකක් පමණි).
2. **REST API & DTOs (`dto/db/*`)**: Backend එකෙන් Frontend එකට JSON ලෙස යවන ආරක්ෂිත දත්ත (`DocumentSummaryDto`, `DocumentDetailDto`, `UserSummaryDto`). මෙහි `passwordHash` හෝ `storageRef` වැනි රහස්‍ය දත්ත නැත.
3. **Java Domain Models (`model/*`)**: `@Document` annotations මඟින් Java objects සහ MongoDB අතර සම්බන්ධය ගොඩනගයි (`UserEntity`, `DocumentEntity`, `WorkflowLogEntity`, `AuditLogEntity`).
4. **MongoDB Collections**: `users`, `documents`, `workflow_logs`, `audit_logs` යන collections 4 තුළ දත්ත ස්ථිරව ගබඩා වේ *(Phase `T-003C` හිදී සම්බන්ධ කෙරේ)*.
