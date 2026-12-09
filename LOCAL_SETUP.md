# Local setup (Java 17 + MySQL 8)

Create a MySQL database and user (run as a MySQL administrator):

```sql
CREATE DATABASE book_service CHARACTER SET utf8mb4;
CREATE USER 'bookuser'@'localhost' IDENTIFIED BY 'your-local-password';
GRANT ALL PRIVILEGES ON book_service.* TO 'bookuser'@'localhost';
```

In PowerShell (with JDK 17 selected):

```powershell
$env:DB_URL = 'jdbc:mysql://localhost:3306/book_service'
$env:DB_USER = 'bookuser'
$env:DB_PASSWORD = 'your-local-password'
.\gradlew.bat clean build
java -jar NATT.jar -nc 'https://gitlab.com/ap5vs/test-config/soap-web-service-config/-/raw/main/test-config-7.yaml?ref_type=heads'
```

Do not start a second application on port 8080 when NATT starts the application itself. For manual HTTP testing, use `java -jar build/libs/book-web-service-0.1.0.jar` and the original XML request templates with placeholders replaced in a separate copy. WSDL: http://localhost:8080/ws/books.wsdl.

For official CI, a MySQL server reachable from the test runner is required. Set DB_URL, DB_USER and DB_PASSWORD as CI/CD variables using your authorized database. The original CI files are unchanged; they do not provision MySQL. Do not commit credentials. Consult the teacher if a runner database is not provided. Use a separate test database.

IDs are supplied by SOAP requests, duplicate create requests and missing records produce SOAP faults, and delete responses contain a textual confirmation. No official tests ran here because network DNS resolution failed for both Gradle and GitLab. All seven original request payloads validated against the completed XSD using sample values.
