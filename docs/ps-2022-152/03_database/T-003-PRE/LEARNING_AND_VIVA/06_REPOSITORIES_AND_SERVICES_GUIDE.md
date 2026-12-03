# 06 — REPOSITORIES AND SERVICES GUIDE (සිංහල & English)

- **`MongoRepository<T, String>`**: Spring Data විසින් CRUD (`save`, `findById`, `findAll`) සහ `findByFileHash(String)` වැනි derived queries ස්වයංක්‍රීයව සාදයි.
- **Service Layer**: Business logic, validation, සහ transaction boundaries (`@Transactional`) හසුරුවයි. Controller එක කෙලින්ම Repository එක call නොකළ යුතුය.
