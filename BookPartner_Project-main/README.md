# 📚 BookPartner Project — BookStore Management System

A full-stack **BookStore management system** built as a collaborative team project (Capgemini training sprint), modeled on the classic **`pubs`** sample database (the same schema historically shipped with Microsoft SQL Server). The system tracks publishers, authors, book titles, retail stores, sales, employees, jobs, and royalty/discount structures.

The project is split into two independently runnable Spring Boot applications:

| Module | Role | Port | Tech |
|---|---|---|---|
| **`Book-Partner/BookStore`** | REST API backend | `8085` | Spring Boot, Spring Data REST, Spring Data JPA, MySQL |
| **`Book-Partner-Frontend/bookstore-frontend`** | Server-rendered web UI | `8086` | Spring Boot, Spring MVC, Thymeleaf, Bootstrap 5 |

The frontend has **no direct database access** — it calls the backend's REST API over HTTP (via `RestTemplate`) and renders the results as HTML pages.

```
┌─────────────────────┐        HTTP (REST/JSON)         ┌──────────────────────────┐        JDBC          ┌─────────────┐
│  bookstore-frontend │  ───────────────────────────▶  │        BookStore         |   ────────────────▶  │    MySQL    │
│  (Thymeleaf UI)     │  ◀───────────────────────────  │ (Spring Data REST API)   │   ◀────────────────  │  pubs DB    │
│  localhost:8086     │                                 │    localhost:8085/api    │                      └─────────────┘
└─────────────────────┘                                 └──────────────────────────┘
```


## Demo Video

https://github.com/user-attachments/assets/f031ad9a-ed20-46da-b824-e6fcb636bc89

---

## Table of Contents

