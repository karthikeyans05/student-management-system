-- Run this SQL script in MySQL Workbench or MySQL Command Line

-- Step 1: Create the database
CREATE DATABASE studentdb;

-- Step 2: Use the database
USE studentdb;

-- Step 3: Create the students table
CREATE TABLE students (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(50) NOT NULL,
    email VARCHAR(50),
    phone VARCHAR(15),
    course VARCHAR(30),
    age INT
);

-- Step 4: Insert some sample data (optional)
INSERT INTO students (name, email, phone, course, age) VALUES ('Rahul Sharma', 'rahul@gmail.com', '9876543210', 'BCA', 19);
INSERT INTO students (name, email, phone, course, age) VALUES ('Priya Nair', 'priya@gmail.com', '9123456789', 'MCA', 21);
INSERT INTO students (name, email, phone, course, age) VALUES ('Amit Kumar', 'amit@gmail.com', '9988776655', 'BSc CS', 20);

-- To check if data inserted correctly
SELECT * FROM students;
