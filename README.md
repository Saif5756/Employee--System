# Employee System

A two-service Spring Boot system for managing employees and departments, with Keycloak OAuth2 / JWT authentication, REST APIs, caching, async processing, scheduling, and bilingual (EN/AR) error messages.

> **Status:** Trainee / portfolio project. It runs locally with Keycloak and Microsoft SQL Server — see **Configuration** below. The Config Server is optional: if one is running on `:8989` its values still apply, otherwise the local values in `application.yml` are used. The config server itself is not in this repo.

## Architecture

```
Browser / Thymeleaf dashboard (GET /)
  → Employee Service (default :8080)
      → Department Service (:8585) via OpenFeign
      → Keycloak (:9090) for OAuth2 / OIDC login and JWT
  → Config Server (:8989, optional) — if running, supplies datasource, Keycloak, and job properties
  → Microsoft SQL Server — JPA / Hibernate
```

- **employee-system** — main service: employees CRUD, aggregation, login / callback / token flow, Thymeleaf dashboard, scheduler, cache, async.
- **department** — department CRUD service, protected by Keycloak JWT.

Both services are standalone Spring Boot applications (not a multi-module build). The `department` project is nested inside the employee project folder.

## Tech Stack

|  | employee-system | department |
|---|---|---|
| Java | 21 | 21 |
| Spring Boot | 4.1.0 | 4.1.0 |
| Spring Cloud | 2025.1.2 | 2025.1.2 |
| Web / Data / Security | spring-boot-starter-webmvc, data-jpa, security, oauth2-resource-server, oauth2-client | webmvc, data-jpa, security, oauth2-resource-server |
| Service communication | spring-cloud-starter-openfeign, spring-cloud-starter-config | same |
| Database | Microsoft SQL Server (`mssql-jdbc`) | Microsoft SQL Server (`mssql-jdbc`) |
| Other | Thymeleaf, Validation, Cache + Caffeine, Actuator, OpenTelemetry, springdoc OpenAPI, Lombok, JJWT | Actuator, OpenTelemetry, springdoc OpenAPI, Lombok |

## Features

- Employee CRUD with validation (`@NotBlank`, `@Email`, custom `@ValidEmployeeAge`), duplicate-email check, and sorting / filtering by department and gender (`sortBy`, `direction`, `departmentid`, `gender`).
- Department CRUD with duplicate-name check.
- Aggregation endpoint with Strategy pattern: `basic` and `detailed` views (detailed adds salary level and employee count per department).
- Keycloak OAuth2 authorization-code flow: `/login` → `/callback` → tokens in session, `/token`, `/keycloak/logout`. JWT resource server with roles from `realm_access.roles` (`ADMIN`, `USER`).
- Caching with Caffeine (`employees`, `employeeByID`, 10 min, max 500) with eviction on writes.
- Async support (`@Async`, bounded thread pool) and a scheduled employee-sync job (`employee.job.fixed-rate` / `initial-delay`, externalised via `@RefreshScope`).
- JPA auditing (`@CreatedBy`, `@CreatedDate`, `@LastModifiedBy`, `@LastModifiedDate`, auditor from JWT `preferred_username`).
- Global exception handling with i18n error messages in English and Arabic (`messages.properties`, `messages_ar.properties`).
- Tests: Mockito service tests and MockMvc controller integration tests (see **Tests**).

## Prerequisites

- JDK 21 and Maven Wrapper (`./mvnw`)
- Microsoft SQL Server
- Keycloak (expected on `http://localhost:9090` in the current Feign config)
- A Spring Cloud Config Server on `http://localhost:8989` — optional, see **Configuration**

## Configuration

The Config Server import is now optional in both `application.yml` files:

```yaml
spring:
  config:
    import: "optional:configserver:http://localhost:8989"
```

If a Config Server is running on `:8989`, its values still apply. If not, the app starts with the local values in `application.yml` instead of failing at startup. Fill in the `CHANGE_ME` placeholders there (or set the `DB_URL` / `DB_USERNAME` / `DB_PASSWORD` environment variables) — do **not** commit real secrets:

| Property | Used for |
|---|---|
| `spring.datasource.url`, `username`, `password` | SQL Server connection |
| `keycloak.server-url`, `keycloak.realm`, `keycloak.client-id`, `keycloak.client-secret`, `keycloak.redirect-uri` | Employee service Keycloak / OAuth2 |
| `keycloak2.*` | Second Keycloak properties set used by the Feign client — defaults to the same realm/client as `keycloak.*`; give it its own client-id / client-secret if it is a different service client |
| `spring.security.oauth2.resourceserver.jwt.issuer-uri` | JWT validation; derived from the Keycloak realm in the employee service, set directly in the department service |
| `employee.job.fixed-rate`, `employee.job.initial-delay` | Scheduler timing — defaults `60000` / `10000` ms in `application.yml`; adjust to the original values if known |
| `server.port` | Department service is `8585`; employee service is `8080` |

