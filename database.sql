CREATE DATABASE IF NOT EXISTS hospital_management;
USE hospital_management;
CREATE TABLE IF NOT EXISTS patients (
  id INT AUTO_INCREMENT PRIMARY KEY, name VARCHAR(100) NOT NULL,
  email VARCHAR(150), phone VARCHAR(30), blood_group VARCHAR(10), ward_type VARCHAR(60)
);
CREATE TABLE IF NOT EXISTS doctors (
  id INT AUTO_INCREMENT PRIMARY KEY, name VARCHAR(100) NOT NULL, department VARCHAR(100),
  experience INT, qualification VARCHAR(120), consultation DECIMAL(10,2)
);
CREATE TABLE IF NOT EXISTS appointments (
  id INT AUTO_INCREMENT PRIMARY KEY, department VARCHAR(100), patient_name VARCHAR(100),
  doctor_name VARCHAR(100), visit_date DATE, visit_time TIME, room_no VARCHAR(30), status VARCHAR(30) DEFAULT 'Scheduled'
);
