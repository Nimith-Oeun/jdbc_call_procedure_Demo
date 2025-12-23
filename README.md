# oracle-proc-spring-demo

Spring Boot demo project to call an Oracle stored procedure.

## 1) Edit DB connection
Open:
`src/main/resources/application.properties`

Change:
- spring.datasource.url
- spring.datasource.username
- spring.datasource.password

Example for Oracle XE (PDB):
`jdbc:oracle:thin:@//localhost:1521/XEPDB1`

## 2) Create procedures in Oracle
Run the SQL in:
`db/procedures.sql`

It includes:
- Your original `SYSTEM.TEST_OUTPUT_NAME` (DBMS_OUTPUT only)
- Recommended `SYSTEM.TEST_OUTPUT_NAME_OUT` (returns text via OUT parameter)

## 3) Run the Spring app
```bash
mvn spring-boot:run
```

## 4) Test API
### Execute-only (your original procedure)
```bash
curl -X POST "http://localhost:8080/api/test/call?name=Bro&age=22"
```

### Fetch output (recommended OUT param procedure)
```bash
curl "http://localhost:8080/api/test/fetch?name=Bro&age=22"
```

Expected response:
`Name: Bro, Age: 22`
