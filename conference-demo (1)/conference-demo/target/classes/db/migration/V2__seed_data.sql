INSERT INTO users (username, email, password, created_at)
VALUES ('admin', 'admin@test.com', 'password123', CURRENT_TIMESTAMP);

INSERT INTO projects (name, description, created_at, owner_id)
VALUES ('Demo Project', 'Initial project', CURRENT_TIMESTAMP, 1);