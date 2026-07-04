-- Smart Employee Leave & Attendance Management System
-- Database schema

CREATE DATABASE IF NOT EXISTS leave_attendance_db;
USE leave_attendance_db;

CREATE TABLE IF NOT EXISTS employee (
    emp_id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL,
    password VARCHAR(100) NOT NULL,
    department VARCHAR(50),
    role VARCHAR(20) DEFAULT 'EMPLOYEE'
);

CREATE TABLE IF NOT EXISTS leave_request (
    leave_id INT AUTO_INCREMENT PRIMARY KEY,
    emp_id INT,
    leave_type VARCHAR(50),
    from_date DATE,
    to_date DATE,
    reason VARCHAR(255),
    status VARCHAR(20) DEFAULT 'PENDING',
    applied_on TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (emp_id) REFERENCES employee(emp_id)
);

CREATE TABLE IF NOT EXISTS attendance (
    attendance_id INT AUTO_INCREMENT PRIMARY KEY,
    emp_id INT,
    att_date DATE,
    status VARCHAR(20),
    FOREIGN KEY (emp_id) REFERENCES employee(emp_id)
);

-- After registering your first user through the app's Register page,
-- promote it to ADMIN so you can test the approval workflow:
-- UPDATE employee SET role = 'ADMIN' WHERE email = 'youradmin@example.com';

-- Optional: sample data for quick manual testing
-- INSERT INTO employee (name, email, password, department, role)
-- VALUES ('Admin User', 'admin@company.com', 'admin123', 'HR', 'ADMIN');
