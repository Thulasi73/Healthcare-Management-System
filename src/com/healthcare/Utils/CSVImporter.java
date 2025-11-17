package com.healthcare.Utils;

import com.healthcare.Model.Patient;
import com.healthcare.Model.Doctor;
import com.healthcare.Model.Appointment;
import com.healthcare.Model.MedicalRecord;
import java.io.*;
import java.text.SimpleDateFormat;
import java.util.*;

public class CSVImporter {

    // ==================== PATIENT METHODS ====================
   public  static List<Patient> importPatientsFromCSV(String filePath) {
        List<Patient> patients = new ArrayList<>();
        int lineNumber = 0;
        int successCount = 0;

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            boolean isFirstLine = true;

            while ((line = br.readLine()) != null) {
                lineNumber++;

                if (isFirstLine) {
                    isFirstLine = false;
                    continue;
                }

                if (line.trim().isEmpty()) continue;

                try {
                    String[] data = parseCSVLine(line);

                    // Now we have 10 fields including registration_date
                    if (data.length >= 10) {
                        Patient patient = new Patient();
                        patient.setPatientId(data[0].trim());
                        patient.setName(data[1].trim());
                        patient.setAge(Integer.parseInt(data[2].trim()));
                        patient.setGender(data[3].trim());
                        patient.setPhone(data[4].trim());
                        patient.setAddress(data[5].trim());
                        patient.setEmergencyContact(data[6].trim());
                        patient.setBloodGroup(data[7].trim());
                        patient.setAllergies(data[8].trim());

                        // Parse registration date
                        try {
                            if (data[9] != null && !data[9].trim().isEmpty()) {
                                SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
                                Date regDate = dateFormat.parse(data[9].trim());
                                patient.setRegistrationDate(regDate);
                            } else {
                                patient.setRegistrationDate(new Date());
                            }
                        } catch (Exception e) {
                            patient.setRegistrationDate(new Date());
                        }

                        patients.add(patient);
                        successCount++;
                    } else {
                        System.out.println("❌ Skipping line " + lineNumber + ": Insufficient data fields. Found " + data.length + ", expected 10");
                    }

                } catch (NumberFormatException e) {
                    System.out.println("❌ Skipping line " + lineNumber + ": Invalid number format for age");
                } catch (Exception e) {
                    System.out.println("❌ Skipping line " + lineNumber + ": " + e.getMessage());
                }
            }

            System.out.println("✅ Successfully parsed " + successCount + " patients from CSV");

        } catch (FileNotFoundException e) {
            System.out.println("❌ File not found: " + filePath);
        } catch (IOException e) {
            System.out.println("❌ Error reading CSV file: " + e.getMessage());
        }

