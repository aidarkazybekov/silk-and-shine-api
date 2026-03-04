# Silk & Shine Studio — Full Stack Implementation Plan

> **For Claude:** REQUIRED SUB-SKILL: Use superpowers:executing-plans to implement this plan task-by-task.

**Goal:** Build a Spring Boot REST API backend + Angular admin panel for the Silk & Shine Studio cleaning business website, with PostgreSQL, Docker, and Kubernetes deployment.

**Architecture:** Single Spring Boot 3.4 monolith API (Java 21) serving all REST endpoints — contact management, full CMS, analytics tracking, JWT auth. Angular 19 SPA as admin dashboard. Existing static HTML served via nginx. All containerized with Docker, orchestrated via Kubernetes.

**Tech Stack:** Java 21, Spring Boot 3.4, Spring Data JPA, Flyway, Spring Security + JWT (jjwt), PostgreSQL 16, AWS S3 SDK v2, Angular 19 + Angular Material + ng2-charts, Maven, Docker + Docker Compose, Kubernetes.

**Local environment:** Java 23 (Corretto), Docker 29.2, kubectl 1.34, Node 20, npm 10.8. Maven and Angular CLI will be installed during setup.

---

## Phase 1: Project Scaffolding & Infrastructure

### Task 1: Reorganize project structure & create .gitignore

**Files:**
- Move: `index.html`, `css/`, `js/`, `img/`, `about.html`, `services.html`, `contact.html` → `frontend/`
- Create: `.gitignore`
- Remove: `css/reset.css` (dead code, never imported)

**Step 1: Move frontend files into frontend/ subdirectory**

```bash
cd /Users/aidarkazybekov/DEV/silk-and-shine-studio
mkdir -p frontend
mv index.html about.html services.html contact.html css js img frontend/
mv README.md frontend/README.md
mv CODE_REVIEW.md frontend/CODE_REVIEW.md
```

**Step 2: Remove dead code**

```bash
rm frontend/css/reset.css
```

**Step 3: Create .gitignore**

```gitignore
# OS
.DS_Store
Thumbs.db

# Java / Maven
backend/target/
*.class
*.jar
*.war
*.log
hs_err_pid*

# IDE
.idea/
*.iml
.vscode/
*.swp
*.swo

# Node / Angular
admin-panel/node_modules/
admin-panel/dist/
admin-panel/.angular/

# Environment
.env
*.env.local
application-local.yml

# Docker
docker-compose.override.yml
```

**Step 4: Commit**

```bash
git add -A
git commit -m "chore: reorganize project structure, move frontend files to frontend/"
```

---

### Task 2: Initialize Spring Boot project with Maven

**Files:**
- Create: `backend/pom.xml`
- Create: `backend/src/main/java/com/silkandshine/SilkAndShineApplication.java`
- Create: `backend/src/main/resources/application.yml`
- Create: `backend/src/main/resources/application-dev.yml`
- Create: `backend/src/main/resources/application-prod.yml`

**Step 1: Create backend directory structure**

```bash
mkdir -p backend/src/main/java/com/silkandshine
mkdir -p backend/src/main/resources/db/migration
mkdir -p backend/src/test/java/com/silkandshine
```

**Step 2: Create pom.xml**

```xml
<?xml version="1.0" encoding="UTF-8"?>
<project xmlns="http://maven.apache.org/POM/4.0.0"
         xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
         xsi:schemaLocation="http://maven.apache.org/POM/4.0.0 https://maven.apache.org/xsd/maven-4.0.0.xsd">
    <modelVersion>4.0.0</modelVersion>

    <parent>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-starter-parent</artifactId>
        <version>3.4.3</version>
        <relativePath/>
    </parent>

    <groupId>com.silkandshine</groupId>
    <artifactId>silk-and-shine-api</artifactId>
    <version>0.0.1-SNAPSHOT</version>
    <name>Silk and Shine Studio API</name>
    <description>Backend API for Silk and Shine Studio website</description>

    <properties>
        <java.version>21</java.version>
        <jjwt.version>0.12.6</jjwt.version>
    </properties>

    <dependencies>
        <!-- Spring Boot Starters -->
        <dependency>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-starter-web</artifactId>
        </dependency>
        <dependency>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-starter-data-jpa</artifactId>
        </dependency>
        <dependency>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-starter-validation</artifactId>
        </dependency>
        <dependency>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-starter-security</artifactId>
        </dependency>

        <!-- Database -->
        <dependency>
            <groupId>org.postgresql</groupId>
            <artifactId>postgresql</artifactId>
            <scope>runtime</scope>
        </dependency>
        <dependency>
            <groupId>org.flywaydb</groupId>
            <artifactId>flyway-core</artifactId>
        </dependency>
        <dependency>
            <groupId>org.flywaydb</groupId>
            <artifactId>flyway-database-postgresql</artifactId>
        </dependency>

        <!-- JWT -->
        <dependency>
            <groupId>io.jsonwebtoken</groupId>
            <artifactId>jjwt-api</artifactId>
            <version>${jjwt.version}</version>
        </dependency>
        <dependency>
            <groupId>io.jsonwebtoken</groupId>
            <artifactId>jjwt-impl</artifactId>
            <version>${jjwt.version}</version>
            <scope>runtime</scope>
        </dependency>
        <dependency>
            <groupId>io.jsonwebtoken</groupId>
            <artifactId>jjwt-jackson</artifactId>
            <version>${jjwt.version}</version>
            <scope>runtime</scope>
        </dependency>

        <!-- AWS S3 -->
        <dependency>
            <groupId>software.amazon.awssdk</groupId>
            <artifactId>s3</artifactId>
            <version>2.29.51</version>
        </dependency>

        <!-- Test -->
        <dependency>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-starter-test</artifactId>
            <scope>test</scope>
        </dependency>
        <dependency>
            <groupId>org.springframework.security</groupId>
            <artifactId>spring-security-test</artifactId>
            <scope>test</scope>
        </dependency>
        <dependency>
            <groupId>org.testcontainers</groupId>
            <artifactId>postgresql</artifactId>
            <scope>test</scope>
        </dependency>
        <dependency>
            <groupId>org.testcontainers</groupId>
            <artifactId>junit-jupiter</artifactId>
            <scope>test</scope>
        </dependency>
    </dependencies>

    <build>
        <plugins>
            <plugin>
                <groupId>org.springframework.boot</groupId>
                <artifactId>spring-boot-maven-plugin</artifactId>
            </plugin>
        </plugins>
    </build>
</project>
```

**Step 3: Create SilkAndShineApplication.java**

```java
package com.silkandshine;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SilkAndShineApplication {
    public static void main(String[] args) {
        SpringApplication.run(SilkAndShineApplication.class, args);
    }
}
```

**Step 4: Create application.yml**

