# Backend Design: Silk & Shine Studio

**Date:** 2026-03-03
**Status:** Approved

---

## Overview

Spring Boot REST API backend + Angular admin panel for the Silk & Shine Studio website — a professional furniture and carpet dry cleaning service in Los Angeles, CA.

The backend serves two audiences:
1. **Public visitors** — submit contact forms, view services/testimonials (fetched dynamically)
2. **Business owner (admin)** — manage contact submissions, edit all site content (CMS), view analytics

## Architecture

Monolith API approach — single Spring Boot application serving all REST endpoints.

```
┌─────────────────┐     ┌────────────────────┐     ┌────────────┐
│  Static Frontend │────▶│  Spring Boot API    │────▶│ PostgreSQL │
│  (nginx)         │     │  (Java 21, SB 3.4) │     │ 16         │
└─────────────────┘     │                    │     └────────────┘
┌─────────────────┐     │  - Auth (JWT)      │
│  Angular Admin   │────▶│  - Contact mgmt    │────▶ AWS S3 / GCS
│  Panel (SPA)     │     │  - CMS (full site) │     (image uploads)
└─────────────────┘     │  - Analytics       │
                        └────────────────────┘
```

## Tech Stack

| Component | Technology |
|---|---|
| Backend runtime | Java 21 LTS |
| Backend framework | Spring Boot 3.4.x |
| ORM | Spring Data JPA + Hibernate |
| DB migrations | Flyway |
| Auth | Spring Security + JWT (jjwt) |
| Validation | Spring Validation (jakarta.validation) |
| Image storage | AWS S3 SDK v2 (or GCS) |
| Database | PostgreSQL 16 |
| Admin panel | Angular 19 + Angular Material + ng2-charts |
| Build (backend) | Maven |
| Build (admin) | npm / Angular CLI |
| Containers | Docker + Docker Compose |
| Orchestration | Kubernetes |

## Project Structure

```
silk-and-shine-studio/
├── backend/                          # Spring Boot API
│   ├── pom.xml
│   ├── Dockerfile
│   ├── src/main/java/com/silkandshine/
│   │   ├── SilkAndShineApplication.java
│   │   ├── config/
│   │   │   ├── SecurityConfig.java
│   │   │   ├── CorsConfig.java
│   │   │   ├── S3Config.java
│   │   │   └── WebConfig.java
│   │   ├── auth/
│   │   │   ├── controller/AuthController.java
│   │   │   ├── service/AuthService.java
│   │   │   ├── service/JwtService.java
│   │   │   ├── model/AdminUser.java
│   │   │   └── dto/LoginRequest.java, LoginResponse.java
│   │   ├── contact/
│   │   │   ├── controller/ContactController.java
│   │   │   ├── service/ContactService.java
│   │   │   ├── repository/ContactRepository.java
│   │   │   ├── model/ContactSubmission.java
│   │   │   └── dto/ContactRequest.java
│   │   ├── cms/
│   │   │   ├── controller/CmsController.java
│   │   │   ├── service/CmsService.java
│   │   │   ├── service/ImageUploadService.java
│   │   │   ├── repository/ServiceItemRepository.java
│   │   │   ├── repository/TestimonialRepository.java
│   │   │   ├── repository/SiteContentRepository.java
│   │   │   ├── model/ServiceItem.java
│   │   │   ├── model/Testimonial.java
│   │   │   ├── model/SiteContent.java
│   │   │   └── dto/...
│   │   ├── analytics/
│   │   │   ├── controller/AnalyticsController.java
│   │   │   ├── service/AnalyticsService.java
│   │   │   ├── repository/PageViewRepository.java
│   │   │   └── model/PageView.java
│   │   └── common/
│   │       ├── exception/GlobalExceptionHandler.java
│   │       └── dto/ErrorResponse.java
│   ├── src/main/resources/
│   │   ├── application.yml
│   │   ├── application-dev.yml
│   │   ├── application-prod.yml
│   │   └── db/migration/
│   │       ├── V1__init_schema.sql
│   │       └── V2__seed_data.sql
│   └── src/test/java/com/silkandshine/
├── admin-panel/                      # Angular SPA
│   ├── package.json
│   ├── angular.json
│   ├── Dockerfile
│   └── src/app/
│       ├── core/                     # Auth guard, interceptors, services
│       ├── features/
│       │   ├── dashboard/            # Stats overview
│       │   ├── contacts/             # Contact submissions management
│       │   ├── cms/                  # Edit site content (tabbed)
│       │   └── login/
│       └── shared/                   # Shared components
├── frontend/                         # Existing static site (moved here)
│   ├── index.html
│   ├── css/ js/ img/
│   └── ...
├── k8s/                              # Kubernetes manifests
│   ├── namespace.yml
│   ├── backend-deployment.yml
│   ├── backend-service.yml
│   ├── admin-deployment.yml
│   ├── admin-service.yml
│   ├── frontend-deployment.yml
│   ├── frontend-service.yml
│   ├── postgres-statefulset.yml
│   ├── postgres-service.yml
│   ├── postgres-pvc.yml
│   ├── ingress.yml
│   ├── configmap.yml
│   └── secrets.yml
├── docker-compose.yml                # Local dev
└── docker-compose.prod.yml
```

