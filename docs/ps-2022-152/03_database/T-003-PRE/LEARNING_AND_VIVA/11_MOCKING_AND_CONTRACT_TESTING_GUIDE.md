# 11 — MOCKING AND CONTRACT TESTING GUIDE (සිංහල & English)

- **Mocking (Mockito)**: `PS/2022/152` හට `PS/2022/046` ගේ real hashing හෝ classification code නොමැතිවම `DuplicateDetectionPort` සහ `DocumentClassificationPort` interfaces test කිරීමට test doubles භාවිතා කළ හැක.
- **සීමාව**: Mocks මඟින් MongoDB unique indexes හෝ `@Transactional` rollbacks verify කළ නොහැක—ඒ සඳහා real database integration tests අවශ්‍ය වේ.