> The exact database name, Keycloak realm / client names, and scheduler values are not in this repo — fill them in from your config server (if you have one) or directly in `application.yml` before running.

## How to Run

Run Keycloak first (and the config server too, if you have one), then:

```bash
# Department service (port 8585)
cd department
./mvnw spring-boot:run

# Employee service (port 8080 by default)
cd ..
./mvnw spring-boot:run
```

Open `http://localhost:8080/` for the dashboard, and `http://localhost:8080/swagger-ui.html` for the auto-generated API docs.

> Before the first commit to GitHub, delete `target/` and `.idea/` from the upload — they are covered by `.gitignore`, but they were present in the archive. Verify with `git status` that only source files are staged. Do not commit secrets, and remove the seeded demo user and the token logging described in the review before publishing.

## API Endpoints

### Employee Service — `http://localhost:8080`

| Method | Path | Role |
|---|---|---|
| GET | `/` | permitAll — Thymeleaf dashboard |
| GET | `/login` | permitAll — redirect to Keycloak |
| GET | `/callback?code=` | permitAll — exchange code for tokens |
| GET | `/token` | permitAll — returns 401 when no login session |
| GET | `/keycloak/logout` | permitAll |
| GET | `/api/employees?sortBy=&direction=&page=&size=&departmentid=&gender=` | ADMIN, USER — paginated, `page` default 0, `size` default 20, returns a Spring `Page` |
| GET | `/api/employees/{id}` | ADMIN, USER |
| POST | `/api/employees` | ADMIN |
| PUT | `/api/employees/{id}` | ADMIN |
| DELETE | `/api/employees/{id}` | ADMIN |
| GET | `/api/employee/aggregation/{id}?type=basic\|detailed` | ADMIN, USER |

### Department Service — `http://localhost:8585`

All under `/api`:

| Method | Path | Role |
|---|---|---|
| POST | `/api/departments` | ADMIN |
| GET | `/api/departments` | ADMIN, USER |
| GET | `/api/departments/{id}` | ADMIN, USER |
| PUT | `/api/departments/{id}` | ADMIN |
| DELETE | `/api/departments/{id}` | ADMIN |

## Project Structure

```
Employee-System/
├── pom.xml
├── src/main/java/com/Seif/Employee/System/
│   ├── Controller/      # Employee, Aggregation, Auth, Token, Login, Logout
│   ├── Services/        # EmployeeServices, AggregationService, KeycloakTokenServices, ...
│   ├── Model/           # Employee, User
│   ├── Repository/      # EmployeeRepository, UserRepository
│   ├── Config/          # SecurityConfig, AsyncConfig, CacheConfig, ...
│   ├── Clients/         # DepartmentClient, KeycloakClient (Feign)
│   ├── aggregation/strategy/  # Basic / Detailed aggregation
│   ├── Aspect/          # SyncEmployeesAspect
│   ├── Scheduled/       # SyncEmployeesScheduler
│   └── exceptions/      # GlobalExceptionHandler, custom exceptions
├── department/
│   ├── pom.xml
│   └── src/main/java/com/services/department/
│       ├── controller/  # DepartmentController
│       ├── services/    # DepartmentService
│       ├── entity/      # Department
│       ├── Security/    # SecurityConfig, KeycloakJwtAuthenticationConverter
│       └── exception/   # GlobalExceptionHandler
└── src/test/java/       # EmployeeServiceTest, EmployeeControllerIntegrationTest
```

## Tests

```bash
./mvnw test
```

- `EmployeeServiceTest` — Mockito unit tests for filters, sorting, add / update / delete, duplicate email, and not-found cases.
- `EmployeeControllerIntegrationTest` — MockMvc tests for the employee endpoints. These need a live Keycloak and database (the config server is now optional).

## Known Limitations

- The project cannot be run from this repo alone without Keycloak and SQL Server (the config server is optional, but its values — database name, Keycloak realm/client — still have to be filled in locally).
- The `Employee` entity is used directly as request/response (no DTOs), and CSRF is disabled.
- `/token` is intentionally public because the dashboard bootstraps its API token from the login session; the proper long-term fix is a session-authenticated (oauth2Login / BFF) flow instead of exposing the token to JavaScript.
- No Docker Compose, no LICENSE, and no CI in this repo yet.
