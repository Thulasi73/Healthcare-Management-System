use healthcare_system;

CREATE TABLE appointments ( 
    appointment_id VARCHAR(10) PRIMARY KEY, 
    patient_id VARCHAR(10), 
    doctor_id VARCHAR(10), 
    appointment_date DATE, 
    appointment_time TIME, 
    priority ENUM('LOW', 'NORMAL', 'HIGH', 'EMERGENCY'), 
    status ENUM('SCHEDULED', 'COMPLETED', 'CANCELLED', 'IN_PROGRESS'), 
    diagnosis TEXT, 
    prescription TEXT, 
    FOREIGN KEY (patient_id) REFERENCES patients(patient_id) ON DELETE CASCADE, 
    FOREIGN KEY (doctor_id) REFERENCES doctors(doctor_id) ON DELETE CASCADE 
); 