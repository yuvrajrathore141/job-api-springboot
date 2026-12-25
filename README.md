# Job API - Spring Boot REST API

A RESTful Job Management API built using **Spring Boot**, **Spring Data JPA**, and **MySQL**. This project started as an in-memory CRUD application using `ArrayList` and was progressively refactored into a layered backend following industry practices.

---

## Tech Stack

- Java 17
- Spring Boot
- Spring Web
- Spring Data JPA
- Hibernate
- MySQL
- Maven
- Jakarta Bean Validation

---

## Features

- Create, read, update, and delete Companies
- Create a Job (linked to a Company)
- Get all Jobs (with pagination, sorting, and company-name search)
- Get Job by ID
- Update Job
- Delete Job (and cascade-delete Jobs when a Company is deleted)
- Request validation on Create/Update
- Centralized exception handling with structured error responses

---

## Project Structure

```
src
├── controller
├── dto
├── exception
├── model
├── repository
├── service
└── resources
```

---

## Architecture

```
Client
   │
   ▼
Controller
   │
   ▼
Request DTO (validated)
   │
   ▼
Service
   │
   ▼
Entity
   │
   ▼
Repository
   │
   ▼
MySQL Database
   │
   ▼
Entity
   │
   ▼
Response DTO
   │
   ▼
Client

Errors at any layer are caught by a Global Exception Handler
and returned as a structured ErrorResponse.
```

---

## DTOs

### Request DTOs

- `CreateJobRequest` — validated with `@NotBlank`, `@NotNull`, `@Positive`
- `UpDateJobRequest` — validated with `@NotBlank`, `@NotNull`, `@Positive`
- `CreateCompanyRequest` — validated with `@NotBlank`
- `UpdateCompanyRequest` — validated with `@NotNull`, `@Positive`, `@NotBlank`

### Response DTOs

- `AllJobResponse` — lightweight job summary (`jobId`, `jobTitle`, `companyName`, `salary`)
- `JobDetailResponse` — full job detail including company name and address
- `CompanyResponse` — company details with its list of associated job summaries (`AllJobResponse`)

The API communicates only through DTOs while entities remain internal to the application.

---

## Exception Handling

- `JobNotFoundException` — thrown when a job ID doesn't exist (get/update/delete)
- `CompanyNotFoundException` — thrown when a company ID doesn't exist
- `GlobalExceptionHandler` — `@ControllerAdvice` that maps exceptions to proper HTTP status codes
- `ErrorResponse` — consistent JSON error shape: `message`, `status`, `timestamp`

---

## Pagination

`GET /jobs` now accepts standard `Pageable` query params (`page`, `size`, `sort`), defaulting to page `0` with a size of `3`.

Example:
```
GET /jobs?page=0&size=5&sort=jobTitle,asc
```

---

## REST Endpoints

### Jobs

| Method | Endpoint | Description |
|---------|----------|-------------|
| GET | `/jobs` | Get all jobs (paginated, sorted, searchable by company name) |
| GET | `/jobs/{id}` | Get job by ID |
| POST | `/jobs` | Create new job (validated) |
| PUT | `/jobs` | Update job (validated) |
| DELETE | `/jobs/{id}` | Delete job |

### Companies

| Method | Endpoint | Description |
|---------|----------|-------------|
| GET | `/companies` | Get all companies with their jobs |
| GET | `/companies/{id}` | Get company by ID with its jobs |
| POST | `/companies` | Create new company (validated) |
| PUT | `/companies` | Update company (validated) |
| DELETE | `/companies/{id}` | Delete company (cascade-deletes its jobs) |

---

## Concepts Practiced

- REST API Design
- Layered Architecture
- Dependency Injection
- Spring MVC
- Spring Data JPA
- Hibernate
- DTO Pattern
- Object Mapping
- CRUD Operations
- Repository Pattern
- ResponseEntity
- MySQL Integration
- Bean Validation
- Global Exception Handling
- Pagination & Sorting
- JPA Entity Relationships (`@OneToMany` / `@ManyToOne`, `CascadeType.ALL`, `orphanRemoval`)

---

## Learning Journey

This project was developed incrementally:

- Java OOP
- REST APIs
- Spring Boot
- Spring Data JPA
- Hibernate
- MySQL
- DTO Pattern
- Validation
- Global Exception Handling
- Pagination & Sorting

Upcoming improvements:

- Entity Relationships
- Spring Security + JWT Authentication
- Docker
- Deployment

---

## Author

**Yuvraj Singh Rathore**

Computer Science Student | Backend Developer (Learning)
