package com.healthcare.DAO;

import com.healthcare.Model.Patient;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PatientDAO {

    // Add new patient - FIXED SQL SYNTAX
    public boolean addPatient(Patient patient) {
        String sql = "INSERT INTO patients (patient_id, name, age, gender, phone, address, emergency_contact, blood_group, allergies, registration_date) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, patient.getPatientId());
            pstmt.setString(2, patient.getName());
            pstmt.setInt(3, patient.getAge());
            pstmt.setString(4, patient.getGender());
            pstmt.setString(5, patient.getPhone());
            pstmt.setString(6, patient.getAddress());
            pstmt.setString(7, patient.getEmergencyContact());
            pstmt.setString(8, patient.getBloodGroup());
            pstmt.setString(9, patient.getAllergies());

            // Handle registration date - use current date if null
            if (patient.getRegistrationDate() != null) {
                pstmt.setDate(10, new java.sql.Date(patient.getRegistrationDate().getTime()));
            } else {
                pstmt.setDate(10, new java.sql.Date(System.currentTimeMillis()));
            }

            int rowsAffected = pstmt.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("✅ Patient added successfully: " + patient.getPatientId());
                return true;
            }

        } catch (SQLException e) {
            System.out.println("❌ Error adding patient: " + e.getMessage());
            if (e.getMessage().contains("Duplicate")) {
                System.out.println("❌ Patient ID already exists: " + patient.getPatientId());
            }
        }
        return false;
    }

    // Get patient by ID
    public Patient getPatientById(String patientId) {
        String sql = "SELECT * FROM patients WHERE patient_id = ?";
        Patient patient = null;

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, patientId);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                patient = new Patient();
                patient.setPatientId(rs.getString("patient_id"));
                patient.setName(rs.getString("name"));
                patient.setAge(rs.getInt("age"));
                patient.setGender(rs.getString("gender"));
                patient.setPhone(rs.getString("phone"));
                patient.setAddress(rs.getString("address"));
                patient.setEmergencyContact(rs.getString("emergency_contact"));
                patient.setBloodGroup(rs.getString("blood_group"));
                patient.setAllergies(rs.getString("allergies"));
                patient.setRegistrationDate(rs.getDate("registration_date"));
            }
            rs.close();
        } catch (SQLException e) {
            System.out.println("❌ Error getting patient: " + e.getMessage());
        }
        return patient;
    }

    // Get all patients
    public List<Patient> getAllPatients() {
        List<Patient> patients = new ArrayList<>();
        String sql = "SELECT * FROM patients ORDER BY registration_date DESC";

        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Patient patient = new Patient();
                patient.setPatientId(rs.getString("patient_id"));
                patient.setName(rs.getString("name"));
                patient.setAge(rs.getInt("age"));
                patient.setGender(rs.getString("gender"));
                patient.setPhone(rs.getString("phone"));
                patient.setAddress(rs.getString("address"));
                patient.setEmergencyContact(rs.getString("emergency_contact"));
                patient.setBloodGroup(rs.getString("blood_group"));
                patient.setAllergies(rs.getString("allergies"));
                patient.setRegistrationDate(rs.getDate("registration_date"));
                patients.add(patient);
            }
        } catch (SQLException e) {
            System.out.println("❌ Error getting patients: " + e.getMessage());
        }
        return patients;
    }

    // Update patient
    public boolean updatePatient(Patient patient) {
        String sql = "UPDATE patients SET name=?, age=?, gender=?, phone=?, address=?, emergency_contact=?, blood_group=?, allergies=? WHERE patient_id=?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, patient.getName());
            pstmt.setInt(2, patient.getAge());
            pstmt.setString(3, patient.getGender());
            pstmt.setString(4, patient.getPhone());
            pstmt.setString(5, patient.getAddress());
            pstmt.setString(6, patient.getEmergencyContact());
            pstmt.setString(7, patient.getBloodGroup());
            pstmt.setString(8, patient.getAllergies());
            pstmt.setString(9, patient.getPatientId());

            int rowsAffected = pstmt.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("✅ Patient updated successfully: " + patient.getPatientId());
                return true;
            }

        } catch (SQLException e) {
            System.out.println("❌ Error updating patient: " + e.getMessage());
        }
        return false;
    }

    // Delete patient
    public boolean deletePatient(String patientId) {
        String sql = "DELETE FROM patients WHERE patient_id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, patientId);
            int rowsAffected = pstmt.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("✅ Patient deleted successfully: " + patientId);
                return true;
            }

        } catch (SQLException e) {
            System.out.println("❌ Error deleting patient: " + e.getMessage());
        }
        return false;
    }

    // Search patients by name
    public List<Patient> searchPatientsByName(String name) {
        List<Patient> patients = new ArrayList<>();
        String sql = "SELECT * FROM patients WHERE name LIKE ? ORDER BY name";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, "%" + name + "%");
            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                Patient patient = new Patient();
                patient.setPatientId(rs.getString("patient_id"));
                patient.setName(rs.getString("name"));
                patient.setAge(rs.getInt("age"));
                patient.setGender(rs.getString("gender"));
                patient.setPhone(rs.getString("phone"));
                patient.setAddress(rs.getString("address"));
                patient.setEmergencyContact(rs.getString("emergency_contact"));
                patient.setBloodGroup(rs.getString("blood_group"));
                patient.setAllergies(rs.getString("allergies"));
                patient.setRegistrationDate(rs.getDate("registration_date"));
                patients.add(patient);
            }
            rs.close();
        } catch (SQLException e) {
            System.out.println("❌ Error searching patients: " + e.getMessage());
        }
        return patients;
    }
}