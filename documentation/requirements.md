# POC: Customer Registration System (Customer-API)

**Version:** 1.1
**Last Update Date:** June 30, 2025

## 1. Description and Objectives
# POC: Customer Registration System (Customer-API)

**Version:** 1.2
**Last Update Date:** June 30, 2025

## 1. Description and Objectives

### Description
The project consists of developing a Proof of Concept (POC) for a microservice for a Customer Relationship Management (CRM) system. The service will be a CRUD (Create, Read, Update, Delete) application for customer registration and querying, built with the latest technologies from the Java/Spring ecosystem.

### POC Objectives
* **Validate the Technology Stack:** Evaluate the feasibility and productivity of using Java 21, Spring Boot 3.x, and Microservices Architecture for future projects in the organization.
* **Define an Architecture Standard:** Create a model project ("template") that serves as a foundation for the development of other microservices, already including security patterns, tests, documentation, and code structure.
* **Prove Tool Integration:** Ensure the integration and harmonious functioning of essential tools such as Spring Security with JWT, Testcontainers, and the execution of tests in a Dockerized environment.

## 2. Requirements and Scope

### Functional Requirements (In Scope)
1.  **Create Customer:**
    - Allow the registration of a new customer with name, address, phone, and email.
    - Validate the uniqueness of the email in the system.
    - Return the created customer with its assigned ID.

2.  **Query Customer:**
    - Search for a specific customer by its `ID`.
    - List all customers with pagination (default page size: 20 items).
    - Allow filtering by name, email, and phone.
    - Allow sorting by name, registration date, and last update.

3.  **Update Customer:**
    - Allow updating the information of an existing customer.
    - Validate if the customer exists before updating.
    - Record the date of the last update.

4.  **Delete Customer:**
    - Allow the removal of a customer by its `ID`.
    - Confirm that the customer exists before deleting.
    - Offer a logical deletion option (soft delete) maintaining history.

5.  **Manage Purchases:**
    - Add purchase record to a customer's history.
    - List the purchase history of a specific customer.
    - Allow filtering by date and purchase value.

6.  **Manage Notes:**
    - Add important notes for a customer.
    - List all notes for a customer.
    - Categorize notes (e.g., "financial", "service", "complaint").

### Non-Functional Requirements (In Scope)
1.  **Platform:** Java 21 and Spring Boot 3.x.

2.  **Architecture:**
    - Microservice with layered architecture (`controller`, `service`, `repository`, `entity`).
    - Use of patterns such as DTO for data transfer and Repository for database access.

3.  **Database:**
    - MySQL 8.0 or higher.
    - Use of Flyway for database migration management.
    - Implementation of indexes for frequently searched fields.

4.  **Security:**
    - Authentication and authorization via JSON Web Tokens (JWT).
    - Definition of two access profiles: ADMIN and USER.
    - ADMIN: complete access to all operations.
    - USER: permission only for queries and creation of notes.
    - Passwords must be stored with secure hash (BCrypt).
    - JWT tokens with 24-hour expiration.

5.  **Validation:**
    - Validation of input data via DTOs with Bean Validation annotations (`@Valid`).
    - Specific validation rules:
        - Email: valid format and unique in the system.
        - Phone: national format with area code.
        - Name: required, between 3 and 100 characters.
        - Address: required, maximum of 200 characters.

6.  **Error Handling:**
    - Global exception handler (`@ControllerAdvice`).
    - Standardized error responses with HTTP code, message, and details.
    - Error logging for auditing and troubleshooting.

7.  **Testing:**
    - The automated test suite (unit, integration, API) must be executed entirely within a **containerized environment (Docker)**.
    - Ensure that the final application artifact is tested in an isolated environment similar to production.
    - Code coverage must be **at least 95%**.
    - Use JUnit 5, Mockito, and Testcontainers.
    - Include contract tests for the REST API.

8.  **Documentation:**
    - REST API documented with the OpenAPI 3.0 specification (Springdoc).
    - Endpoints documented with request and response examples.
    - Documentation integrated and accessible via Swagger UI.

