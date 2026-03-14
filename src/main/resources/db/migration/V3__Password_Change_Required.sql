ALTER TABLE admin_users ADD COLUMN password_change_required BOOLEAN NOT NULL DEFAULT false;
UPDATE admin_users SET password_change_required = true WHERE username = 'admin';
