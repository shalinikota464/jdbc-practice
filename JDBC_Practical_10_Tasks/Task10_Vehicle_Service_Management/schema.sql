CREATE DATABASE IF NOT EXISTS vehicle_db;
USE vehicle_db;
CREATE TABLE IF NOT EXISTS vehicle_services (
    service_id INT PRIMARY KEY AUTO_INCREMENT,
    customer_name VARCHAR(100),
    vehicle_number VARCHAR(30),
    vehicle_model VARCHAR(100),
    service_type VARCHAR(100),
    service_charge DOUBLE,
    service_status VARCHAR(30)
);