9.  **Build Tool:**
    - Project managed with **Gradle**.
    - Build scripts must generate both executable JAR and Docker image.

10. **Performance:**
    - Maximum response time for CRUD operations: 500ms in test environment.
    - Support for at least 100 simultaneous requests.
    - Implementation of cache for frequent queries.

11. **Response Format:**
    - All API responses must be in JSON format.
    - Appropriate HTTP codes for each situation:
        - 200: Operation successful
        - 201: Resource created successfully
        - 400: Validation error
        - 401: Not authenticated
        - 403: Not authorized
        - 404: Resource not found
        - 500: Internal server error

### Out of Scope (Non-Requirements)
* **User Interface (UI):** No graphical interface will be developed.
* **CI/CD Pipeline:** Build and deployment automation is outside the scope of this POC.
* **Advanced Monitoring and Logs:** Solutions such as Prometheus/Grafana or ELK Stack will not be implemented.
* **Production Infrastructure:** Deployment in cloud environments (AWS, GCP, Azure) is out of scope.

## 3. Environment and Development Standards

* **Version Control System:**
    - The source code will be managed with **Git**.
    - Workflow with branches: `main`, `develop`, and `feature/task-name`.
    - Pull requests with code review before merging.

* **Execution Environment:**
    - The environment will be managed with **Docker and Docker Compose**.
    - A `docker-compose.yml` file will be used to orchestrate the necessary services, such as the **MySQL** database.
    - A `Dockerfile` will be created to package the Spring Boot application into a Docker image. This image will be the artifact to be tested.
    - Environment-specific configurations via environment variables and Spring profiles.

* **Code Standards:**
    - Follow Java code conventions.
    - Commit messages must be clear and standardized (e.g., `feat: implements customer creation endpoint`).
    - Code documentation with Javadoc for public classes and methods.
    - Use of linters and code formatters.

## 4. REST API Structure

### Endpoints

| Method | Endpoint | Description | Profiles |
|--------|----------|-------------|----------|
| POST | /api/v1/customers | Create new customer | ADMIN |
| GET | /api/v1/customers | List customers with pagination | ADMIN, USER |
| GET | /api/v1/customers/{id} | Search customer by ID | ADMIN, USER |
| PUT | /api/v1/customers/{id} | Update customer | ADMIN |
| DELETE | /api/v1/customers/{id} | Remove customer | ADMIN |
| POST | /api/v1/customers/{id}/purchases | Add purchase to customer | ADMIN |
| GET | /api/v1/customers/{id}/purchases | List customer purchases | ADMIN, USER |
| POST | /api/v1/customers/{id}/notes | Add note to customer | ADMIN, USER |
| GET | /api/v1/customers/{id}/notes | List customer notes | ADMIN, USER |
| POST | /api/v1/auth/login | Authentication and token generation | ADMIN, USER |

## 5. Entities

### Customer (`Customer`)
- **id**: Long (PK, auto-increment)
- **name**: String (required, 3-100 characters)
- **address**: String (required, max 200 characters)
- **phone**: String (required, national format)
- **email**: String (required, valid format, unique)
- **creationDate**: LocalDateTime (automatically generated)
- **updateDate**: LocalDateTime (automatically updated)
- **active**: Boolean (default: true)
- **purchaseHistory**: List<Purchase> (one-to-many relationship)
- **notes**: List<Note> (one-to-many relationship)

### Purchase (`Purchase`)
- **id**: Long (PK, auto-increment)
- **purchaseDate**: LocalDateTime (required)
- **value**: BigDecimal (required, positive)
- **description**: String (required, max 200 characters)
- **paymentMethod**: Enum (CARD, BANK_SLIP, PIX, CASH)
- **customer**: Customer (many-to-one relationship)

### Note (`Note`)
- **id**: Long (PK, auto-increment)
- **content**: String (required, max 500 characters)
- **creationDate**: LocalDateTime (automatically generated)
- **category**: Enum (FINANCIAL, SERVICE, COMPLAINT, GENERAL)
- **creator**: String (name of the user who created it)
- **customer**: Customer (many-to-one relationship)