```yaml
spring:
  application:
    name: silk-and-shine-api
  jpa:
    hibernate:
      ddl-auto: validate
    open-in-view: false
    properties:
      hibernate:
        dialect: org.hibernate.dialect.PostgreSQLDialect
  flyway:
    enabled: true
    locations: classpath:db/migration

server:
  port: 8080

app:
  jwt:
    secret: ${JWT_SECRET:default-dev-secret-change-in-production-must-be-at-least-256-bits-long!!}
    expiration-ms: 3600000        # 1 hour
    refresh-expiration-ms: 604800000  # 7 days
  cors:
    allowed-origins: ${CORS_ORIGINS:http://localhost:80,http://localhost:4200,http://localhost:8000}
  s3:
    bucket: ${S3_BUCKET:silk-and-shine-uploads}
    region: ${S3_REGION:us-west-2}
    access-key: ${S3_ACCESS_KEY:}
    secret-key: ${S3_SECRET_KEY:}
```

**Step 5: Create application-dev.yml**

```yaml
spring:
  datasource:
    url: jdbc:postgresql://localhost:5432/silkandshine
    username: silkandshine
    password: silkandshine
  jpa:
    show-sql: true

logging:
  level:
    com.silkandshine: DEBUG
    org.springframework.security: DEBUG
```

**Step 6: Create application-prod.yml**

```yaml
spring:
  datasource:
    url: jdbc:postgresql://${DB_HOST:postgres}:${DB_PORT:5432}/${DB_NAME:silkandshine}
    username: ${DB_USERNAME}
    password: ${DB_PASSWORD}

logging:
  level:
    com.silkandshine: INFO
```

**Step 7: Verify project compiles**

```bash
cd backend
./mvnw compile
# If mvnw doesn't exist, use:
# mvn compile
```

Expected: BUILD SUCCESS

**Step 8: Commit**

```bash
git add backend/
git commit -m "feat: initialize Spring Boot 3.4 project with Maven and dependencies"
```

---

### Task 3: Create Docker Compose for local development

**Files:**
- Create: `docker-compose.yml`
- Create: `backend/Dockerfile`
- Create: `frontend/Dockerfile`
- Create: `frontend/nginx.conf`

**Step 1: Create docker-compose.yml**

```yaml
services:
  postgres:
    image: postgres:16-alpine
    container_name: silkandshine-db
    environment:
      POSTGRES_DB: silkandshine
      POSTGRES_USER: silkandshine
      POSTGRES_PASSWORD: silkandshine
    ports:
      - "5432:5432"
    volumes:
      - postgres_data:/var/lib/postgresql/data
    healthcheck:
      test: ["CMD-SHELL", "pg_isready -U silkandshine"]
      interval: 5s
      timeout: 5s
      retries: 5

  backend:
    build:
      context: ./backend
      dockerfile: Dockerfile
    container_name: silkandshine-api
    ports:
      - "8080:8080"
    environment:
      SPRING_PROFILES_ACTIVE: dev
      SPRING_DATASOURCE_URL: jdbc:postgresql://postgres:5432/silkandshine
      SPRING_DATASOURCE_USERNAME: silkandshine
      SPRING_DATASOURCE_PASSWORD: silkandshine
      JWT_SECRET: dev-secret-key-must-be-at-least-256-bits-long-for-HS256-algorithm!!
      CORS_ORIGINS: http://localhost,http://localhost:4200,http://localhost:8000
    depends_on:
      postgres:
        condition: service_healthy

  frontend:
    build:
      context: ./frontend
      dockerfile: Dockerfile
    container_name: silkandshine-web
    ports:
      - "80:80"

volumes:
  postgres_data:
```

**Step 2: Create backend/Dockerfile (multi-stage)**

```dockerfile
# Build stage
FROM maven:3.9-eclipse-temurin-21-alpine AS build
WORKDIR /app
COPY pom.xml .
RUN mvn dependency:go-offline -B
COPY src ./src
RUN mvn package -DskipTests -B

# Runtime stage
FROM eclipse-temurin:21-jre-alpine
WORKDIR /app
COPY --from=build /app/target/*.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]
```

**Step 3: Create frontend/Dockerfile**

```dockerfile
FROM nginx:1.27-alpine
COPY nginx.conf /etc/nginx/conf.d/default.conf
COPY . /usr/share/nginx/html/
# Remove non-web files from the image
RUN rm -f /usr/share/nginx/html/Dockerfile \
          /usr/share/nginx/html/nginx.conf \
          /usr/share/nginx/html/README.md \
          /usr/share/nginx/html/CODE_REVIEW.md
EXPOSE 80
```

**Step 4: Create frontend/nginx.conf**

```nginx
server {
    listen 80;
    server_name localhost;
    root /usr/share/nginx/html;
    index index.html;

    location / {
        try_files $uri $uri/ /index.html;
    }

    location /api/ {
        proxy_pass http://backend:8080;
        proxy_set_header Host $host;
        proxy_set_header X-Real-IP $remote_addr;
        proxy_set_header X-Forwarded-For $proxy_add_x_forwarded_for;
        proxy_set_header X-Forwarded-Proto $scheme;
    }
}
```

**Step 5: Commit**

```bash
git add docker-compose.yml backend/Dockerfile frontend/Dockerfile frontend/nginx.conf
git commit -m "feat: add Docker Compose setup with PostgreSQL, backend, and frontend"
```

---

### Task 4: Create Flyway database migrations

**Files:**
- Create: `backend/src/main/resources/db/migration/V1__init_schema.sql`
- Create: `backend/src/main/resources/db/migration/V2__seed_data.sql`

**Step 1: Create V1__init_schema.sql**

