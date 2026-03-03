CREATE TABLE admin_users (
     id              BIGSERIAL       PRIMARY KEY,
     username        VARCHAR(50)     NOT NULL UNIQUE,
     password_hash   VARCHAR(255)    NOT NULL,
     email           VARCHAR(255),
     created_at      TIMESTAMP       NOT NULL DEFAULT NOW(),
     updated_at      TIMESTAMP       NOT NULL
);

CREATE INDEX idx_admin_users_username ON admin_users (username);

-- password: admin (BCrypt encoded)
INSERT INTO admin_users (username, password_hash, email, updated_at)
VALUES ('admin', '$2a$12$M1pPgpYIbq9p6eZLcDJI2uXb4mnC4leEQRAzdtpcUW9roZ5SJf.jK', 'admin@silkandshine.com', NOW());
