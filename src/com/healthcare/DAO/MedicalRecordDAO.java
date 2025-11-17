package com.healthcare.DAO;

import com.healthcare. Model.MedicalRecord;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MedicalRecordDAO {

    // Add medical record
    public boolean addMedicalRecord(MedicalRecord record) {
        String sql = "INSERT INTO medical_records (patient_id, doctor_id, visit_date, diagnosis, " +
       " treatment, medication_prescribed, notes) VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, record.getPatientId());
            pstmt.setString(2, record.getDoctorId());
            pstmt.setDate(3, new java.sql.Date(record.getVisitDate().getTime()));
            pstmt.setString(4, record.getDiagnosis());
            pstmt.setString(5, record.getTreatment());
            pstmt.setString(6, record.getMedicationPrescribed());
            pstmt.setString(7, record.getNotes());

            return pstmt.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("❌ Error adding medical record: " + e.getMessage());
            return false;
        }
    }

    // Get medical records by patient
    public List<MedicalRecord> getMedicalRecordsByPatient(String patientId) {
        List<MedicalRecord> records = new ArrayList<>();
        String sql = "SELECT mr.*, d.name as doctor_name FROM medical_records mr " +
                "JOIN doctors d ON mr.doctor_id = d.doctor_id " +
                "WHERE mr.patient_id = ? ORDER BY mr.visit_date DESC";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, patientId);
            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                MedicalRecord record = new MedicalRecord();
                record.setRecordId(rs.getInt("record_id"));
                record.setPatientId(rs.getString("patient_id"));
                record.setDoctorId(rs.getString("doctor_id"));
                record.setVisitDate(rs.getDate("visit_date"));
                record.setDiagnosis(rs.getString("diagnosis"));
                record.setTreatment(rs.getString("treatment"));
                record.setMedicationPrescribed(rs.getString("medication_prescribed"));
                record.setNotes(rs.getString("notes"));
                records.add(record);
            }
            rs.close();
        } catch (SQLException e) {
            System.out.println("❌ Error getting medical records: " + e.getMessage());
        }
        return records;
    }

    // Get all medical records
    public List<MedicalRecord> getAllMedicalRecords() {
        List<MedicalRecord> records = new ArrayList<>();
        String sql = "SELECT mr.*, p.name as patient_name, d.name as doctor_name " +
                "FROM medical_records mr " +
                "JOIN patients p ON mr.patient_id = p.patient_id " +
                "JOIN doctors d ON mr.doctor_id = d.doctor_id " +
                "ORDER BY mr.visit_date DESC";

        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                MedicalRecord record = new MedicalRecord();
                record.setRecordId(rs.getInt("record_id"));
                record.setPatientId(rs.getString("patient_id"));
                record.setDoctorId(rs.getString("doctor_id"));
                record.setVisitDate(rs.getDate("visit_date"));
                record.setDiagnosis(rs.getString("diagnosis"));
                record.setTreatment(rs.getString("treatment"));
                record.setMedicationPrescribed(rs.getString("medication_prescribed"));
                record.setNotes(rs.getString("notes"));
                records.add(record);
            }
        } catch (SQLException e) {
            System.out.println("❌ Error getting all medical records: " + e.getMessage());
        }
        return records;
    }

    // Get medical record by ID
    public MedicalRecord getMedicalRecordById(int recordId) {
        String sql = "SELECT * FROM medical_records WHERE record_id = ?";
        MedicalRecord record = null;

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, recordId);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                record = new MedicalRecord();
                record.setRecordId(rs.getInt("record_id"));
                record.setPatientId(rs.getString("patient_id"));
                record.setDoctorId(rs.getString("doctor_id"));
                record.setVisitDate(rs.getDate("visit_date"));
                record.setDiagnosis(rs.getString("diagnosis"));
                record.setTreatment(rs.getString("treatment"));
                record.setMedicationPrescribed(rs.getString("medication_prescribed"));
                record.setNotes(rs.getString("notes"));
            }
            rs.close();
        } catch (SQLException e) {
            System.out.println("❌ Error getting medical record: " + e.getMessage());
        }
        return record;
    }

    // Update medical record
    public boolean updateMedicalRecord(MedicalRecord record) {
        String sql = "UPDATE medical_records SET diagnosis=?, treatment=?, " +
       " medication_prescribed=?, notes=? WHERE record_id=?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, record.getDiagnosis());
            pstmt.setString(2, record.getTreatment());
            pstmt.setString(3, record.getMedicationPrescribed());
            pstmt.setString(4, record.getNotes());
            pstmt.setInt(5, record.getRecordId());

            return pstmt.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("❌ Error updating medical record: " + e.getMessage());
            return false;
        }
    }
}

