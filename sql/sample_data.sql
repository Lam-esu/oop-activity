USE secure_records_db;

-- BCrypt hash for password: Admin123!
INSERT INTO users (username, password_hash, full_name, role)
VALUES (
    'admin',
    '$2a$12$5HInY581bJU5MSYs4vH/YOzCAjt9Z/nq/T8zl9Hs6cMkgDVl7WqjS',
    'System Administrator',
    'ADMIN'
);

INSERT INTO records (title, description, category, created_by)
VALUES
('Laptop Inventory', 'Dell Latitude assigned to IT laboratory.', 'Equipment', 1),
('Student File', 'Sample student record for demonstration.', 'Student', 1),
('Maintenance Log', 'Projector maintenance completed.', 'Maintenance', 1);