```sql
-- Admin users for JWT authentication
CREATE TABLE admin_users (
    id BIGSERIAL PRIMARY KEY,
    username VARCHAR(50) UNIQUE NOT NULL,
    password_hash VARCHAR(255) NOT NULL,
    email VARCHAR(255),
    created_at TIMESTAMP NOT NULL DEFAULT NOW()
);

-- Contact form submissions
CREATE TABLE contact_submissions (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(255) NOT NULL,
    phone VARCHAR(20) NOT NULL,
    message TEXT NOT NULL,
    status VARCHAR(20) NOT NULL DEFAULT 'NEW',
    admin_notes TEXT,
    created_at TIMESTAMP NOT NULL DEFAULT NOW(),
    updated_at TIMESTAMP
);

CREATE INDEX idx_contact_submissions_status ON contact_submissions(status);
CREATE INDEX idx_contact_submissions_created_at ON contact_submissions(created_at DESC);

-- Cleaning service items
CREATE TABLE service_items (
    id BIGSERIAL PRIMARY KEY,
    title VARCHAR(100) NOT NULL,
    price_min DECIMAL(10, 2) NOT NULL,
    price_max DECIMAL(10, 2) NOT NULL,
    duration VARCHAR(50),
    description VARCHAR(500),
    sort_order INT NOT NULL DEFAULT 0,
    active BOOLEAN NOT NULL DEFAULT TRUE,
    created_at TIMESTAMP NOT NULL DEFAULT NOW(),
    updated_at TIMESTAMP
);

-- Customer testimonials
CREATE TABLE testimonials (
    id BIGSERIAL PRIMARY KEY,
    author_name VARCHAR(100) NOT NULL,
    author_location VARCHAR(100),
    text TEXT NOT NULL,
    active BOOLEAN NOT NULL DEFAULT TRUE,
    sort_order INT NOT NULL DEFAULT 0,
    created_at TIMESTAMP NOT NULL DEFAULT NOW()
);

-- CMS key-value content store
CREATE TABLE site_content (
    id BIGSERIAL PRIMARY KEY,
    section VARCHAR(50) NOT NULL,
    content_key VARCHAR(100) NOT NULL,
    content_value TEXT,
    content_type VARCHAR(20) NOT NULL DEFAULT 'text',
    updated_at TIMESTAMP,
    UNIQUE(section, content_key)
);

CREATE INDEX idx_site_content_section ON site_content(section);

-- Analytics page views
CREATE TABLE page_views (
    id BIGSERIAL PRIMARY KEY,
    page_path VARCHAR(255),
    referrer VARCHAR(500),
    user_agent VARCHAR(500),
    ip_hash VARCHAR(64),
    session_id VARCHAR(100),
    created_at TIMESTAMP NOT NULL DEFAULT NOW()
);

CREATE INDEX idx_page_views_created_at ON page_views(created_at DESC);
CREATE INDEX idx_page_views_page_path ON page_views(page_path);
CREATE INDEX idx_page_views_session_id ON page_views(session_id);
```

**Step 2: Create V2__seed_data.sql**

Seed the database with content from the current index.html. The admin password is BCrypt hash of "admin123" (to be changed on first login).

```sql
-- Default admin user (password: admin123 — CHANGE IMMEDIATELY)
INSERT INTO admin_users (username, password_hash, email) VALUES
('admin', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 'admin@silkandshine.com');

-- Services from current index.html
INSERT INTO service_items (title, price_min, price_max, duration, description, sort_order) VALUES
('Chairs and Armchairs', 15.00, 50.00, '10-30 min', 'Deep steam cleaning for chairs and armchairs', 1),
('Regular Couch and Loveseat', 80.00, 160.00, '30-80 min', 'Complete cleaning for standard couches and loveseats', 2),
('L Shape Couch', 160.00, 240.00, '50-100 min', 'Comprehensive cleaning for L-shaped couches', 3),
('U Shape Couch', 250.00, 360.00, '80-130 min', 'Full service cleaning for U-shaped couches', 4),
('Mattress', 100.00, 170.00, '30-90 min', 'Sanitization and deep cleaning for mattresses', 5),
('1 Room Rug or Carpet', 50.00, 160.00, '30-90 min', 'Professional rug and carpet cleaning', 6);

-- Testimonials from current index.html
INSERT INTO testimonials (author_name, author_location, text, sort_order) VALUES
('Sarah Johnson', 'Los Angeles, CA', 'Silk & Shine Studio did an amazing job cleaning my couch. It looks brand new! The team was professional, punctual, and the service was excellent. Highly recommend!', 1),
('Michael Chen', 'Beverly Hills, CA', 'I''ve used Silk & Shine Studio multiple times for my carpets and furniture. They always deliver exceptional results. The eco-friendly approach is a huge plus for my family.', 2),
('Emily Rodriguez', 'Santa Monica, CA', 'Fast, reliable, and affordable. Silk & Shine Studio cleaned my entire living room furniture set. The pricing was transparent with no hidden fees. Will definitely use again!', 3),
('David Kim', 'West Hollywood, CA', 'The mattress cleaning service from Silk & Shine Studio was outstanding. They removed years of stains and odors. My mattress feels and smells fresh again!', 4);

-- CMS: Hero section
INSERT INTO site_content (section, content_key, content_value, content_type) VALUES
('hero', 'title', 'Professional Furniture and Carpet Cleaning in Los Angeles', 'text'),
('hero', 'subtitle', 'Expert dry cleaning for furniture and carpets in LA. Fast, reliable, and eco-friendly.', 'text'),
('hero', 'cta_primary_text', 'Get Started', 'text'),
('hero', 'cta_secondary_text', 'Our Services', 'text');

-- CMS: About section
INSERT INTO site_content (section, content_key, content_value, content_type) VALUES
('about', 'title', 'About Silk & Shine Studio', 'text'),
('about', 'paragraph_1', 'Based in Los Angeles, California, Silk & Shine Studio specializes in professional dry cleaning services for furniture and carpets. We bring years of expertise to every job, ensuring your home furnishings look and feel like new.', 'text'),
('about', 'paragraph_2', 'Our services include deep steam cleaning, sanitizing, and deodorizing. We use eco-friendly solutions that are safe for your family and pets while delivering exceptional results. Whether you need upholstery cleaning, carpet restoration, or mattress sanitization, we''re here to help.', 'text'),
('about', 'image', 'https://images.unsplash.com/photo-1586023492125-27b2c045efd7?w=600&h=800&fit=crop', 'image_url'),
('about', 'feature_1_title', 'Eco-Friendly Solutions', 'text'),
('about', 'feature_1_desc', 'Safe for families and pets', 'text'),
('about', 'feature_2_title', 'Fast & Reliable', 'text'),
('about', 'feature_2_desc', 'Quick turnaround times', 'text'),
('about', 'feature_3_title', 'Expert Service', 'text'),
('about', 'feature_3_desc', 'Professional cleaning technicians', 'text');

-- CMS: Services section header
INSERT INTO site_content (section, content_key, content_value, content_type) VALUES
('services', 'title', 'Our Services', 'text'),
('services', 'subtitle', 'Professional cleaning services with transparent pricing', 'text'),
('services', 'note_1_title', 'Optional Fast Drying', 'text'),
('services', 'note_1_text', 'Add 30% extra for same-day use (usable in 1-3 hours vs. 15-24 hours standard)', 'text'),
('services', 'note_2_title', 'Odor Removal', 'text'),
('services', 'note_2_text', 'Additional charge available for pet or human urine odor removal', 'text'),
('services', 'note_3_title', 'Payment Options', 'text'),
('services', 'note_3_text', 'Cash/Zelle: No fee | Cards/Venmo: +5% fee', 'text');

-- CMS: Testimonials section header
INSERT INTO site_content (section, content_key, content_value, content_type) VALUES
('testimonials', 'title', 'What Our Clients Say', 'text'),
('testimonials', 'subtitle', 'Trusted by homeowners across Los Angeles', 'text');

-- CMS: Contact section
INSERT INTO site_content (section, content_key, content_value, content_type) VALUES
('contact', 'title', 'Get In Touch', 'text'),
('contact', 'description', 'Ready to book a service? Fill out the form or contact us directly. We''re here to help make your furniture and carpets look their best.', 'text'),
('contact', 'phone', '+1 (424) 404-9747', 'text'),
('contact', 'email', 'info@silkandshine.com', 'text'),
('contact', 'address', 'Los Angeles, California', 'text'),
('contact', 'facebook_url', '#', 'text'),
('contact', 'instagram_url', '#', 'text'),
('contact', 'twitter_url', '#', 'text');

-- CMS: Footer
INSERT INTO site_content (section, content_key, content_value, content_type) VALUES
('footer', 'brand_description', 'Professional furniture and carpet cleaning services in Los Angeles, California.', 'text'),
('footer', 'copyright', '2026 Silk & Shine Studio. All Rights Reserved.', 'text');
```

