CREATE TABLE admin_users (
     id              BIGSERIAL       PRIMARY KEY,
     username        VARCHAR(50)     NOT NULL UNIQUE,
     password_hash   VARCHAR(255)    NOT NULL,
     email           VARCHAR(255),
     created_at      TIMESTAMP       NOT NULL DEFAULT NOW(),
     updated_at      TIMESTAMP       NOT NULL
);

CREATE INDEX idx_admin_users_username ON admin_users (username);
