# 09 — DATABASE SECURITY GUIDE (සිංහල & English)

1. **`MONGODB_URI` Env Var**: Database password කිසිවිටෙක code එකේ හෝ GitHub හි නොතබයි.
2. **BCrypt Hashing**: Passwords plaintext ලෙස ගබඩා නොකර `BCryptPasswordEncoder` මඟින් hash කරයි.
3. **Least-Privilege**: Application එකට `readWrite` අවසරය පමණක් ලබා දේ (`atlasAdmin` නොවේ).
4. **NoSQL Injection Prevention**: Spring Data `MongoRepository` parameterized queries භාවිතා කරයි.