- [Project Structure](#project-structure)
- [Tech Stack](#tech-stack)
- [Database Schema](#database-schema)
- [Backend — BookStore API](#backend--bookstore-api)
  - [How Spring Data REST works here](#how-spring-data-rest-works-here)
  - [Entities & Endpoints](#entities--endpoints)
  - [Validation & Business Rules](#validation--business-rules)
  - [Error Handling](#error-handling)
  - [API Documentation (Swagger)](#api-documentation-swagger)
- [Frontend — BookStore Portal](#frontend--bookstore-portal)
  - [Pages & Modules](#pages--modules)
  - [How the Frontend Talks to the Backend](#how-the-frontend-talks-to-the-backend)
- [Getting Started](#getting-started)
  - [Prerequisites](#prerequisites)
  - [1. Set up the database](#1-set-up-the-database)
  - [2. Run the backend](#2-run-the-backend)
  - [3. Run the frontend](#3-run-the-frontend)
- [Configuration Reference](#configuration-reference)
- [Team & Module Ownership](#team--module-ownership)
- [Notes & Known Limitations](#notes--known-limitations)

---

## Project Structure

```
BookPartner_Project/
├── Book-Partner/
│   └── BookStore/                       # Backend — REST API
│       ├── src/main/java/com/cg/
│       │   ├── BookStoreApplication.java
│       │   ├── config/
│       │   │   ├── RepositoryConfig.java     # Spring Data REST + CORS config
│       │   │   └── ValidationConfig.java
│       │   ├── entity/                       # JPA entities (one per pubs table)
│       │   ├── repository/                   # Spring Data REST repositories
│       │   ├── projection/                   # REST response projections (hide internal FKs)
│       │   ├── handler/                       # RepositoryEventHandlers (pre-save validation)
│       │   └── exception/                     # Custom exceptions + GlobalExceptionHandler
│       └── src/main/resources/application.properties
│
├── Book-Partner-Frontend/
│   └── bookstore-frontend/               # Frontend — Thymeleaf UI
│       ├── src/main/java/com/cg/frontend/
│       │   ├── BookStoreFrontendApplication.java
│       │   ├── config/AppConfig.java          # RestTemplate bean
│       │   ├── controller/                    # One controller per module/page
│       │   ├── service/                        # Talks to backend REST API
│       │   └── dto/                             # Plain DTOs used by the UI
│       └── src/main/resources/
│           ├── application.properties
│           ├── static/css/style.css
│           └── templates/                       # Thymeleaf HTML pages
│               ├── index.html                   # Home / team landing page
│               ├── fragments/ (navbar, footer)
│               ├── authors/, employees/, publishers/, stores/, titles/
│
└── Database/
    ├── pubs.sql          # Schema (DDL) for the pubs database
    ├── pubs_data.sql     # Seed data for pubs
    ├── pubs_test.sql     # Schema for a test/staging copy
    └── pubs_test_data.sql
```

---

## Tech Stack

**Backend**
- Java 17
- Spring Boot 3.2.5
- Spring Data JPA (Hibernate) — ORM over MySQL
- **Spring Data REST** — auto-generates CRUD REST endpoints straight from repository interfaces (no hand-written controllers needed for basic CRUD)
- Spring Boot Validation (Jakarta Bean Validation — `@NotBlank`, `@Size`, `@Pattern`, `@Min`/`@Max`, custom `@AssertTrue`, etc.)
- springdoc-openapi (Swagger UI)
- MySQL Connector/J
- Maven

**Frontend**
- Java 17
- Spring Boot 3.2.5
- Spring MVC (`@Controller`, server-side rendering)
- Thymeleaf templating
- `RestTemplate` for backend HTTP calls
- Bootstrap 5 + Bootstrap Icons (via CDN)

**Database**
- MySQL, using the classic **`pubs`** schema (publishers, authors, titles, titleauthor, stores, sales, discounts, roysched, employee, jobs)

---

## Database Schema

The `Database/` folder contains the DDL and seed data for the `pubs` schema. Core tables and relationships:

- **`publishers`** (`pub_id` PK) — publishing houses
- **`authors`** (`au_id` PK, format `999-99-9999`) — writers
- **`titles`** (`title_id` PK) — books; FK → `publishers.pub_id`
- **`titleauthor`** (composite PK `au_id` + `title_id`) — many-to-many join between authors and titles, carries `au_ord` (author order) and `royaltyper` (royalty share)
- **`roysched`** — tiered royalty schedule per title (`lorange`/`hirange`/`royalty`); FK → `titles.title_id`
- **`stores`** (`stor_id` PK) — retail bookstores
- **`sales`** (composite PK `stor_id` + `ord_num` + `title_id`) — orders placed by stores for titles
- **`discounts`** (`discounttype` PK) — discount rules, optionally scoped to a specific store
- **`jobs`** (`job_id` PK) — job titles with a valid `min_lvl`/`max_lvl` range
- **`employee`** (`emp_id` PK, format like `ABC12345F`) — staff; FK → `jobs.job_id` and `publishers.pub_id`

Two parallel copies of the schema are provided — `pubs` (main) and `pubs_test` (isolated copy for testing) — each with a matching data file.

---

## Backend — BookStore API

### How Spring Data REST works here

Instead of hand-writing `@RestController` classes for basic CRUD, the backend extends `PagingAndSortingRepository`/`CrudRepository`/`JpaRepository` interfaces and annotates them with `@RepositoryRestResource`. Spring Data REST inspects these interfaces at startup and **automatically generates a full HATEOAS-style REST API** — list (paginated), get-by-id, create, update, and (selectively) delete — for every entity, without a service or controller layer.

Key building blocks:

- **`RepositoryConfig`** (`config/RepositoryConfig.java`)
  - Exposes internal entity IDs in JSON responses (`exposeIdsFor(...)`) for `Author`, `TitleAuthor`, `Publisher`, `Employee` — normally Spring Data REST hides raw IDs.
  - Explicitly **disables `DELETE`** on `Author` and `TitleAuthor` endpoints (both collection and item level).
  - Configures CORS on `/api/**` so the separate frontend app (running on a different port) is allowed to call it.

- **Projections** (`projection/`) — `StoreProjection`, `SalesProjection`, `DiscountProjection`, `TitleAuthorProjection` reshape the default JSON so that internal foreign-key columns (e.g. raw `stor_id`/`title_id`) are hidden from list views and only business-meaningful fields are shown.

- **Repository Event Handlers** (`handler/EmployeeEventHandler.java`) — `@RepositoryEventHandler` classes hook into the `@HandleBeforeCreate`/`@HandleBeforeSave` lifecycle so that referential-integrity and business-rule checks run **before** Spring Data REST persists anything. For `Employee`, this means:
  - Rejects duplicate `emp_id` on create.
  - Verifies the given `jobId` exists in `jobs` (else `InvalidJobIdException`).
  - Verifies the given `pubId` exists in `publishers` (else `InvalidPublisherIdException`).
  - Verifies `jobLvl` falls within the `min_lvl`/`max_lvl` range defined for that job (else `InvalidJobLevelException`).
  - Runs a safety-net existence check so a `PATCH` against a non-existent `emp_id` fails cleanly with `EmployeeNotFoundException` instead of a raw SQL error.

### Entities & Endpoints

All endpoints are served under the base path **`/api`** (`spring.data.rest.base-path=/api`), on port **8085**.

| Entity | Path | Notable custom finders (`/search/...`) | Delete allowed? |
|---|---|---|---|
| `Title` | `/api/titles` | `findByType?type=`, `findByPublisherPubId?pubId=` | Yes (default) |
| `Author` | `/api/authors` | `findByCity?city=`, `findByState?state=` | **No** (disabled) |
| `Publisher` | `/api/publishers` | `findByCity?city=`, `findByState?state=`, `findByCountry?country=` | Yes (default) |
| `Store` | `/api/stores` | `findByState?state=`, `findByCity?city=` | **No** (disabled via `@RestResource(exported = false)`) |
| `Sales` | `/api/sales` | `findByStorId?storId=`, `findByTitleId?titleId=` | **No** (disabled) |
| `Employee` | `/api/employees` | `findByLname?lname=`, `findByPubId?pubId=`, `findByJobId?jobId=` | Yes (default) |
| `Job` | `/api/jobs` | `findByMinLvlLessThanEqual?lvl=`, `findByMaxLvlGreaterThanEqual?lvl=`, `findByJobDescIgnoreCase?jobDesc=` | Yes (default) |
| `Discount` | `/api/discounts` | `findByStorId?storId=`, `findByDiscounttype?discounttype=` | **No** (disabled) |
| `RoySched` | `/api/royscheds` | `findByTitleTitleId?titleId=`, `findByRoyaltyGreaterThanEqual?royalty=` | Yes (default) |
| `TitleAuthor` | `/api/titleauthors` | `findByAuId?auId=`, `findByTitleId?titleId=` | **No** (disabled) |

For every entity, Spring Data REST also exposes the standard set:
```
GET    /api/{resource}              → paginated list
GET    /api/{resource}/{id}         → single record
POST   /api/{resource}              → create
PUT    /api/{resource}/{id}         → full update
PATCH  /api/{resource}/{id}         → partial update
```
Pagination, sorting (`?sort=field,asc`) and page size (`?size=`, `?page=`) work out of the box via `PagingAndSortingRepository`.

Relating entities via REST is done by posting the related resource's URI, e.g. creating a `Title` linked to a publisher:
```json
POST /api/titles
{
  "titleId": "BU1111",
  "title": "New Business Book",
  "type": "business",
  "publisher": "http://localhost:8085/api/publishers/1389",
  "price": 19.99,
  "pubdate": "2026-01-01T00:00:00"
}
```

### Validation & Business Rules

Validation is layered:

1. **Field-level (Jakarta Bean Validation)** on every entity — e.g.:
   - `Author.auId` must match `999-99-9999`.
   - `Author.zip` must be exactly 5 digits.
   - `Employee.empId` must match `ABC12345F`-style patterns.
   - `Title.price`/`advance` cannot be negative; `royalty`/`ytdSales` cannot be negative.
   - `RoySched` has a custom `@AssertTrue` rule (`isRangeValid`) ensuring `lorange <= hirange`.
   - `Discount`, `Store`, `Sales`, `Job`, `Publisher` all enforce required fields and max lengths matching the original `pubs` column widths.
2. **Referential-integrity checks before save**, via `RepositoryEventHandler` (currently implemented for `Employee`, checking `jobId`/`pubId` foreign keys and job-level ranges) — this converts what would otherwise be a raw SQL foreign-key error into a clean `400 Bad Request` with a helpful message.
3. **Database constraints** as the last line of defense (unique keys, foreign keys, `NOT NULL`), caught and translated by the exception handler.

### Error Handling

`exception/GlobalExceptionHandler.java` is a single `@RestControllerAdvice` that intercepts every exception thrown anywhere in the app and converts it into a **consistent JSON error shape**:

```json
{
  "timestamp": "2026-07-06T10:15:30",
  "status": 400,
  "error": "Validation Failed",
  "message": "One or more fields are invalid",
  "validationErrors": [
    "auId: Author ID must be in format: 999-99-9999"
  ]
}
```

It covers, among others:
- `400` — bean validation failures, constraint violations, malformed JSON, illegal arguments, invalid job/publisher IDs, invalid job level, database constraint violations (further sub-classified into *duplicate record*, *foreign key violation*, *null constraint violation*)
- `401` — custom `UnauthorizedException`
- `404` — generic `ResourceNotFoundException`, Spring Data REST's own not-found, and entity-specific not-found exceptions (`TitleNotFoundException`, `StoreNotFoundException`, `EmployeeNotFoundException`, `DiscountNotFoundException`, `SalesNotFoundException`, `RoySchedNotFoundException`)

This means API consumers (including the frontend) always get predictable, well-structured error responses instead of stack traces or generic 500s.

### API Documentation (Swagger)

The backend includes `springdoc-openapi-starter-webmvc-ui`. Once the backend is running, interactive API docs are available at:

- Swagger UI: `http://localhost:8085/swagger-ui.html` (or `/swagger-ui/index.html`)
- Raw OpenAPI spec: `http://localhost:8085/v3/api-docs`

---

## Frontend — BookStore Portal

The frontend is a classic server-rendered Spring MVC + Thymeleaf app — no JavaScript framework, no direct DB connection. It has **zero business logic of its own for CRUD**: every screen simply calls the backend API via `RestTemplate` inside a `service/` class and maps the JSON response into a `dto/` object for the Thymeleaf template.

### Pages & Modules

The home page (`index.html`) is a "team landing page" — each card links to the module owned by a different contributor:

| Module | Route | Capabilities in the UI |
|---|---|---|
| **Authors** | `/authors` | Paginated list with search, view author detail, see which titles they've written (via `titleauthor`) |
| **Publishers** | `/publishers` | Paginated list with search, publisher detail page showing titles published under them |
| **Titles** | `/titles` | Paginated list with search, create a title (with author linking + royalty schedule rows in one form), title detail page with royalty-schedule table (view/add/update tiers) |
| **Stores** | `/stores` | Paginated list with field-based search (by state/city), store detail page showing that store's sales and applicable discounts, create/update store |
| **Employees** | `/employees` | Paginated list with search, employee detail, create/update employee (job + publisher assignment, validated against `jobs`/`publishers`) |

Shared UI pieces live in `templates/fragments/` — a Bootstrap navbar (`navbar.html`) highlighting the active section, and a `footer.html`.

### How the Frontend Talks to the Backend

- `config/AppConfig.java` defines a single shared `RestTemplate` bean.
- `application.properties` on the frontend points at the backend:
  ```properties
  backend.base-url=http://localhost:8085/api
  ```
- Each `service/` class (e.g. `TitleService`, `StoreService`, `EmployeeService`) builds URLs off that base, calls the appropriate Spring Data REST endpoint (including the custom `/search/...` finders), and maps the HAL/JSON payload into simple `dto/` classes the templates can render.
- `controller/` classes are thin — they read query params (page, size, search), delegate to the matching `service`, and pick which Thymeleaf template to render (`return "titles/list"`, etc.). Create/update actions post form data, forward it to the backend, and redirect back to the list/detail page with a flash success/error message.

---

## Getting Started

### Prerequisites

- Java 17+ (JDK)
- Maven (or use the included `mvnw` wrapper in the backend module)
- MySQL Server running locally (or reachable) on port 3306

### 1. Set up the database

```bash
mysql -u root -p < Database/pubs.sql
mysql -u root -p < Database/pubs_data.sql

# optional — isolated copy for testing
mysql -u root -p < Database/pubs_test.sql
mysql -u root -p < Database/pubs_test_data.sql
```

This creates the `pubs` database and populates it with sample publishers, authors, titles, stores, sales, employees, jobs, discounts, and royalty schedules.

### 2. Run the backend

Update `Book-Partner/BookStore/src/main/resources/application.properties` if your MySQL credentials differ from the defaults (`root` / `admin`):

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/pubs
spring.datasource.username=root
spring.datasource.password=admin
```

Then start it:

```bash
cd Book-Partner/BookStore
./mvnw spring-boot:run
```

The API will be live at `http://localhost:8085/api` (Swagger UI at `http://localhost:8085/swagger-ui.html`).

### 3. Run the frontend

In a separate terminal:

```bash
cd Book-Partner-Frontend/bookstore-frontend
./mvnw spring-boot:run
```

Then open **`http://localhost:8086`** in your browser. Make sure the backend (step 2) is already running, since the frontend has no data of its own.

---

## Configuration Reference

**Backend** — `Book-Partner/BookStore/src/main/resources/application.properties`

| Property | Purpose |
|---|---|
| `spring.datasource.url/username/password` | MySQL connection |
| `spring.jpa.hibernate.ddl-auto=none` | Hibernate will **not** auto-create/alter tables — schema is managed manually via `Database/*.sql` |
| `spring.jpa.show-sql=true` | Logs generated SQL (useful for debugging) |
| `spring.data.rest.base-path=/api` | All REST endpoints are prefixed with `/api` |
| `server.port=8085` | Backend port |

**Frontend** — `Book-Partner-Frontend/bookstore-frontend/src/main/resources/application.properties`

| Property | Purpose |
|---|---|
| `server.port=8086` | Frontend port |
| `spring.thymeleaf.cache=false` | Templates reload without restart (dev-friendly) |
| `backend.base-url=http://localhost:8085/api` | Where the frontend looks for the backend API |

---

## Team & Module Ownership

This was built as a multi-contributor sprint project; the home page reflects module ownership directly in the UI:

| Contributor | Module |
|---|---|
| Shubham | Authors |
| Kartik | Publishers |
| Tanmay | Titles |
| Amritansu | Stores |
| Swati | Employees |

Code comments throughout the backend (e.g. in `Title.java`, `Sales.java`, `TitleRepository.java`) reference this ownership model directly — for instance, noting which FK relationships were temporarily stubbed out pending another contributor's pull request.

---

## Notes & Known Limitations

- `spring.jpa.hibernate.ddl-auto=none` means the database schema must be created manually from the `Database/` SQL scripts before first run — Hibernate will not generate tables for you.
- Delete operations are intentionally disabled at the REST layer for `Author`, `TitleAuthor`, `Store`, `Sales`, and `Discount` — these are treated as records that should be corrected via update, not removed, to preserve referential integrity across the `pubs` schema.
- The frontend's search UX varies slightly per module (some use a single free-text `search` param mapped to a derived query, others like Stores use an explicit `searchField`/`searchValue` pair) — check the corresponding `Controller` class for the exact parameters supported.
- CORS is currently opened to all origins (`allowedOrigins("*")`) on `/api/**` for local development; this should be restricted to the actual frontend origin before any production deployment.
- Credentials in `application.properties` (DB username/password) are placeholders for local development and should be externalized (env vars / secrets manager) before deploying anywhere shared.﻿# BookPartner_Project