## Database Schema

### admin_users

| Column | Type | Constraints |
|---|---|---|
| id | BIGSERIAL | PRIMARY KEY |
| username | VARCHAR(50) | UNIQUE NOT NULL |
| password_hash | VARCHAR(255) | NOT NULL (BCrypt) |
| email | VARCHAR(255) | |
| created_at | TIMESTAMP | DEFAULT NOW() |

### contact_submissions

| Column | Type | Constraints |
|---|---|---|
| id | BIGSERIAL | PRIMARY KEY |
| name | VARCHAR(100) | NOT NULL |
| email | VARCHAR(255) | NOT NULL |
| phone | VARCHAR(20) | NOT NULL |
| message | TEXT | NOT NULL |
| status | VARCHAR(20) | DEFAULT 'NEW' (NEW/READ/REPLIED/ARCHIVED) |
| admin_notes | TEXT | nullable |
| created_at | TIMESTAMP | DEFAULT NOW() |
| updated_at | TIMESTAMP | |

### service_items

| Column | Type | Constraints |
|---|---|---|
| id | BIGSERIAL | PRIMARY KEY |
| title | VARCHAR(100) | NOT NULL |
| price_min | DECIMAL(10,2) | NOT NULL |
| price_max | DECIMAL(10,2) | NOT NULL |
| duration | VARCHAR(50) | |
| description | VARCHAR(500) | |
| sort_order | INT | DEFAULT 0 |
| active | BOOLEAN | DEFAULT true |
| created_at | TIMESTAMP | DEFAULT NOW() |
| updated_at | TIMESTAMP | |

### testimonials

| Column | Type | Constraints |
|---|---|---|
| id | BIGSERIAL | PRIMARY KEY |
| author_name | VARCHAR(100) | NOT NULL |
| author_location | VARCHAR(100) | |
| text | TEXT | NOT NULL |
| active | BOOLEAN | DEFAULT true |
| sort_order | INT | DEFAULT 0 |
| created_at | TIMESTAMP | DEFAULT NOW() |

### site_content

Key-value CMS store for editable text and image URLs.

| Column | Type | Constraints |
|---|---|---|
| id | BIGSERIAL | PRIMARY KEY |
| section | VARCHAR(50) | NOT NULL (hero/about/footer/contact_info) |
| content_key | VARCHAR(100) | NOT NULL |
| content_value | TEXT | |
| content_type | VARCHAR(20) | text/html/image_url |
| updated_at | TIMESTAMP | |

UNIQUE constraint on (section, content_key).

Seed data example:
- hero / hero_title / "Professional Furniture and Carpet Cleaning in Los Angeles"
- hero / hero_subtitle / "Expert dry cleaning for furniture and carpets..."
- about / about_image / "https://s3.../about-photo.jpg" (type: image_url)
- footer / copyright_text / "2026 Silk & Shine Studio. All Rights Reserved."

### page_views

| Column | Type | Constraints |
|---|---|---|
| id | BIGSERIAL | PRIMARY KEY |
| page_path | VARCHAR(255) | |
| referrer | VARCHAR(500) | |
| user_agent | VARCHAR(500) | |
| ip_hash | VARCHAR(64) | SHA-256 hashed IP (privacy-safe) |
| session_id | VARCHAR(100) | |
| created_at | TIMESTAMP | DEFAULT NOW() |

## API Endpoints

### Public (no auth required)

| Method | Path | Purpose |
|---|---|---|
| POST | /api/contact | Submit contact form |
| GET | /api/services | List active services (sorted by sort_order) |
| GET | /api/testimonials | List active testimonials |
| GET | /api/content/{section} | Get CMS content for a section |
| GET | /api/content | Get all CMS content |
| POST | /api/analytics/pageview | Track a page view |

