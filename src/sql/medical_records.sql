CREATE TABLE medical_records ( 
    record_id INT AUTO_INCREMENT PRIMARY KEY, 
    patient_id VARCHAR(10), 
    doctor_id VARCHAR(10), 
    visit_date DATE, 
    diagnosis TEXT, 
    treatment TEXT, 
    medication_prescribed TEXT, 
    notes TEXT, 
    FOREIGN KEY (patient_id) REFERENCES patients(patient_id) ON DELETE CASCADE, 
    FOREIGN KEY (doctor_id) REFERENCES doctors(doctor_id) ON DELETE CASCADE 
);