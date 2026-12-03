# 15 — DEBUGGING AND TROUBLESHOOTING GUIDE (T-003-PRE — සිංහල & English)

1. **`MongoTransactionException` on local MongoDB**: Local MongoDB standalone instance එකක `@Transactional` වැඩ නොකරයි; single-node Replica Set (`--replSet rs0` + `rs.initiate()`) හෝ Atlas M0 භාවිතා කරන්න.
2. **`DuplicateKeyException` (`E11000`)**: එකම `fileHash` හෝ `email` දෙවරක් insert කිරීමට යාමේදී ඇතිවේ; GlobalExceptionHandler මඟින් `409 Conflict` ලෙස map කළ යුතුය.
3. **Atlas M0 Connection Timeout**: Atlas Network Access IP allowlist සහ `${MONGODB_URI}` env variable පරීක්ෂා කරන්න.
