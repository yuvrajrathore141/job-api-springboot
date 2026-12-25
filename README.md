# Job API - Spring Boot REST API

A RESTful Job Portal backend built with **Spring Boot**, **Spring Data JPA**, **Hibernate**, and **MySQL**. Started as an in-memory CRUD app and progressively refactored into a layered, database-backed API with relational entity mappings, DTOs, validation, pagination, and centralized exception handling.

---

## Tech Stack

- Java 17
- Spring Boot 4
- Spring Web MVC
- Spring Data JPA & Hibernate
- MySQL 8
- Jakarta Bean Validation
- Maven

---

## Domain Model & Entity Relationships

```text
Company (1) ──────< (N) Job (1) ──────< (N) Application
```

- **Company ↔ Job**: One `Company` can have multiple `Job`s (`@OneToMany(mappedBy = "company", cascade = CascadeType.ALL, orphanRemoval = true)`). Each `Job` belongs to one `Company` (`@ManyToOne`, foreign key `company_id`). Deleting a company cascade-deletes its jobs.
- **Job ↔ Application**: One `Job` can have multiple `Application`s (`@OneToMany(mappedBy = "job", cascade = CascadeType.ALL, orphanRemoval = true)`). Each `Application` belongs to one `Job` (`@ManyToOne`, foreign key `job_id`). Deleting a job cascade-deletes its applications.

---

## Implemented Features

- **Company Management**: Create, read all, read by ID, update, and delete companies (with associated job summaries).
- **Job Management**: Create, read all (with pagination, sorting, and company-name search), read by ID, update, and delete jobs.
- **Application Management**: Apply to a job (`APPLIED`), list all applications, filter applications by job, update application status (`APPLIED`, `REVIEWING`, `SHORTLISTED`, `REJECTED`), and withdraw/delete applications.
- **Request Validation**: Input validation on all create/update DTOs using Jakarta Bean Validation.
- **Global Exception Handling**: Consistent JSON error responses via `@ControllerAdvice`.

---

## Project Structure

```text
src/main/java/com/yuvraj/jobapi/
├── controller/
│   ├── ApplicationController.java
│   ├── CompanyController.java
│   └── JobController.java
├── dto/
│   ├── AllJobResponse.java
│   ├── ApplicationResponse.java
│   ├── CompanyResponse.java
│   ├── CreateApplicationRequest.java
│   ├── CreateCompanyRequest.java
│   ├── CreateJobRequest.java
│   ├── JobDetailResponse.java
│   ├── UpdateApplicationStatusRequest.java
│   ├── UpdateCompanyRequest.java
│   └── UpDateJobRequest.java
├── exception/
│   ├── ApplicationNotFoundException.java
│   ├── CompanyNotFoundException.java
│   ├── ErrorResponse.java
│   ├── GlobalExceptionHandler.java
│   └── JobNotFoundException.java
├── model/
│   ├── Application.java
│   ├── ApplicationStatus.java
│   ├── Company.java
│   └── Job.java
├── repository/
│   ├── ApplicationRepository.java
│   ├── CompanyRepository.java
│   └── JobRepository.java
└── service/
    ├── ApplicationService.java
    ├── CompanyService.java
    └── JobService.java
```

---

## Architecture

```text
Client
   │
   ▼
Controller (REST Endpoints + @Valid)
   │
   ▼
Request DTO ──► Service (Business Logic & Mapping) ──► Entity ──► Repository (Spring Data JPA) ──► MySQL
                                                                                                    │
Client ◄── Response DTO ◄── Service ◄── Entity ◄── Repository ◄─────────────────────────────────────┘

Not-found exceptions are caught by GlobalExceptionHandler and returned as a structured ErrorResponse.
```

---

## DTOs

### Request DTOs
- `CreateCompanyRequest` / `UpdateCompanyRequest` — validated with `@NotBlank`, `@NotNull`, `@Positive`
- `CreateJobRequest` / `UpDateJobRequest` — validated with `@NotBlank`, `@NotNull`, `@Positive`
- `CreateApplicationRequest` — validated with `@NotBlank`, `@Email`, `@NotNull`, `@Positive`
- `UpdateApplicationStatusRequest` — validated with `@NotNull` (`ApplicationStatus` enum)

### Response DTOs
- `CompanyResponse` — company details with its list of `AllJobResponse` summaries
- `AllJobResponse` — lightweight job summary (`jobId`, `jobTitle`, `companyName`, `salary`)
- `JobDetailResponse` — full job detail including company name and address
- `ApplicationResponse` — application details (`applicationId`, `applicantName`, `applicantEmail`, `status`, `appliedAt`, `jobId`, `jobTitle`, `companyName`)

---

## Exception Handling

- `CompanyNotFoundException` — thrown when a company ID does not exist (`404 Not Found`)
- `JobNotFoundException` — thrown when a job ID does not exist (`404 Not Found`)
- `ApplicationNotFoundException` — thrown when an application ID does not exist (`404 Not Found`)
- `GlobalExceptionHandler` — `@ControllerAdvice` mapping custom exceptions to HTTP status codes
- `ErrorResponse` — structured JSON error payload: `message`, `status`, `timestamp`

---

## REST Endpoints

### Companies (`/companies`)

| Method | Endpoint | Description |
| :--- | :--- | :--- |
| `GET` | `/companies` | Get all companies with their jobs |
| `GET` | `/companies/{id}` | Get company by ID with its jobs |
| `POST` | `/companies` | Create a new company |
| `PUT` | `/companies` | Update an existing company |
| `DELETE` | `/companies/{id}` | Delete a company (cascade-deletes its jobs) |

### Jobs (`/jobs`)

| Method | Endpoint | Description |
| :--- | :--- | :--- |
| `GET` | `/jobs` | Get all jobs (paginated, sorted, searchable by company name) |
| `GET` | `/jobs/{id}` | Get job details by ID |
| `POST` | `/jobs` | Create a new job linked to a company |
| `PUT` | `/jobs` | Update an existing job |
| `DELETE` | `/jobs/{id}` | Delete a job (cascade-deletes its applications) |

**Pagination, Sorting & Search Query Params (`GET /jobs`):**
- `PageNumber` (default `1`)
- `PageSize` (default `5`)
- `sortBy` (default `jobId`)
- `sortDir` (`ASC` or `DESC`, default `ASC`)
- `search` (optional filter by company name, case-insensitive)

Example:
```text
GET /jobs?PageNumber=1&PageSize=5&sortBy=salary&sortDir=DESC&search=acme
```

### Applications (`/applications`)

| Method | Endpoint | Description |
| :--- | :--- | :--- |
| `POST` | `/applications` | Submit a job application (defaults to `APPLIED`) |
| `GET` | `/applications` | Get all applications |
| `GET` | `/applications/{id}` | Get application by ID |
| `GET` | `/applications/job/{jobId}` | Get all applications for a specific job |
| `PATCH` | `/applications/{id}/status` | Update application status |
| `DELETE` | `/applications/{id}` | Delete/withdraw an application |

---

## Learning Roadmap

### Completed
- Java OOP & REST API Fundamentals
- Layered Architecture & Constructor-Based Dependency Injection
- Spring Data JPA, Hibernate & MySQL Integration
- DTO Pattern & Bean Validation
- Global Exception Handling
- Pagination, Sorting & Filtering
- Entity Relationships (`Company ↔ Job ↔ Application`)

### Upcoming
- Spring Security & JWT Authentication
- Docker & Docker Compose
- Production Configuration & Deployment

---

## Author

**Yuvraj Singh Rathore**  
Computer Science Student | Backend Developer (Learning)