### User (`User`)
- **id**: Long (PK, auto-increment)
- **username**: String (required, unique)
- **password**: String (required, stored with hash)
- **role**: Enum (ROLE_ADMIN, ROLE_USER)
- **active**: Boolean (default: true)
- **lastAccess**: LocalDateTime

## 6. Database Schema

### Tables
### Description
The project consists of developing a Proof of Concept (POC) for a microservice for a Customer Relationship Management (CRM) system. The service will be a CRUD (Create, Read, Update, Delete) application for customer registration and querying, built with the latest technologies from the Java/Spring ecosystem.

### POC Objectives
* **Validate the Technology Stack:** Evaluate the feasibility and productivity of using Java 21, Spring Boot 3.x, and Microservices Architecture for future projects in the organization.
* **Define an Architecture Standard:** Create a model project ("template") that serves as a foundation for the development of other microservices, already including security patterns, tests, documentation, and code structure.
* **Prove Tool Integration:** Ensure the integration and harmonious functioning of essential tools such as Spring Security with JWT, Testcontainers, and the execution of tests in a Dockerized environment.

## 7. Libraries (Gradle)

* **Core:** `spring-boot-starter-web`, `spring-boot-starter-data-jpa`, `spring-boot-starter-validation`.
* **Security:** `spring-boot-starter-security`, `jjwt-api`, `jjwt-impl`, `jjwt-jackson`.
* **Database:** `mysql-connector-j`.
* **Documentation:** `springdoc-openapi-starter-webmvc-ui`.
* **Utilities:** `lombok`.
* **Tests:** `spring-boot-starter-test`, `spring-security-test`, `testcontainers-junit-jupiter`, `testcontainers-mysql`.

## 8. Planned Tasks in Order of Priority

1.  **Initial Project and Environment Setup:**
    * **Description:** Create the Spring Boot project with Gradle and dependencies. Create the `docker-compose.yml` file for MySQL.
    * **Delivery Requirement:** Base project running and connecting to the database container.

2.  **Modeling and Repositories:**
    * **Description:** Implement entity classes (`.entity`) and Spring Data JPA interfaces (`.repository`).
    * **Delivery Requirement:** Mapped entities and persistence layer integration tests (`@DataJpaTest`) running via Testcontainers.

3.  **Application Containerization:**
    * **Description:** Develop the application's `Dockerfile` and configure the Gradle build to generate the Docker image efficiently (using multi-stage builds).
    * **Delivery Requirement:** A functional `Dockerfile` and a Gradle task (e.g., `./gradlew buildImage`) that successfully generates the application image.

4.  **CRUD Development (Controller and Service):**
    * **Description:** Create DTOs and implement methods for customer CRUD operations in the service and controller layers.
    * **Delivery Requirement:** Functional customer CRUD endpoints, with unit tests for the service layer (`Mockito`) and API tests (`MockMvc`).

5.  **Implementation of Validation and Error Handling:**
    * **Description:** Add validations to DTOs and implement the `@ControllerAdvice` class for global exception handling.
    * **Delivery Requirement:** The API returns status `400` for invalid data and `404` for resources not found, with standardized response bodies.

6.  **Implementation of Security with JWT:**
    * **Description:** Configure Spring Security. Create authentication endpoint and protect the other endpoints.
    * **Delivery Requirement:** Access to customer endpoints blocked without a valid JWT token. Functional login endpoint.

7.  **Implementation of Additional Features:**
    * **Description:** Develop endpoints to add and list purchases and notes associated with a customer.
    * **Delivery Requirement:** Sub-resource endpoints (`/customers/{id}/purchases`, etc.) functional and tested.

8.  **Configuration and Execution of Tests in Container:**
    * **Description:** Configure the Gradle build to orchestrate the complete execution of tests: start the environment with Docker Compose, run the test suite against the application image, and shut down the environment. Analyze the coverage report (JaCoCo).
    * **Delivery Requirement:** A single command (e.g., `./gradlew containerizedTest`) executes the entire test cycle in a clean Docker environment, and the coverage report reaches the 95% target.
