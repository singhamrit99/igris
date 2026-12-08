
-- =========================================
-- DATABASE
-- =========================================

CREATE DATABASE IF NOT EXISTS finance_management;

USE finance_management;


-- =========================================
-- 1. USER TABLE
-- =========================================

CREATE TABLE `User` (
    user_id INT AUTO_INCREMENT PRIMARY KEY,
    firstname VARCHAR(100) NOT NULL,
    lastname VARCHAR(100) NOT NULL,
    username VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    email VARCHAR(255) NOT NULL UNIQUE,
    telephone_number VARCHAR(20)
);


-- =========================================
-- 2. ACCOUNT TABLE
-- =========================================

CREATE TABLE `Account` (
    account_id INT AUTO_INCREMENT PRIMARY KEY,
    user_id INT NOT NULL,
    account_name VARCHAR(100) NOT NULL,

    creation_date DATETIME NOT NULL
        DEFAULT CURRENT_TIMESTAMP,

    status ENUM('ACTIVE', 'INACTIVE', 'CLOSED')
        NOT NULL DEFAULT 'ACTIVE',

    current_balance DECIMAL(15,2)
        NOT NULL DEFAULT 0.00,

    currency CHAR(3)
        NOT NULL DEFAULT 'EUR',

    description TEXT,

    CONSTRAINT fk_account_user
        FOREIGN KEY (user_id)
        REFERENCES `User`(user_id)
        ON DELETE CASCADE
        ON UPDATE CASCADE
);


-- =========================================
-- 3. TRANSACTION TABLE
-- =========================================

CREATE TABLE `Transaction` (
    transaction_id BIGINT AUTO_INCREMENT PRIMARY KEY,
    account_id INT NOT NULL,

    amount DECIMAL(15,2) NOT NULL,

    transaction_type ENUM('INCOME', 'EXPENSE', 'TRANSFER')
        NOT NULL,

    transaction_date DATETIME NOT NULL
        DEFAULT CURRENT_TIMESTAMP,

    beneficiary_account VARCHAR(100),

    notes TEXT,

    CONSTRAINT fk_transaction_account
        FOREIGN KEY (account_id)
        REFERENCES `Account`(account_id)
        ON DELETE RESTRICT
        ON UPDATE CASCADE,

    CONSTRAINT chk_transaction_amount
        CHECK (amount > 0)
);


-- =========================================
-- 4. INDEXES
-- =========================================

CREATE INDEX idx_account_user
    ON `Account`(user_id);

CREATE INDEX idx_transaction_account
    ON `Transaction`(account_id);

CREATE INDEX idx_transaction_date
    ON `Transaction`(transaction_date);

CREATE INDEX idx_transaction_type
    ON `Transaction`(transaction_type);