**Step 3: Commit**

```bash
git add backend/src/main/resources/db/migration/
git commit -m "feat: add Flyway migrations for schema and seed data"
```

---

## Phase 2: Backend — Domain Models & Repositories

### Task 5: Create JPA entities

**Files:**
- Create: `backend/src/main/java/com/silkandshine/auth/model/AdminUser.java`
- Create: `backend/src/main/java/com/silkandshine/contact/model/ContactSubmission.java`
- Create: `backend/src/main/java/com/silkandshine/cms/model/ServiceItem.java`
- Create: `backend/src/main/java/com/silkandshine/cms/model/Testimonial.java`
- Create: `backend/src/main/java/com/silkandshine/cms/model/SiteContent.java`
- Create: `backend/src/main/java/com/silkandshine/analytics/model/PageView.java`

**Step 1: Create all entity directories**

```bash
mkdir -p backend/src/main/java/com/silkandshine/{auth,contact,cms,analytics}/{model,repository,service,controller,dto}
mkdir -p backend/src/main/java/com/silkandshine/{config,common/exception,common/dto}
```

**Step 2: Create AdminUser.java**

```java
package com.silkandshine.auth.dto;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "admin_users")
public class AdminUser {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 50)
    private String username;

    @Column(name = "password_hash", nullable = false)
    private String passwordHash;

    @Column(length = 255)
    private String email;

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt = LocalDateTime.now();

    // Getters and setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPasswordHash() {
        return passwordHash;
    }

    public void setPasswordHash(String passwordHash) {
        this.passwordHash = passwordHash;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}
```

**Step 3: Create ContactSubmission.java**

```java
package com.silkandshine.contact.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "contact_submissions")
public class ContactSubmission {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String name;

    @Column(nullable = false, length = 255)
    private String email;

    @Column(nullable = false, length = 20)
    private String phone;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String message;

    @Column(nullable = false, length = 20)
    private String status = "NEW";

    @Column(name = "admin_notes", columnDefinition = "TEXT")
    private String adminNotes;

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt = LocalDateTime.now();

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }

    // Getters and setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public String getAdminNotes() { return adminNotes; }
    public void setAdminNotes(String adminNotes) { this.adminNotes = adminNotes; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
}
```

**Step 4: Create ServiceItem.java**

```java
package com.silkandshine.cms.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "service_items")
public class ServiceItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String title;

    @Column(name = "price_min", nullable = false, precision = 10, scale = 2)
    private BigDecimal priceMin;

    @Column(name = "price_max", nullable = false, precision = 10, scale = 2)
    private BigDecimal priceMax;

    @Column(length = 50)
    private String duration;

    @Column(length = 500)
    private String description;

    @Column(name = "sort_order", nullable = false)
    private int sortOrder = 0;

    @Column(nullable = false)
    private boolean active = true;

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt = LocalDateTime.now();

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }

    // Getters and setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public BigDecimal getPriceMin() { return priceMin; }
    public void setPriceMin(BigDecimal priceMin) { this.priceMin = priceMin; }
    public BigDecimal getPriceMax() { return priceMax; }
    public void setPriceMax(BigDecimal priceMax) { this.priceMax = priceMax; }
    public String getDuration() { return duration; }
    public void setDuration(String duration) { this.duration = duration; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public int getSortOrder() { return sortOrder; }
    public void setSortOrder(int sortOrder) { this.sortOrder = sortOrder; }
    public boolean isActive() { return active; }
    public void setActive(boolean active) { this.active = active; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
}
```

**Step 5: Create Testimonial.java**

```java
package com.silkandshine.cms.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "testimonials")
public class Testimonial {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "author_name", nullable = false, length = 100)
    private String authorName;

    @Column(name = "author_location", length = 100)
    private String authorLocation;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String text;

    @Column(nullable = false)
    private boolean active = true;

    @Column(name = "sort_order", nullable = false)
    private int sortOrder = 0;

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt = LocalDateTime.now();

    // Getters and setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getAuthorName() { return authorName; }
    public void setAuthorName(String authorName) { this.authorName = authorName; }
    public String getAuthorLocation() { return authorLocation; }
    public void setAuthorLocation(String authorLocation) { this.authorLocation = authorLocation; }
    public String getText() { return text; }
    public void setText(String text) { this.text = text; }
    public boolean isActive() { return active; }
    public void setActive(boolean active) { this.active = active; }
    public int getSortOrder() { return sortOrder; }
    public void setSortOrder(int sortOrder) { this.sortOrder = sortOrder; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}
```

**Step 6: Create SiteContent.java**

```java
package com.silkandshine.cms.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "site_content", uniqueConstraints = {
    @UniqueConstraint(columnNames = {"section", "content_key"})
})
public class SiteContent {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 50)
    private String section;

    @Column(name = "content_key", nullable = false, length = 100)
    private String contentKey;

    @Column(name = "content_value", columnDefinition = "TEXT")
    private String contentValue;

    @Column(name = "content_type", nullable = false, length = 20)
    private String contentType = "text";

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }

    // Getters and setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getSection() { return section; }
    public void setSection(String section) { this.section = section; }
    public String getContentKey() { return contentKey; }
    public void setContentKey(String contentKey) { this.contentKey = contentKey; }
    public String getContentValue() { return contentValue; }
    public void setContentValue(String contentValue) { this.contentValue = contentValue; }
    public String getContentType() { return contentType; }
    public void setContentType(String contentType) { this.contentType = contentType; }
    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
}
```

**Step 7: Create PageView.java**

```java
package com.silkandshine.analytics.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "page_views")
public class PageView {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "page_path", length = 255)
    private String pagePath;

    @Column(length = 500)
    private String referrer;

    @Column(name = "user_agent", length = 500)
    private String userAgent;

    @Column(name = "ip_hash", length = 64)
    private String ipHash;

    @Column(name = "session_id", length = 100)
    private String sessionId;

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt = LocalDateTime.now();

    // Getters and setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getPagePath() { return pagePath; }
    public void setPagePath(String pagePath) { this.pagePath = pagePath; }
    public String getReferrer() { return referrer; }
    public void setReferrer(String referrer) { this.referrer = referrer; }
    public String getUserAgent() { return userAgent; }
    public void setUserAgent(String userAgent) { this.userAgent = userAgent; }
    public String getIpHash() { return ipHash; }
    public void setIpHash(String ipHash) { this.ipHash = ipHash; }
    public String getSessionId() { return sessionId; }
    public void setSessionId(String sessionId) { this.sessionId = sessionId; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}
```

