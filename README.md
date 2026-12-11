# Employee Command Service

A Java 17 Spring Boot service that creates, updates, and deletes employee records in PostgreSQL. The API is rooted at `/api/v1/employees`.

## Architecture

```mermaid
flowchart LR
    Client["HTTP client"] --> MVC["Spring MVC"]
    MVC --> Controller["EmployeeController"]
    Controller --> Service["EmployeeService / EmployeeServiceImpl"]
    Service --> Repo["EmployeeRepository"]
    Repo --> JPA["JPA / Hibernate"]
    JPA --> DB[("PostgreSQL · employees")]
    MVC --> Advice["GlobalExceptionHandler"]
    Advice --> Error["ErrorResponse JSON"]
```

- **Controller** binds request JSON to `EmployeeRequestDto` and delegates commands to the service. Creation also runs Bean Validation through `@Valid`.
- **Service** checks for duplicate emails on creation, looks up employees by ID for the other commands, and maps saved entities to `EmployeeResponseDto`.
- **Persistence** uses Spring Data JPA to read and write the `Employee` entity. PostgreSQL generates the employee ID. The entity requires both first and last names at the database level.
- **Exception handling** uses Spring MVC controller advice to build a JSON body for the two custom employee exceptions.

## Request execution flow

```mermaid
flowchart TD
    Start["Request to the employee API"] --> Verb{"HTTP method"}
    Verb -->|POST| Valid{"Request passes validation?"}
    Valid -->|No| Bad["HTTP 400"]
    Valid -->|Yes| Email{"Repository finds email?"}
    Email -->|Yes| Duplicate["DuplicateEmployeeException"]
    Email -->|No| Insert["Map request to Employee and save"]
    Insert --> Full["HTTP 200 with full employee DTO"]
    Verb -->|PUT, PATCH, DELETE| Lookup{"Repository finds ID?"}
    Lookup -->|No| Missing{"PATCH?"}
    Missing -->|Yes| NotFound["Spring MVC returns HTTP 404"]
    Missing -->|No| Custom["EmployeeNotFoundException"]
    Lookup -->|Yes| Action{"Which command?"}
    Action -->|PUT| Replace["Set email and save"]
    Replace --> Partial["HTTP 200 with ID and email populated"]
    Action -->|PATCH| Patch["Apply non-null fields and save"]
    Patch --> Full
    Action -->|DELETE| Delete["Delete the loaded employee"]
    Delete --> Empty["HTTP 200 with empty body"]
    Duplicate --> Handler["Controller advice returns ErrorResponse JSON"]
    Custom --> Handler
```

| Method and path | Execution notes |
| --- | --- |
| `POST /api/v1/employees` | Requires a nonblank `firstName` of 3–10 characters. Supply `lastName` to satisfy the database constraint. Checks for an existing email before saving. |
| `PUT /api/v1/employees/{id}` | Replaces the email. An omitted or explicit null email clears it. |
| `PATCH /api/v1/employees/{id}` | Applies non-null values for `firstName`, `lastName`, `dept`, `email`, and `salary`. Omitted fields and explicit nulls preserve the stored values. |
| `DELETE /api/v1/employees/{id}` | Looks up the employee, then deletes the record. |

The controller advice includes `timestamp`, `status`, `error`, `message`, and `path` in its JSON responses. Duplicate creation sets the JSON `status` to `409`. A missing employee on PUT or DELETE sets it to `404`. Those handlers return HTTP `200` because they only set the JSON field. A missing employee on PATCH returns HTTP `404` through Spring MVC.

## Run locally

1. Install JDK 17 and start PostgreSQL. The default datasource points to `localhost:5432/postgres`. Set `SPRING_DATASOURCE_URL`, `SPRING_DATASOURCE_USERNAME`, and `SPRING_DATASOURCE_PASSWORD` to override the defaults in [application.properties](src/main/resources/application.properties).
2. Run the Maven wrapper.

   | Platform | Command |
   | --- | --- |
   | Windows PowerShell | `.\mvnw.cmd spring-boot:run` |
   | macOS or Linux | `./mvnw spring-boot:run` |

3. Send requests to `http://localhost:8080/api/v1/employees`. For a create request, use `Content-Type: application/json` and a JSON body like the one below.

   ```json
   {
     "firstName": "Asha",
     "lastName": "Rao",
     "dept": "Engineering",
     "email": "asha@example.com",
     "salary": 75000
   }
   ```

The local configuration enables Hibernate schema updates and SQL logging.

