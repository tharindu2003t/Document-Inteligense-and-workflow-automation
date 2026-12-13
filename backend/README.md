# DocuMind NOVA · Step 1

Use JDK 17 or 21 and Maven 3.9. From the repository root run

```powershell
mvn -f backend/pom.xml test
mvn -f backend/pom.xml spring-boot:run
```

Open [Swagger UI](http://localhost:8080/swagger-ui/index.html) or the [H2 console](http://localhost:8080/h2-console/) with JDBC URL `jdbc:h2:mem:documind`, user `sa` and blank password. Boot 3.5 uses Springdoc 2.8.x. Springdoc 3.0.1 targets Boot 4.

The default dev profile binds to loopback, seeds demo accounts and resets H2 on restart. Keep it local. Other profiles need their own database and initial administrator provisioning. JWT_SECRET accepts a Base64 key of at least 32 random bytes. Leaving it empty generates a new key at startup. JWT_EXPIRATION_MS defaults to 3600000.

## Demo data

Each row also has a protected General bucket. Mailboxes use the lowercase code followed by `@company.example`. These addresses and the additional categories are examples.

| Code | Invite | Additional category |
| --- | --- | --- |
| OPERATIONS | OPS-2026 | Reports |
| FINANCE | FIN-2026 | Invoices |
| HR | HR-2026 | Personnel |
| PROCUREMENT | PROC-2026 | Purchase Orders |
| LEGAL | LEG-2026 | Contracts |
| CUSTOMER_SERVICE | SUP-2026 | Tickets |
| GOVERNANCE | GOV-2026 | Policies |

All five demo accounts use password `123`. Use `dept_manager` or `dept_officer` at company.example for OPERATIONS. Use `super_admin`, `senior_management` or `internal_auditor` at company.example for GOVERNANCE. Global users have a null department in storage.

## API

POST `/api/auth/login` with JSON

```json
{"email":"super_admin@company.example","password":"123","departmentCode":"GOVERNANCE"}
```

POST `/api/auth/register` with JSON

```json
{"empId":"E001","fullName":"Demo Officer","email":"demo@company.example","password":"local-demo-123","departmentCode":"HR","role":"DEPT_OFFICER","inviteCode":"HR-2026"}
```

New passwords require at least 8 characters and at most 72 UTF-8 bytes. Registration returns 201. Only officers activate immediately. Other roles return a null token pending Super Admin activation. Verify identity and role before enabling them.

Send `Authorization: Bearer <token>` to these Super Admin routes under `/api/admin`.

| Method | Path | Body |
| --- | --- | --- |
| GET | /departments | |
| POST | /departments | code, name, mailboxEmail, inviteCode |
| POST | /departments/{id}/categories | name |
| PATCH | /categories/{id} | {"active":false} |
| DELETE | /categories/{id} | |
| GET | /staff | |
| PATCH | /staff/{id} | {"active":true} or {"active":false} |

General is created in the department transaction. Category creation returns its ID. The admin API has no category browsing or document operations.
