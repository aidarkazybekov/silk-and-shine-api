# Silk & Shine Studio — API

Spring Boot REST API backend for the Silk & Shine Studio website.

## Tech Stack

- Java 21 LTS
- Spring Boot 3.4.3
- Spring Data JPA + Hibernate
- PostgreSQL 16
- Flyway migrations
- Spring Security + JWT
- AWS S3 SDK v2 (image uploads)
- Maven

## Quick Start

### Prerequisites

- Java 21+
- Maven 3.9+
- PostgreSQL 16 (or use Docker Compose)

### Run with Docker Compose

```bash
docker compose up -d
```

This starts PostgreSQL on port 5432 and the API on port 8080.

### Run locally (dev profile)

```bash
# Start PostgreSQL
docker compose up -d postgres

# Run the app
./mvnw spring-boot:run -Dspring-boot.run.profiles=dev
```

### First admin account

There is no default admin. When the database has none, the app creates one on start from:

| Variable | Meaning |
|----------|---------|
| `ADMIN_PASSWORD` | Required, at least 12 characters |
| `ADMIN_USERNAME` | Optional, `admin` by default |
| `ADMIN_EMAIL` | Optional |

Docker Compose reads them from a `.env` file, which Git ignores. Change the password after the
first login, then remove `ADMIN_PASSWORD`.

`V1__Admin_Users.sql` was edited to remove a public default password, so a database created
before that fails Flyway validation. For a local database, run `docker compose down -v` (this
deletes its data). To keep the data, run Flyway `repair` once; `V7` then deletes the default
admin if its password was never changed.

### Build

```bash
./mvnw clean package -DskipTests
```

### Run tests

```bash
./mvnw test
```

## API Documentation

See [docs/plans/2026-03-03-backend-design.md](docs/plans/2026-03-03-backend-design.md) for full API specification.

### Public Endpoints

| Method | Path | Purpose |
|--------|------|---------|
| POST | /api/contact | Submit contact form |
| GET | /api/services | List active services |
| GET | /api/testimonials | List active testimonials |
| GET | /api/content/{section} | Get CMS content |
| POST | /api/analytics/pageview | Track page view |

### Admin Endpoints (JWT required)

- `/api/admin/auth/*` — Authentication
- `/api/admin/contacts/*` — Contact management
- `/api/admin/services/*` — Service CRUD
- `/api/admin/testimonials/*` — Testimonial CRUD
- `/api/admin/content/*` — CMS content management
- `/api/admin/stats/*` — Analytics
