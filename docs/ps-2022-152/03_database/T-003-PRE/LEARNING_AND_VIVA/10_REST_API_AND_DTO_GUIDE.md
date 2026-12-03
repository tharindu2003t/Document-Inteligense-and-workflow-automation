# 10 — REST API AND DTO GUIDE (සිංහල & English)

- **DTO (Data Transfer Object)**: Controller සහ Client අතර හුවමාරු වන JSON ආකෘතියයි (`ApiErrorResponse`, `HealthResponse`, `OcrBoundingBox` දැනටමත් `T-002` හි ඇත).
- **Entity vs DTO**: Database `@Document` entity එක කෙලින්ම REST API එකෙන් return නොකරයි; එමඟින් `passwordHash` වැනි internal fields පිටතට යාම වළක්වයි.
