use healthcare_system;

CREATE TABLE doctors ( 
    doctor_id VARCHAR(10) PRIMARY KEY, 
    name VARCHAR(100) NOT NULL, 
    specialization VARCHAR(50), 
    department VARCHAR(50), 
    phone VARCHAR(15), 
    email VARCHAR(100), 
    availability ENUM('Available', 'On Leave', 'Emergency Only'), 
    consultation_fee DECIMAL(10,2) 
); 
