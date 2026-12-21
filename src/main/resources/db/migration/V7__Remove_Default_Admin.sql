-- V1 used to create an "admin" account with a public password. Remove it from databases
-- where that password was never changed.
DELETE FROM admin_users WHERE username = 'admin' AND password_change_required;