**Step 8: Commit**

```bash
git add backend/src/main/java/com/silkandshine/
git commit -m "feat: add JPA entities for all domain models"
```

---

### Task 6: Create Spring Data JPA repositories

**Files:**
- Create: `backend/src/main/java/com/silkandshine/auth/repository/AdminUserRepository.java`
- Create: `backend/src/main/java/com/silkandshine/contact/repository/ContactRepository.java`
- Create: `backend/src/main/java/com/silkandshine/cms/repository/ServiceItemRepository.java`
- Create: `backend/src/main/java/com/silkandshine/cms/repository/TestimonialRepository.java`
- Create: `backend/src/main/java/com/silkandshine/cms/repository/SiteContentRepository.java`
- Create: `backend/src/main/java/com/silkandshine/analytics/repository/PageViewRepository.java`

**Step 1: Create all repositories** (one file each, code in plan)

AdminUserRepository.java:

```java
package com.silkandshine.auth.repository;

import com.silkandshine.auth.dto.AdminUser;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface AdminUserRepository extends JpaRepository<AdminUser, Long> {
    Optional<AdminUser> findByUsername(String username);
}
```

ContactRepository.java:
```java
package com.silkandshine.contact.repository;

import com.silkandshine.contact.model.ContactSubmission;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.time.LocalDateTime;
import java.util.List;

public interface ContactRepository extends JpaRepository<ContactSubmission, Long> {
    Page<ContactSubmission> findByStatus(String status, Pageable pageable);
    long countByStatus(String status);
    long countByCreatedAtAfter(LocalDateTime after);

    @Query("SELECT DATE(c.createdAt) as date, COUNT(c) as count FROM ContactSubmission c " +
           "WHERE c.createdAt >= :since GROUP BY DATE(c.createdAt) ORDER BY DATE(c.createdAt)")
    List<Object[]> countByDaySince(LocalDateTime since);
}
```

ServiceItemRepository.java:
```java
package com.silkandshine.cms.repository;

import com.silkandshine.cms.model.ServiceItem;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ServiceItemRepository extends JpaRepository<ServiceItem, Long> {
    List<ServiceItem> findByActiveTrueOrderBySortOrderAsc();
    List<ServiceItem> findAllByOrderBySortOrderAsc();
}
```

TestimonialRepository.java:
```java
package com.silkandshine.cms.repository;

import com.silkandshine.cms.model.Testimonial;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface TestimonialRepository extends JpaRepository<Testimonial, Long> {
    List<Testimonial> findByActiveTrueOrderBySortOrderAsc();
    List<Testimonial> findAllByOrderBySortOrderAsc();
}
```

SiteContentRepository.java:
```java
package com.silkandshine.cms.repository;

import com.silkandshine.cms.model.SiteContent;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface SiteContentRepository extends JpaRepository<SiteContent, Long> {
    List<SiteContent> findBySection(String section);
    Optional<SiteContent> findBySectionAndContentKey(String section, String contentKey);
}
```

PageViewRepository.java:
```java
package com.silkandshine.analytics.repository;

import com.silkandshine.analytics.model.PageView;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.time.LocalDateTime;
import java.util.List;

public interface PageViewRepository extends JpaRepository<PageView, Long> {
    long countByCreatedAtAfter(LocalDateTime after);

    @Query("SELECT COUNT(DISTINCT p.ipHash) FROM PageView p WHERE p.createdAt >= :since")
    long countUniqueVisitorsSince(LocalDateTime since);

    @Query("SELECT DATE(p.createdAt) as date, COUNT(p) as count FROM PageView p " +
           "WHERE p.createdAt >= :since GROUP BY DATE(p.createdAt) ORDER BY DATE(p.createdAt)")
    List<Object[]> countByDaySince(LocalDateTime since);

    @Query("SELECT p.pagePath, COUNT(p) as count FROM PageView p " +
           "WHERE p.createdAt >= :since GROUP BY p.pagePath ORDER BY count DESC")
    List<Object[]> countByPagePathSince(LocalDateTime since);
}
```

**Step 2: Commit**

```bash
git add backend/src/main/java/com/silkandshine/
git commit -m "feat: add Spring Data JPA repositories with custom queries"
```

---

## Phase 3: Backend — Security & Configuration

### Task 7: Implement JWT authentication

**Files:**
- Create: `backend/src/main/java/com/silkandshine/auth/service/JwtService.java`
- Create: `backend/src/main/java/com/silkandshine/auth/service/AuthService.java`
- Create: `backend/src/main/java/com/silkandshine/auth/dto/LoginRequest.java`
- Create: `backend/src/main/java/com/silkandshine/auth/dto/LoginResponse.java`
- Create: `backend/src/main/java/com/silkandshine/config/SecurityConfig.java`
- Create: `backend/src/main/java/com/silkandshine/config/JwtAuthenticationFilter.java`
- Create: `backend/src/main/java/com/silkandshine/config/CorsConfig.java`
- Create: `backend/src/main/java/com/silkandshine/auth/controller/AuthController.java`

