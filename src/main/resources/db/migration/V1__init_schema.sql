-- Admin users
CREATE TABLE admin_users (
    id          BIGSERIAL PRIMARY KEY,
    username    VARCHAR(50) UNIQUE NOT NULL,
    password_hash VARCHAR(255) NOT NULL,
    email       VARCHAR(255),
    created_at  TIMESTAMP DEFAULT NOW()
);

-- Contact form submissions
CREATE TABLE contact_submissions (
    id          BIGSERIAL PRIMARY KEY,
    name        VARCHAR(100) NOT NULL,
    email       VARCHAR(255) NOT NULL,
    phone       VARCHAR(20) NOT NULL,
    message     TEXT NOT NULL,
    status      VARCHAR(20) DEFAULT 'NEW',
    admin_notes TEXT,
    created_at  TIMESTAMP DEFAULT NOW(),
    updated_at  TIMESTAMP
);

CREATE INDEX idx_contact_status ON contact_submissions(status);
CREATE INDEX idx_contact_created ON contact_submissions(created_at DESC);

-- Service items (CMS-managed)
CREATE TABLE service_items (
    id          BIGSERIAL PRIMARY KEY,
    title       VARCHAR(100) NOT NULL,
    price_min   DECIMAL(10, 2) NOT NULL,
    price_max   DECIMAL(10, 2) NOT NULL,
    duration    VARCHAR(50),
    description VARCHAR(500),
    sort_order  INT DEFAULT 0,
    active      BOOLEAN DEFAULT TRUE,
    created_at  TIMESTAMP DEFAULT NOW(),
    updated_at  TIMESTAMP
);

-- Testimonials (CMS-managed)
CREATE TABLE testimonials (
    id              BIGSERIAL PRIMARY KEY,
    author_name     VARCHAR(100) NOT NULL,
    author_location VARCHAR(100),
    text            TEXT NOT NULL,
    active          BOOLEAN DEFAULT TRUE,
    sort_order      INT DEFAULT 0,
    created_at      TIMESTAMP DEFAULT NOW()
);

-- Site content (key-value CMS store)
CREATE TABLE site_content (
    id            BIGSERIAL PRIMARY KEY,
    section       VARCHAR(50) NOT NULL,
    content_key   VARCHAR(100) NOT NULL,
    content_value TEXT,
    content_type  VARCHAR(20) DEFAULT 'text',
    updated_at    TIMESTAMP,
    UNIQUE (section, content_key)
);

CREATE INDEX idx_site_content_section ON site_content(section);

-- Page view analytics
CREATE TABLE page_views (
    id          BIGSERIAL PRIMARY KEY,
    page_path   VARCHAR(255),
    referrer    VARCHAR(500),
    user_agent  VARCHAR(500),
    ip_hash     VARCHAR(64),
    session_id  VARCHAR(100),
    created_at  TIMESTAMP DEFAULT NOW()
);

CREATE INDEX idx_pageviews_created ON page_views(created_at DESC);
CREATE INDEX idx_pageviews_path ON page_views(page_path);
