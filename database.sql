CREATE DATABASE IF NOT EXISTS gamezone39;
USE gamezone39;

CREATE TABLE IF NOT EXISTS users (
    id INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(255) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    role VARCHAR(50) NOT NULL
);

CREATE TABLE IF NOT EXISTS products (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    category VARCHAR(255),
    price DOUBLE NOT NULL,
    stock INT NOT NULL
);

CREATE TABLE IF NOT EXISTS sales (
    id INT AUTO_INCREMENT PRIMARY KEY,
    product_id INT NOT NULL,
    quantity INT NOT NULL,
    total DOUBLE NOT NULL,
    sale_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (product_id) REFERENCES products(id)
);

-- Initial Data Seeding
INSERT INTO users (username, password, role) VALUES 
('admin', 'admin123', 'Manager'),
('assistant', 'assist123', 'Assistant');

INSERT INTO products (name, category, price, stock) VALUES
('PS5 Controller', 'Accessories', 69.99, 50),
('Elden Ring', 'Game', 59.99, 100),
('Gaming Headset', 'Accessories', 89.99, 30);
