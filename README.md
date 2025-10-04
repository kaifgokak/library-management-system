[README.md](https://github.com/user-attachments/files/22702605/README.md)
# Library Management System - Spring Boot

## What this project contains
- Spring Boot REST API for Authors and Books (CRUD)
- H2 database (persistent file at ~/librarydb)
- Swagger UI for interactive API docs (styled landing page linking to it)
- Basic validation, DTOs, global exception handler, pagination

## Run
1. Build & run with Maven:
   ```
   mvn spring-boot:run
   ```
2. Open the app:
   - Landing page: http://localhost:8080
   - Swagger UI: http://localhost:8080/swagger-ui/index.html
   - H2 Console: http://localhost:8080/h2-console (JDBC URL: jdbc:h2:~/librarydb, user: sa)

## Notes
- Duplicate email (Author) and isbn (Book) are validated and return 400 with helpful messages.
- Authors can't be deleted if they have books — returns 400. (See controller comment.)
- Project uses Lombok — ensure your IDE supports it or remove Lombok annotations.
