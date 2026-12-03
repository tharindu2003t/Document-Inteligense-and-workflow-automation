# 04 — VIVA QUESTIONS AND ANSWERS (T-001B)

### Q1: Why did DocuMind Enterprise standardize on Java 21 instead of Java 24?
**Answer**: Java 21 is an official Long-Term Support (LTS) release explicitly specified in our project proposal, and it provides full compatibility with Spring Boot 3.3, Lombok, ByteBuddy, and Tess4J without runtime bytecode issues.

### Q2: How did you resolve the JDK 24 vs JDK 21 conflict without breaking existing system tools?
**Answer**: We left the existing Machine-scoped JDK 24 installation completely intact and installed an official Eclipse Temurin JDK 21 portable ZIP into a user-owned directory, then configured User-scope `JAVA_HOME` and prepended `%JAVA_HOME%\bin` to User `PATH`.

### Q3: Why did we verify SHA-256 and SHA-512 checksums before extracting JDK 21 and Maven?
**Answer**: Checksum verification guarantees artifact integrity and authenticity, ensuring the downloaded archives from Adoptium and Apache were not corrupted in transit or tampered with.

### Q4: What is the difference between `CONTRACT_READY` and `IMPLEMENTATION_READY` for team handover?
**Answer**: `CONTRACT_READY` means API endpoints, DTO schemas, and interface boundaries are formally documented so teammates can prepare mocks or Postman collections. `IMPLEMENTATION_READY` means the actual Maven scaffold, shared interfaces, or live backend endpoints exist in the repository for direct code integration.
