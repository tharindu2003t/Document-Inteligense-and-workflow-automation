# 04 — FILE SIZE VALIDATION AND MONGODB STORAGE EXPLAINED

- **Approved Limit (`EDL-012`)**: `20 MiB` = `20 * 1024 * 1024` = `20,971,520` bytes.
- **Code Locations**:
  - `DocumentEntity.java:49`: `public static final long MAX_FILE_SIZE_BYTES = 20L * 1024L * 1024L;`
  - `application.yml:18-19`: `max-file-size: 20MB`, `max-request-size: 25MB`.
- **ඇයි `max-request-size: 25MB`?**
  - Multipart HTTP upload එකකදී `20 MiB` file එකට අමතරව HTTP headers/boundaries සඳහා අමතර ඉඩක් අවශ්‍ය වේ (`25MB` එයට ප්‍රමාණවත්ය).
- **MongoDB BSON Limit (`16 MiB`)**:
  - 20 MiB file එක local controlled storage (`storageRef`) එකේ save වන නිසා MongoDB BSON `16 MiB` limit එකට බලපෑමක් නැත!
