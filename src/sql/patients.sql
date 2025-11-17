-- Create Database 
CREATE DATABASE  healthcare_system; 
USE healthcare_system; 
 
 
CREATE TABLE patients ( 
    patient_id VARCHAR(10) PRIMARY KEY, 
    name VARCHAR(100) NOT NULL, 
    age INT NOT NULL, 
    gender ENUM('M', 'F', 'Other'), 
    phone VARCHAR(15), 
    address TEXT, 
    emergency_contact VARCHAR(100), 
    blood_group VARCHAR(5), 
    allergies TEXT, 
    registration_date DATE 
); 
 