### Admin - Auth

| Method | Path | Purpose |
|---|---|---|
| POST | /api/admin/auth/login | Login, returns JWT |
| POST | /api/admin/auth/refresh | Refresh JWT token |
| GET | /api/admin/auth/me | Get current admin info |

### Admin - Contact Management

| Method | Path | Purpose |
|---|---|---|
| GET | /api/admin/contacts | List all (paginated, filterable by status) |
| GET | /api/admin/contacts/{id} | Get single submission |
| PATCH | /api/admin/contacts/{id}/status | Update status |
| PATCH | /api/admin/contacts/{id}/notes | Add admin notes |
| DELETE | /api/admin/contacts/{id} | Delete |

### Admin - CMS: Services

| Method | Path | Purpose |
|---|---|---|
| GET | /api/admin/services | List all (including inactive) |
| POST | /api/admin/services | Create |
| PUT | /api/admin/services/{id} | Update |
| DELETE | /api/admin/services/{id} | Delete |
| PATCH | /api/admin/services/reorder | Reorder |

### Admin - CMS: Testimonials

| Method | Path | Purpose |
|---|---|---|
| GET | /api/admin/testimonials | List all (including inactive) |
| POST | /api/admin/testimonials | Create |
| PUT | /api/admin/testimonials/{id} | Update |
| DELETE | /api/admin/testimonials/{id} | Delete |

### Admin - CMS: Site Content

| Method | Path | Purpose |
|---|---|---|
| GET | /api/admin/content | Get all editable content |
| PUT | /api/admin/content/{section} | Batch update section content |
| POST | /api/admin/content/upload | Upload image, returns S3 URL |

### Admin - Analytics

| Method | Path | Purpose |
|---|---|---|
| GET | /api/admin/stats/overview | Dashboard overview numbers |
| GET | /api/admin/stats/contacts | Contact submission trends |
| GET | /api/admin/stats/pageviews | Page view + unique visitor trends |
| GET | /api/admin/stats/popular-services | Most popular services |

## Validation Rules

Contact form (POST /api/contact):
- name: required, 2-100 characters
- email: required, valid email format
- phone: required, valid phone pattern
- message: required, 10-2000 characters
- Rate limit: 5 submissions per IP per hour

## Security

- JWT-based authentication with access + refresh tokens
- BCrypt password hashing
- CORS configured per environment (dev: localhost origins, prod: domain)
- Rate limiting on contact form submissions
- Input validation on all endpoints
- SQL injection prevention via JPA parameterized queries

## Error Response Format

```json
{
  "status": 400,
  "error": "Validation failed",
  "message": "Invalid input",
  "errors": {
    "email": "must be a valid email address",
    "name": "must be between 2 and 100 characters"
  },
  "timestamp": "2026-03-03T12:00:00Z"
}
```

## Angular Admin Panel

### Pages
1. **Login** — username + password
2. **Dashboard** — overview stats, charts (contacts over time, page views, popular services)
3. **Contacts** — table with status filters, expandable rows, status updates, admin notes
4. **CMS Editor** — tabbed interface: Hero, About, Services, Testimonials, Contact Info, Footer
5. **Settings** — change admin password

### Libraries
- Angular Material — component library
- ng2-charts (Chart.js) — dashboard charts
- Angular CDK — drag-and-drop reordering for services/testimonials

## Infrastructure

### Docker Compose (local dev)

4 services: postgres (port 5432), backend (port 8080), admin-panel (port 4200), frontend (port 80).

### Kubernetes

- Namespace: silk-and-shine
- Backend: Deployment (2 replicas) + ClusterIP Service
- Admin Panel: Deployment (1 replica) + ClusterIP Service (nginx)
- Frontend: Deployment (1 replica) + ClusterIP Service (nginx)
- PostgreSQL: StatefulSet (1 replica) + PVC + ClusterIP Service
- Ingress: / → frontend, /api/* → backend, /admin/* → admin-panel
- Secrets: DB creds, JWT secret, S3 keys
- ConfigMap: app config

### Dockerfiles
- Backend: multi-stage (Maven build → JRE 21 slim)
- Admin Panel: multi-stage (Node build → nginx)
- Frontend: nginx with static files

## Seed Data

Flyway V2__seed_data.sql pre-populates:
- 6 services (from current index.html pricing)
- 4 testimonials (from current index.html)
- All site_content key-value pairs (from current HTML text)
- No default admin: the first one is created from `ADMIN_PASSWORD` on start
