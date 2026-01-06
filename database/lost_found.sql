CREATE DATABASE campus_lost_found;
USE campus_lost_found;

CREATE TABLE users (
    user_id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100),
    email VARCHAR(100) UNIQUE,
    password VARCHAR(100),
    role VARCHAR(20)
);

CREATE TABLE lost_items (
    item_id INT PRIMARY KEY AUTO_INCREMENT,
    item_name VARCHAR(100),
    category VARCHAR(50),
    location VARCHAR(100),
    description TEXT,
    image_path VARCHAR(255),
    lost_date DATE,
    user_id INT
);

CREATE TABLE found_items (
    item_id INT PRIMARY KEY AUTO_INCREMENT,
    item_name VARCHAR(100),
    category VARCHAR(50),
    location VARCHAR(100),
    description TEXT,
    image_path VARCHAR(255),
    found_date DATE,
    user_id INT
);