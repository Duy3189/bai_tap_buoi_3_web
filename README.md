Thêm cơ sở dữ liệu:
CREATE DATABASE IF NOT EXISTS category_db;
USE category_db;

-- Create users table
CREATE TABLE users (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL,
    full_name VARCHAR(100) NOT NULL,
    role_id INT NOT NULL
);

-- Create categories table
CREATE TABLE categories (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    description TEXT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    user_id BIGINT NOT NULL,
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE
);

-- Insert sample data
INSERT INTO users (username, password, full_name, role_id) VALUES
('user1', 'password', 'User One', 1),
('manager1', 'password', 'Manager One', 2),
('admin1', 'password', 'Admin One', 3);

INSERT INTO categories (name, description, user_id) VALUES
('Category 1', 'Description for category 1', 1),
('Category 2', 'Description for category 2', 1),
('Category 3', 'Description for category 3', 2),
('Category 4', 'Description for category 4', 3);