These files implement:
- JwtService: generate/validate/extract tokens using jjwt library
- JwtAuthenticationFilter: OncePerRequestFilter that reads Bearer token from Authorization header
- SecurityConfig: permits public endpoints, secures /api/admin/** with JWT
- CorsConfig: reads allowed origins from application.yml
- AuthController: POST /api/admin/auth/login, POST /api/admin/auth/refresh, GET /api/admin/auth/me
- AuthService: authenticate(username, password) → JWT tokens
- LoginRequest DTO: username + password with validation
- LoginResponse DTO: accessToken + refreshToken + expiresIn

**Step 1: Implement all files** (detailed code for each)

**Step 2: Start PostgreSQL and verify the app boots**

```bash
docker compose up postgres -d
cd backend && ./mvnw spring-boot:run -Dspring-boot.run.profiles=dev
```

Expected: Application starts on port 8080, Flyway runs migrations.

**Step 3: Test login endpoint**

```bash
curl -X POST http://localhost:8080/api/admin/auth/login \
  -H "Content-Type: application/json" \
  -d '{"username":"admin","password":"admin123"}'
```

Expected: `{"accessToken":"eyJ...","refreshToken":"eyJ...","expiresIn":3600000}`

**Step 4: Commit**

```bash
git add backend/src/
git commit -m "feat: implement JWT authentication with Spring Security"
```

---

## Phase 4: Backend — Public API Endpoints

### Task 8: Implement Contact form API

**Files:**
- Create: `backend/src/main/java/com/silkandshine/contact/dto/ContactRequest.java`
- Create: `backend/src/main/java/com/silkandshine/contact/service/ContactService.java`
- Create: `backend/src/main/java/com/silkandshine/contact/controller/ContactController.java`
- Create: `backend/src/main/java/com/silkandshine/common/exception/GlobalExceptionHandler.java`
- Create: `backend/src/main/java/com/silkandshine/common/dto/ErrorResponse.java`

Implements:
- POST /api/contact — validates input, saves to DB, returns 201
- ContactRequest DTO with Jakarta validation: @NotBlank name (2-100), @Email, phone pattern, @Size message (10-2000)
- GlobalExceptionHandler: handles MethodArgumentNotValidException → field-level error response
- Rate limiting: in-memory ConcurrentHashMap tracking submissions per IP per hour (max 5)

**Step 1: Write test**

```bash
# Create test file
# backend/src/test/java/com/silkandshine/contact/controller/ContactControllerTest.java
```

```java
@SpringBootTest
@AutoConfigureMockMvc
class ContactControllerTest {
    @Test
    void submitContact_validData_returns201() { ... }

    @Test
    void submitContact_invalidEmail_returns400() { ... }

    @Test
    void submitContact_missingFields_returns400() { ... }
}
```

**Step 2: Run test to verify it fails**

```bash
cd backend && ./mvnw test -Dtest=ContactControllerTest
```

Expected: FAIL (class does not exist yet)

**Step 3: Implement ContactRequest, ContactService, ContactController, GlobalExceptionHandler, ErrorResponse**

**Step 4: Run tests to verify they pass**

**Step 5: Commit**

```bash
git commit -m "feat: implement contact form submission API with validation"
```

---

### Task 9: Implement public read-only APIs (services, testimonials, content)

**Files:**
- Create: `backend/src/main/java/com/silkandshine/cms/controller/PublicCmsController.java`
- Create: `backend/src/main/java/com/silkandshine/cms/service/CmsService.java`

Implements:
- GET /api/services — returns active services sorted by sort_order
- GET /api/testimonials — returns active testimonials sorted by sort_order
- GET /api/content — returns all site_content grouped by section
- GET /api/content/{section} — returns content for one section

**Step 1-5: Test → Implement → Verify → Commit**

```bash
git commit -m "feat: add public APIs for services, testimonials, and site content"
```

---

### Task 10: Implement analytics pageview tracking

**Files:**
- Create: `backend/src/main/java/com/silkandshine/analytics/dto/PageViewRequest.java`
- Create: `backend/src/main/java/com/silkandshine/analytics/service/AnalyticsService.java`
- Create: `backend/src/main/java/com/silkandshine/analytics/controller/AnalyticsController.java`

Implements:
- POST /api/analytics/pageview — accepts pagePath, referrer, sessionId; server captures IP hash + user agent from request headers
- IP hashing: SHA-256 of IP + daily salt for privacy

**Step 1-5: Test → Implement → Verify → Commit**

```bash
git commit -m "feat: add analytics pageview tracking endpoint"
```

---

## Phase 5: Backend — Admin API Endpoints

### Task 11: Admin contact management endpoints

**Files:**
- Create: `backend/src/main/java/com/silkandshine/contact/controller/AdminContactController.java`
- Modify: `backend/src/main/java/com/silkandshine/contact/service/ContactService.java`

Implements:
- GET /api/admin/contacts — paginated, filterable by status (query param ?status=NEW)
- GET /api/admin/contacts/{id} — single submission
- PATCH /api/admin/contacts/{id}/status — update status body: {"status":"READ"}
- PATCH /api/admin/contacts/{id}/notes — body: {"notes":"Called back, scheduled for Friday"}
- DELETE /api/admin/contacts/{id}

All endpoints require JWT via SecurityConfig.

**Step 1-5: Test → Implement → Verify → Commit**

```bash
git commit -m "feat: add admin contact management endpoints"
```

---

### Task 12: Admin CMS CRUD endpoints (services, testimonials, site content)

**Files:**
- Create: `backend/src/main/java/com/silkandshine/cms/controller/AdminCmsController.java`
- Create: `backend/src/main/java/com/silkandshine/cms/dto/ServiceItemRequest.java`
- Create: `backend/src/main/java/com/silkandshine/cms/dto/TestimonialRequest.java`
- Create: `backend/src/main/java/com/silkandshine/cms/dto/SiteContentUpdateRequest.java`
- Create: `backend/src/main/java/com/silkandshine/cms/dto/ReorderRequest.java`
- Modify: `backend/src/main/java/com/silkandshine/cms/service/CmsService.java`

Implements:
- Full CRUD for services: GET/POST/PUT/DELETE /api/admin/services + PATCH /api/admin/services/reorder
- Full CRUD for testimonials: GET/POST/PUT/DELETE /api/admin/testimonials
- Site content: GET /api/admin/content, PUT /api/admin/content/{section}

**Step 1-5: Test → Implement → Verify → Commit**

```bash
git commit -m "feat: add admin CMS CRUD for services, testimonials, and site content"
```

---

### Task 13: Image upload to S3

**Files:**
- Create: `backend/src/main/java/com/silkandshine/config/S3Config.java`
- Create: `backend/src/main/java/com/silkandshine/cms/service/ImageUploadService.java`
- Modify: `backend/src/main/java/com/silkandshine/cms/controller/AdminCmsController.java`

Implements:
- POST /api/admin/content/upload — multipart file upload → S3 → returns URL
- S3Config: creates S3Client bean from application.yml properties
- ImageUploadService: validates file type (jpg/png/webp), max 5MB, generates unique filename, uploads to S3
- Returns public S3 URL for the uploaded image

**Step 1-5: Test → Implement → Verify → Commit**

```bash
git commit -m "feat: add S3 image upload for CMS content"
```

---

### Task 14: Admin analytics/stats endpoints

**Files:**
- Create: `backend/src/main/java/com/silkandshine/analytics/controller/AdminAnalyticsController.java`
- Create: `backend/src/main/java/com/silkandshine/analytics/dto/OverviewStats.java`
- Modify: `backend/src/main/java/com/silkandshine/analytics/service/AnalyticsService.java`

Implements:
- GET /api/admin/stats/overview — returns: totalContacts, newContacts, totalPageViews (today/week/month), uniqueVisitors (today/week/month)
- GET /api/admin/stats/contacts?period=30d — daily submission counts for charting
- GET /api/admin/stats/pageviews?period=30d — daily pageview + unique visitor counts
- GET /api/admin/stats/popular-services — page_path counts grouped (e.g., /#services)

**Step 1-5: Test → Implement → Verify → Commit**

```bash
git commit -m "feat: add admin analytics and statistics endpoints"
```

---

## Phase 6: Frontend Integration

### Task 15: Update frontend JavaScript to call real API

**Files:**
- Modify: `frontend/js/script.js`

**Step 1: Replace simulated form submission with real API call**

In `script.js`, replace the `setTimeout` block (lines 127-137) with:

```javascript
// Submit to real API
fetch('/api/contact', {
    method: 'POST',
    headers: { 'Content-Type': 'application/json' },
    body: JSON.stringify(data)
})
.then(response => {
    if (!response.ok) {
        return response.json().then(err => { throw err; });
    }
    return response.json();
})
.then(() => {
    showNotification('Thank you! Your message has been sent. We\'ll get back to you soon.', 'success');
    contactForm.reset();
})
.catch(err => {
    const message = err.message || 'Something went wrong. Please try again.';
    showNotification(message, 'error');
})
.finally(() => {
    submitButton.textContent = originalText;
    submitButton.disabled = false;
});
```

**Step 2: Add pageview tracking**

Add at end of script.js:

```javascript
// Track page view
fetch('/api/analytics/pageview', {
    method: 'POST',
    headers: { 'Content-Type': 'application/json' },
    body: JSON.stringify({
        pagePath: window.location.pathname + window.location.hash,
        referrer: document.referrer,
        sessionId: sessionStorage.getItem('sessionId') ||
            (sessionStorage.setItem('sessionId', crypto.randomUUID()), sessionStorage.getItem('sessionId'))
    })
}).catch(() => {}); // Silent fail — analytics should never block UX
```

**Step 3: Fix XSS vulnerability in showNotification**

Replace `notification.innerHTML` with DOM API:

```javascript
const content = document.createElement('div');
content.className = 'notification__content';
const messageSpan = document.createElement('span');
messageSpan.className = 'notification__message';
messageSpan.textContent = message;
const closeBtn = document.createElement('button');
closeBtn.className = 'notification__close';
closeBtn.innerHTML = '&times;';
content.appendChild(messageSpan);
content.appendChild(closeBtn);
notification.appendChild(content);
```

**Step 4: Fix other known bugs**

- Replace `window.pageYOffset` with `window.scrollY` (2 occurrences)
- Remove duplicate scroll listener on line 328 (keep only throttled version on line 449)
- Fix throttle function to be a real throttle (not debounce)
- Remove dead lazy-loading code (lines 455-474)
- Remove no-op card hover listener (lines 421-425)
- Remove console.log branding (lines 481-482)

**Step 5: Commit**

```bash
git commit -m "feat: integrate frontend with real API, fix JS bugs and XSS"
```

---

## Phase 7: Angular Admin Panel

### Task 16: Scaffold Angular project

**Step 1: Create Angular project**

```bash
cd /Users/aidarkazybekov/DEV/silk-and-shine-studio
npx @angular/cli@19 new admin-panel --routing --style=scss --ssr=false --skip-git
```

**Step 2: Install dependencies**

```bash
cd admin-panel
npm install @angular/material @angular/cdk ng2-charts chart.js
```

**Step 3: Generate core structure**

```bash
npx ng generate module core
npx ng generate module shared
npx ng generate module features/login --routing
npx ng generate module features/dashboard --routing
npx ng generate module features/contacts --routing
npx ng generate module features/cms --routing
```

**Step 4: Create Dockerfile for admin panel**

```dockerfile
# Build stage
FROM node:20-alpine AS build
WORKDIR /app
COPY package*.json ./
RUN npm ci
COPY . .
RUN npx ng build --configuration=production

# Runtime stage
FROM nginx:1.27-alpine
COPY --from=build /app/dist/admin-panel/browser /usr/share/nginx/html
COPY nginx.conf /etc/nginx/conf.d/default.conf
EXPOSE 80
```

Create admin-panel/nginx.conf:
```nginx
server {
    listen 80;
    root /usr/share/nginx/html;
    index index.html;

    location / {
        try_files $uri $uri/ /index.html;
    }

    location /api/ {
        proxy_pass http://backend:8080;
        proxy_set_header Host $host;
        proxy_set_header X-Real-IP $remote_addr;
    }
}
```

**Step 5: Commit**

```bash
git commit -m "feat: scaffold Angular 19 admin panel with dependencies"
```

---

### Task 17: Implement auth service, guard, and interceptor

**Files:**
- Create: `admin-panel/src/app/core/services/auth.service.ts`
- Create: `admin-panel/src/app/core/services/api.service.ts`
- Create: `admin-panel/src/app/core/guards/auth.guard.ts`
- Create: `admin-panel/src/app/core/interceptors/jwt.interceptor.ts`

Implements:
- AuthService: login(), logout(), refreshToken(), isAuthenticated(), stores JWT in localStorage
- ApiService: base HTTP service wrapping HttpClient with base URL
- AuthGuard: CanActivate that redirects to /login if not authenticated
- JwtInterceptor: HttpInterceptor that adds Authorization: Bearer header

**Step 1-3: Implement → Test → Commit**

---

### Task 18: Implement login page

**Files:**
- Create: `admin-panel/src/app/features/login/login.component.ts`
- Create: `admin-panel/src/app/features/login/login.component.html`
- Create: `admin-panel/src/app/features/login/login.component.scss`

Implements:
- Angular Material card with username/password form
- Error display on failed login
- Redirect to /dashboard on success

**Commit:** `feat: add admin login page`

---

### Task 19: Implement dashboard with statistics

**Files:**
- Create: `admin-panel/src/app/features/dashboard/dashboard.component.ts`
- Create: `admin-panel/src/app/features/dashboard/dashboard.component.html`
- Create: `admin-panel/src/app/features/dashboard/dashboard.component.scss`
- Create: `admin-panel/src/app/features/dashboard/services/stats.service.ts`

Implements:
- Overview cards: total contacts (with NEW badge), page views today/week/month, unique visitors
- Line chart: contact submissions over last 30 days (ng2-charts)
- Line chart: page views over last 30 days
- Bar chart: popular services
- Recent submissions list (last 5)

**Commit:** `feat: add admin dashboard with analytics charts`

---

### Task 20: Implement contacts management page

**Files:**
- Create: `admin-panel/src/app/features/contacts/contacts.component.ts` (list)
- Create: `admin-panel/src/app/features/contacts/contact-detail-dialog.component.ts` (dialog)
- Create: `admin-panel/src/app/features/contacts/services/contacts.service.ts`

Implements:
- Angular Material table with columns: Name, Email, Phone, Status, Date, Actions
- Status filter chips (All, New, Read, Replied, Archived)
- Pagination via MatPaginator
- Click row → opens dialog with full message, admin notes editor, status dropdown
- Delete button with confirmation dialog

**Commit:** `feat: add admin contacts management page`

---

### Task 21: Implement CMS editor (tabbed interface)

**Files:**
- Create: `admin-panel/src/app/features/cms/cms.component.ts`
- Create: `admin-panel/src/app/features/cms/tabs/hero-tab.component.ts`
- Create: `admin-panel/src/app/features/cms/tabs/about-tab.component.ts`
- Create: `admin-panel/src/app/features/cms/tabs/services-tab.component.ts`
- Create: `admin-panel/src/app/features/cms/tabs/testimonials-tab.component.ts`
- Create: `admin-panel/src/app/features/cms/tabs/contact-info-tab.component.ts`
- Create: `admin-panel/src/app/features/cms/tabs/footer-tab.component.ts`
- Create: `admin-panel/src/app/features/cms/services/cms.service.ts`

Implements:
- MatTabGroup with 6 tabs
- Hero tab: edit title, subtitle, button text fields
- About tab: edit paragraphs, image upload, feature items
- Services tab: MatTable with inline edit, add/delete, drag-and-drop reorder (CDK), active toggle
- Testimonials tab: similar to services — MatTable, add/edit/delete, reorder, active toggle
- Contact Info tab: edit phone, email, address, social URLs
- Footer tab: edit copyright, brand description
- Each tab has a "Save" button that calls PUT /api/admin/content/{section}
- Image upload triggers POST /api/admin/content/upload, receives S3 URL, updates field

**Commit:** `feat: add CMS editor with tabbed interface for all site sections`

---

### Task 22: Add app layout (sidebar navigation) and routing

**Files:**
- Create: `admin-panel/src/app/shared/components/layout/layout.component.ts`
- Modify: `admin-panel/src/app/app.routes.ts`

Implements:
- Sidebar with: Dashboard, Contacts (with badge count), CMS Editor, Settings
- Top bar with: "Silk & Shine Admin", "View Site" link, logout button
- Routing: /login (no layout), /dashboard, /contacts, /cms, /settings (with layout + auth guard)

**Commit:** `feat: add admin panel layout with sidebar navigation and routing`

---

## Phase 8: Infrastructure

### Task 23: Create Kubernetes manifests

**Files:**
- Create: `k8s/namespace.yml`
- Create: `k8s/postgres-pvc.yml`
- Create: `k8s/postgres-statefulset.yml`
- Create: `k8s/postgres-service.yml`
- Create: `k8s/configmap.yml`
- Create: `k8s/secrets.yml`
- Create: `k8s/backend-deployment.yml`
- Create: `k8s/backend-service.yml`
- Create: `k8s/admin-deployment.yml`
- Create: `k8s/admin-service.yml`
- Create: `k8s/frontend-deployment.yml`
- Create: `k8s/frontend-service.yml`
- Create: `k8s/ingress.yml`

Implements:
- Namespace: silk-and-shine
- PostgreSQL: StatefulSet (1 replica), 10Gi PVC, ClusterIP service on 5432
- Backend: Deployment (2 replicas), liveness/readiness probes on /actuator/health, ClusterIP on 8080
- Admin Panel: Deployment (1 replica), ClusterIP on 80
- Frontend: Deployment (1 replica), ClusterIP on 80
- ConfigMap: DB_HOST, DB_NAME, S3_BUCKET, S3_REGION, CORS_ORIGINS
- Secrets: DB_USERNAME, DB_PASSWORD, JWT_SECRET, S3_ACCESS_KEY, S3_SECRET_KEY (base64)
- Ingress: host-based routing: / → frontend, /api → backend, /admin → admin-panel

**Commit:** `feat: add Kubernetes deployment manifests`

---

### Task 24: Add docker-compose.prod.yml

**Files:**
- Create: `docker-compose.prod.yml`

Implements production compose with:
- Backend built from Dockerfile with prod profile
- Admin panel built and served via nginx
- Frontend served via nginx
- PostgreSQL with volume mount
- All environment variables from .env file

**Commit:** `feat: add production Docker Compose configuration`

---

## Phase 9: Testing & Verification

### Task 25: Add integration tests with Testcontainers

**Files:**
- Create: `backend/src/test/java/com/silkandshine/TestcontainersConfig.java`
- Create: `backend/src/test/java/com/silkandshine/contact/controller/ContactControllerIntegrationTest.java`
- Create: `backend/src/test/java/com/silkandshine/cms/controller/PublicCmsControllerIntegrationTest.java`
- Create: `backend/src/test/java/com/silkandshine/auth/controller/AuthControllerIntegrationTest.java`

Implements:
- Testcontainers PostgreSQL base config shared across tests
- Contact form: valid submit, validation errors, rate limiting
- Public CMS: services list returns seeded data, testimonials list, content by section
- Auth: login success, login wrong password, access protected endpoint without token

**Step 1: Run all tests**

```bash
cd backend && ./mvnw test
```

Expected: All tests pass.

**Commit:** `test: add integration tests with Testcontainers for all API endpoints`

---

### Task 26: End-to-end smoke test with Docker Compose

**Step 1: Build and start everything**

```bash
docker compose up --build -d
```

**Step 2: Verify all services are healthy**

```bash
docker compose ps
```

Expected: All 3 services running.

**Step 3: Test public endpoints**

```bash
# Frontend loads
curl -s http://localhost | head -5

# API serves services
curl -s http://localhost/api/services | jq '.[0].title'

# Contact form works
curl -X POST http://localhost/api/contact \
  -H "Content-Type: application/json" \
  -d '{"name":"Test","email":"test@test.com","phone":"1234567890","message":"Test message from smoke test"}'
```

**Step 4: Test admin flow**

```bash
# Login
TOKEN=$(curl -s -X POST http://localhost/api/admin/auth/login \
  -H "Content-Type: application/json" \
  -d '{"username":"admin","password":"admin123"}' | jq -r '.accessToken')

# View contacts
curl -s http://localhost/api/admin/contacts -H "Authorization: Bearer $TOKEN" | jq '.content | length'

# View stats
curl -s http://localhost/api/admin/stats/overview -H "Authorization: Bearer $TOKEN" | jq
```

**Step 5: Teardown**

```bash
docker compose down
```

**Commit:** `docs: add smoke test verification notes`

---

## Task Summary

| Phase | Tasks | Description |
|---|---|---|
| 1 - Scaffolding | 1-4 | Project structure, Spring Boot init, Docker Compose, Flyway migrations |
| 2 - Models | 5-6 | JPA entities and repositories |
| 3 - Security | 7 | JWT auth, Spring Security, CORS |
| 4 - Public API | 8-10 | Contact form, services/testimonials/content read, analytics tracking |
| 5 - Admin API | 11-14 | Contact management, CMS CRUD, S3 upload, stats |
| 6 - Frontend | 15 | Wire up JS to real API, fix existing bugs |
| 7 - Angular | 16-22 | Admin panel: scaffold, auth, login, dashboard, contacts, CMS editor, layout |
| 8 - Infra | 23-24 | Kubernetes manifests, production Docker Compose |
| 9 - Testing | 25-26 | Integration tests, end-to-end smoke test |

**Total: 26 tasks across 9 phases.**
