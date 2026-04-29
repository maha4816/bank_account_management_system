-- ===============================
-- DROP TABLES (optional - for rerun)
-- ===============================
DROP TABLE IF EXISTS accounts;
DROP TABLE IF EXISTS customers;

-- ===============================
-- CREATE TABLES
-- ===============================

CREATE TABLE customers (
    customer_id INT PRIMARY KEY,
    name VARCHAR(50) NOT NULL,
    city VARCHAR(50)
);

CREATE TABLE accounts (
    account_id INT PRIMARY KEY,
    customer_id INT UNIQUE,
    balance DECIMAL(10,2) CHECK (balance >= 0),
    account_type VARCHAR(20),
    FOREIGN KEY (customer_id) REFERENCES customers(customer_id)
);

-- ===============================
-- INSERT DATA
-- ===============================

INSERT INTO customers VALUES 
(1, 'maha', 'Hyderabad'),
(2, 'lakshmi', 'Chennai'),
(3, 'satya', 'Hyderabad');

INSERT INTO accounts VALUES 
(101, 1, 5000, 'Savings'),
(102, 2, 8000, 'Current'),
(103, 3, 3000, 'Savings');

-- ===============================
-- DML OPERATIONS
-- ===============================

-- Deposit ₹2000 into account 101
UPDATE accounts
SET balance = balance + 2000
WHERE account_id = 101;

-- Withdraw ₹1000 from account 102 (if sufficient balance)
UPDATE accounts
SET balance = balance - 1000
WHERE account_id = 102 AND balance >= 1000;

-- Delete accounts with balance < 2000
DELETE FROM accounts
WHERE balance < 2000;

-- ===============================
-- SELECT QUERIES
-- ===============================

-- Customers from Hyderabad
SELECT * FROM customers
WHERE city = 'Hyderabad';

-- Accounts with balance > 5000
SELECT * FROM accounts
WHERE balance > 5000;

-- Accounts sorted by balance (descending)
SELECT * FROM accounts
ORDER BY balance DESC;

-- ===============================
-- JOIN (BONUS - VERY IMPORTANT 🔥)
-- ===============================

-- Account with Customer Name
SELECT a.account_id, c.name, a.balance
FROM accounts a
JOIN customers c
ON a.customer_id = c.customer_id;