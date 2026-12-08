CREATE DATABASE IF NOT EXISTS course_db;
USE course_db;
CREATE TABLE IF NOT EXISTS enrollments (
    enrollment_id INT PRIMARY KEY AUTO_INCREMENT,
    student_name VARCHAR(100),
    email VARCHAR(100),
    course_name VARCHAR(100),
    course_fee DOUBLE,
    amount_paid DOUBLE,
    status VARCHAR(30)
);
