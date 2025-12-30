-- =====================================================
-- Email Marketing Tool - Database Setup Script
-- =====================================================
-- Run this script in MySQL to create the required database and tables

-- Create database
CREATE DATABASE IF NOT EXISTS email;

-- Use the database
USE email;

-- Create employee records table
CREATE TABLE IF NOT EXISTS emprecord (
    emp_id INT PRIMARY KEY,
    emp_name VARCHAR(255) NOT NULL,
    login VARCHAR(255) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL
);

-- Verify table structure
DESCRIBE emprecord;

-- =====================================================
-- Sample Data (Optional)
-- =====================================================

-- Insert sample employee
INSERT INTO emprecord (emp_id, emp_name, login, password)
VALUES (101, 'John Doe', 'john@company.com', '12345');

-- Insert another sample employee
INSERT INTO emprecord (emp_id, emp_name, login, password)
VALUES (102, 'Jane Smith', 'jane@company.com', 'password123');

-- Verify data insertion
SELECT * FROM emprecord;

-- =====================================================
-- Useful Queries
-- =====================================================

-- View all employees
-- SELECT * FROM emprecord;

-- Find employee by login
-- SELECT * FROM emprecord WHERE login = 'john@company.com';

-- Delete employee
-- DELETE FROM emprecord WHERE emp_id = 101;

-- Update employee password
-- UPDATE emprecord SET password = 'newpassword' WHERE emp_id = 101;

-- =====================================================
-- Cleanup (if needed)
-- =====================================================

-- Drop table
-- DROP TABLE IF EXISTS emprecord;

-- Drop database
-- DROP DATABASE IF EXISTS email;
