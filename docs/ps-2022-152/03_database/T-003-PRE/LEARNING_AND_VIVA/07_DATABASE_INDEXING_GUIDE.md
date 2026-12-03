# 07 — DATABASE INDEXING GUIDE (සිංහල & English)

Index එකක් යනු පොතක පටුනක් වැනිය; මුළු collection එකම scan නොකර වේගයෙන් දත්ත සෙවීමට උදව් වේ.
- **Unique Index (`fileHash`)**: එකම SHA-256 hash එක දෙවරක් ඇතුළු කිරීම Database මට්ටමින්ම නවතා `DuplicateKeyException` (`409 Conflict`) ලබා දෙයි.
- **Compound Index (`{ department: 1, status: 1, createdAt: -1 }`)**: Department inbox එකේ නවතම pending ලේඛන ඉක්මනින් filter කර පෙන්වයි.
