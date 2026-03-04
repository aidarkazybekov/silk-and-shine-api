CREATE TABLE IF NOT EXISTS contact (
    id              BIGSERIAL       PRIMARY KEY,
    name            VARCHAR(100)    NOT NULL,
    email           VARCHAR(255)    NOT NULL,
    phone           VARCHAR(16)     NOT NULL,
    message         TEXT            NOT NULL,
    status          VARCHAR(20)     NOT NULL DEFAULT 'NEW',
    admin_notes     TEXT,
    created_at      TIMESTAMP       NOT NULL DEFAULT NOW(),
    updated_at      TIMESTAMP       NOT NULL DEFAULT NOW()
);

CREATE INDEX idx_contact_status ON contact (status);
CREATE INDEX idx_contact_created_at ON contact (created_at);