        return patients;
    }

    public static void exportPatientsToCSV(List<Patient> patients, String filePath) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(filePath))) {
            // Updated header to include registration_date
            writer.println("patient_id,name,age,gender,phone,address,emergency_contact,blood_group,allergies,registration_date");

            SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");

            for (Patient patient : patients) {
                String regDate = "";
                if (patient.getRegistrationDate() != null) {
                    regDate = dateFormat.format(patient.getRegistrationDate());
                }

                writer.println(
                        escapeCSV(patient.getPatientId()) + "," +
                                escapeCSV(patient.getName()) + "," +
                                patient.getAge() + "," +
                                escapeCSV(patient.getGender()) + "," +
                                escapeCSV(patient.getPhone()) + "," +
                                escapeCSV(patient.getAddress()) + "," +
                                escapeCSV(patient.getEmergencyContact()) + "," +
                                escapeCSV(patient.getBloodGroup()) + "," +
                                escapeCSV(patient.getAllergies()) + "," +
                                regDate
                );
            }

            System.out.println("✅ Successfully exported " + patients.size() + " patients to: " + filePath);

        } catch (IOException e) {
            System.out.println("❌ Error writing to CSV file: " + e.getMessage());
        }
    }

    // ==================== DOCTOR METHODS ====================
    public static List<Doctor> importDoctorsFromCSV(String filePath) {
        List<Doctor> doctors = new ArrayList<>();
        int lineNumber = 0;
        int successCount = 0;

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            boolean isFirstLine = true;

            while ((line = br.readLine()) != null) {
                lineNumber++;

                if (isFirstLine) {
                    isFirstLine = false;
                    continue;
                }

                if (line.trim().isEmpty()) continue;

                try {
                    String[] data = parseCSVLine(line);

                    if (data.length >= 8) {
                        Doctor doctor = new Doctor();
                        doctor.setDoctorId(data[0].trim());
                        doctor.setName(data[1].trim());
                        doctor.setSpecialization(data[2].trim());
                        doctor.setDepartment(data[3].trim());
                        doctor.setPhone(data[4].trim());
                        doctor.setEmail(data[5].trim());
                        doctor.setAvailability(data[6].trim());
                        doctor.setConsultationFee(Double.parseDouble(data[7].trim()));

                        doctors.add(doctor);
                        successCount++;
                    } else {
                        System.out.println(" ❌ Skipping line " + lineNumber + ": Insufficient data fields for doctor");
                    }

                } catch (Exception e) {
                    System.out.println(" ❌ Skipping line " + lineNumber + ": " + e.getMessage());
                }
            }

            System.out.println(" ✅ Successfully parsed " + successCount + " doctors from CSV");

        } catch (FileNotFoundException e) {
            System.out.println(" ❌ File not found: " + filePath);
        } catch (IOException e) {
            System.out.println(" ❌ Error reading CSV file: " + e.getMessage());
        }

        return doctors;
    }

    public static void exportDoctorsToCSV(List<Doctor> doctors, String filePath) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(filePath))) {
            writer.println("doctor_id,name,specialization,department,phone,email,availability,consultation_fee");

            for (Doctor doctor : doctors) {
                writer.println(
                        escapeCSV(doctor.getDoctorId()) + "," +
                                escapeCSV(doctor.getName()) + "," +
                                escapeCSV(doctor.getSpecialization()) + "," +
                                escapeCSV(doctor.getDepartment()) + "," +
                                escapeCSV(doctor.getPhone()) + "," +
                                escapeCSV(doctor.getEmail()) + "," +
                                escapeCSV(doctor.getAvailability()) + "," +
                                doctor.getConsultationFee()
                );
            }

            System.out.println(" ✅ Successfully exported " + doctors.size() + " doctors to: " + filePath);

        } catch (IOException e) {
            System.out.println(" ❌ Error writing to CSV file: " + e.getMessage());
        }
    }

    // ==================== APPOINTMENT METHODS ====================
    // In the importAppointmentsFromCSV method, replace the time parsing section:
    public static List<Appointment> importAppointmentsFromCSV(String filePath) {
        List<Appointment> appointments = new ArrayList<>();
        int lineNumber = 0;
        int successCount = 0;

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            boolean isFirstLine = true;

            while ((line = br.readLine()) != null) {
                lineNumber++;

                if (isFirstLine) {
                    isFirstLine = false;
                    continue;
                }

                if (line.trim().isEmpty()) continue;

                try {
                    String[] data = parseCSVLine(line);

                    if (data.length >= 9) {
                        Appointment appointment = new Appointment();
                        appointment.setAppointmentId(data[0].trim());
                        appointment.setPatientId(data[1].trim());
                        appointment.setDoctorId(data[2].trim());

                        // Parse date
                        try {
                            appointment.setAppointmentDate(new SimpleDateFormat("yyyy-MM-dd").parse(data[3].trim()));
                        } catch (Exception e) {
                            appointment.setAppointmentDate(new Date());
                        }

                        // Set time as String directly (no conversion to java.sql.Time)
                        appointment.setAppointmentTime(data[4].trim());

                        appointment.setPriority(data[5].trim());
                        appointment.setStatus(data[6].trim());
                        appointment.setDiagnosis(data[7].trim());
                        appointment.setPrescription(data[8].trim());

                        appointments.add(appointment);
                        successCount++;
                    } else {
                        System.out.println(" ❌ Skipping line " + lineNumber + ": Insufficient data fields for appointment");
                    }

                } catch (Exception e) {
                    System.out.println(" ❌ Skipping line " + lineNumber + ": " + e.getMessage());
                    e.printStackTrace(); // Add this for debugging
                }
            }

            System.out.println(" ✅ Successfully parsed " + successCount + " appointments from CSV");

        } catch (FileNotFoundException e) {
            System.out.println(" ❌ File not found: " + filePath);
        } catch (IOException e) {
            System.out.println(" ❌ Error reading CSV file: " + e.getMessage());
        }

        return appointments;
    }

    public static void exportAppointmentsToCSV(List<Appointment> appointments, String filePath) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(filePath))) {
            writer.println("appointment_id,patient_id,doctor_id,appointment_date,appointment_time,priority,status,diagnosis,prescription");

            for (Appointment appointment : appointments) {
                String date = appointment.getAppointmentDate() != null ?
                        new SimpleDateFormat("yyyy-MM-dd").format(appointment.getAppointmentDate()) : "";
                String time = appointment.getAppointmentTime() != null ?
                        appointment.getAppointmentTime().toString().substring(0, 5) : "";

                writer.println(
                        escapeCSV(appointment.getAppointmentId()) + "," +
                                escapeCSV(appointment.getPatientId()) + "," +
                                escapeCSV(appointment.getDoctorId()) + "," +
                                date + "," +
                                time + "," +
                                escapeCSV(appointment.getPriority()) + "," +
                                escapeCSV(appointment.getStatus()) + "," +
                                escapeCSV(appointment.getDiagnosis()) + "," +
                                escapeCSV(appointment.getPrescription())
                );
            }

            System.out.println(" ✅ Successfully exported " + appointments.size() + " appointments to: " + filePath);

        } catch (IOException e) {
            System.out.println(" ❌ Error writing to CSV file: " + e.getMessage());
        }
    }

    // ==================== MEDICAL RECORDS METHODS ====================
    public static List<MedicalRecord> importMedicalRecordsFromCSV(String filePath) {
        List<MedicalRecord> medicalRecords = new ArrayList<>();
        int lineNumber = 0;
        int successCount = 0;

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            boolean isFirstLine = true;

            while ((line = br.readLine()) != null) {
                lineNumber++;

                if (isFirstLine) {
                    isFirstLine = false;
                    continue;
                }

                if (line.trim().isEmpty()) continue;

                try {
                    String[] data = parseCSVLine(line);

                    if (data.length >= 7) {
                        MedicalRecord record = new MedicalRecord();
                        record.setPatientId(data[0].trim());
                        record.setDoctorId(data[1].trim());

                        // Parse visit date
                        try {
                            record.setVisitDate(new SimpleDateFormat("yyyy-MM-dd").parse(data[2].trim()));
                        } catch (Exception e) {
                            record.setVisitDate(new Date());
                        }

                        record.setDiagnosis(data[3].trim());
                        record.setTreatment(data[4].trim());
                        record.setMedicationPrescribed(data[5].trim());
                        record.setNotes(data[6].trim());

                        medicalRecords.add(record);
                        successCount++;
                    } else {
                        System.out.println(" ❌ Skipping line " + lineNumber + ": Insufficient data fields for medical record");
                    }

                } catch (Exception e) {
                    System.out.println(" ❌ Skipping line " + lineNumber + ": " + e.getMessage());
                }
            }

            System.out.println(" ✅ Successfully parsed " + successCount + " medical records from CSV");

        } catch (FileNotFoundException e) {
            System.out.println(" ❌ File not found: " + filePath);
        } catch (IOException e) {
            System.out.println(" ❌ Error reading CSV file: " + e.getMessage());
        }

        return medicalRecords;
    }

    public static void exportMedicalRecordsToCSV(List<MedicalRecord> medicalRecords, String filePath) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(filePath))) {
            writer.println("patient_id,doctor_id,visit_date,diagnosis,treatment,medication_prescribed,notes");

            for (MedicalRecord record : medicalRecords) {
                String visitDate = record.getVisitDate() != null ?
                        new SimpleDateFormat("yyyy-MM-dd").format(record.getVisitDate()) : "";

                writer.println(
                        escapeCSV(record.getPatientId()) + "," +
                                escapeCSV(record.getDoctorId()) + "," +
                                visitDate + "," +
                                escapeCSV(record.getDiagnosis()) + "," +
                                escapeCSV(record.getTreatment()) + "," +
                                escapeCSV(record.getMedicationPrescribed()) + "," +
                                escapeCSV(record.getNotes())
                );
            }

            System.out.println(" ✅ Successfully exported " + medicalRecords.size() + " medical records to: " + filePath);

        } catch (IOException e) {
            System.out.println(" ❌ Error writing to CSV file: " + e.getMessage());
        }
    }

    // ==================== HELPER METHODS ====================
    private static String[] parseCSVLine(String line) {
        List<String> result = new ArrayList<>();
        boolean inQuotes = false;
        StringBuilder field = new StringBuilder();

        for (char c : line.toCharArray()) {
            if (c == '"') {
                inQuotes = !inQuotes;
            } else if (c == ',' && !inQuotes) {
                result.add(field.toString());
                field.setLength(0);
            } else {
                field.append(c);
            }
        }

        result.add(field.toString());
        return result.toArray(new String[0]);
    }

    private static String escapeCSV(String field) {
        if (field == null) return "";
        if (field.contains(",") || field.contains("\"") || field.contains("\n")) {
            return "\"" + field.replace("\"", "\"\"") + "\"";
        }
        return field;
    }
}