CREATE DATABASE IF NOT EXISTS bank_db;
USE bank_db;
CREATE TABLE IF NOT EXISTS accounts (
    account_id INT PRIMARY KEY AUTO_INCREMENT,
    account_holder VARCHAR(100),
    account_number VARCHAR(30) UNIQUE,
    balance DECIMAL(12,2)
);
