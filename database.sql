-- Create Database
CREATE DATABASE IF NOT EXISTS recommendation_db;
USE recommendation_db;

-- Users table
CREATE TABLE users (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100),
    email VARCHAR(100) UNIQUE,
    password VARCHAR(100)
);

-- Items table
CREATE TABLE items (
    id INT PRIMARY KEY AUTO_INCREMENT,
    title VARCHAR(100),
    category VARCHAR(50),
    rating DOUBLE
);

-- Ratings table
CREATE TABLE ratings (
    id INT PRIMARY KEY AUTO_INCREMENT,
    user_id INT,
    item_id INT,
    score DOUBLE,
    FOREIGN KEY(user_id) REFERENCES users(id),
    FOREIGN KEY(item_id) REFERENCES items(id)
);

-- Sample Data
INSERT INTO items(title,category,rating) VALUES
('Java Masterclass','programming',4.8),
('Python Course','programming',4.6),
('AI Basics','technology',4.7),
('Clean Code','programming',4.9);
