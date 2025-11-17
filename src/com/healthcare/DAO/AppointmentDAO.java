package com.healthcare.DAO;

import com.healthcare.Model.Appointment;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AppointmentDAO {

    // Add appointment with all fields (for CSV import)
    public boolean addAppointment(Appointment appointment) {
        String sql = "INSERT INTO appointments (appointment_id, patient_id, doctor_id, " +
                "appointment_date, appointment_time, priority, status, diagnosis, prescription) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, appointment.getAppointmentId());
            pstmt.setString(2, appointment.getPatientId());
            pstmt.setString(3, appointment.getDoctorId());

            if (appointment.getAppointmentDate() != null) {
                pstmt.setDate(4, new java.sql.Date(appointment.getAppointmentDate().getTime()));
            } else {
                pstmt.setDate(4, null);
            }

            pstmt.setString(5, appointment.getAppointmentTime());
            pstmt.setString(6, appointment.getPriority());
            pstmt.setString(7, appointment.getStatus());
            pstmt.setString(8, appointment.getDiagnosis());
            pstmt.setString(9, appointment.getPrescription());

            int rowsAffected = pstmt.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println(" ✅ Appointment added successfully: " + appointment.getAppointmentId());
                return true;
            }

        } catch (SQLException e) {
            System.out.println("❌ Error adding appointment: " + e.getMessage());
            if (e.getMessage().contains("Duplicate")) {
                System.out.println(" ❌ Appointment ID already exists: " + appointment.getAppointmentId());
            } else if (e.getMessage().contains("foreign key")) {
                System.out.println(" ❌ Patient or Doctor ID does not exist");
            }
        }
        return false;
    }

    // Schedule new appointment
    public boolean scheduleAppointment(Appointment appointment) {
        String sql = "INSERT INTO appointments (appointment_id, patient_id, doctor_id, "+
                " appointment_date, appointment_time, priority, status) VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, appointment.getAppointmentId());
            pstmt.setString(2, appointment.getPatientId());
            pstmt.setString(3, appointment.getDoctorId());
            pstmt.setDate(4, new java.sql.Date(appointment.getAppointmentDate().getTime()));
            pstmt.setString(5, appointment.getAppointmentTime());
            pstmt.setString(6, appointment.getPriority());
            pstmt.setString(7, appointment.getStatus());

            return pstmt.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("❌ Error scheduling appointment: " + e.getMessage());
            return false;
        }
    }

    // Get appointments by doctor and date
    public List<Appointment> getAppointmentsByDoctor(String doctorId, java.util.Date date) {
        List<Appointment> appointments = new ArrayList<>();
        String sql = "SELECT * FROM appointments WHERE doctor_id = ? AND "+
                "appointment_date = ? ORDER BY appointment_time";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, doctorId);
            pstmt.setDate(2, new java.sql.Date(date.getTime()));
            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                Appointment appointment = new Appointment();
                appointment.setAppointmentId(rs.getString("appointment_id"));
                appointment.setPatientId(rs.getString("patient_id"));
                appointment.setDoctorId(rs.getString("doctor_id"));
                appointment.setAppointmentDate(rs.getDate("appointment_date"));
                appointment.setAppointmentTime(rs.getString("appointment_time"));
                appointment.setPriority(rs.getString("priority"));
                appointment.setStatus(rs.getString("status"));
                appointment.setDiagnosis(rs.getString("diagnosis"));
                appointment.setPrescription(rs.getString("prescription"));
                appointments.add(appointment);
            }
            rs.close();
        } catch (SQLException e) {
            System.out.println("❌ Error getting appointments: " + e.getMessage());
        }
        return appointments;
    }

    // Get all appointments
    public List<Appointment> getAllAppointments() {
        List<Appointment> appointments = new ArrayList<>();
        String sql = "SELECT * FROM appointments ORDER BY appointment_date DESC, appointment_time DESC";

        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Appointment appointment = new Appointment();
                appointment.setAppointmentId(rs.getString("appointment_id"));
                appointment.setPatientId(rs.getString("patient_id"));
                appointment.setDoctorId(rs.getString("doctor_id"));
                appointment.setAppointmentDate(rs.getDate("appointment_date"));
                appointment.setAppointmentTime(rs.getString("appointment_time"));
                appointment.setPriority(rs.getString("priority"));
                appointment.setStatus(rs.getString("status"));
                appointment.setDiagnosis(rs.getString("diagnosis"));
                appointment.setPrescription(rs.getString("prescription"));
                appointments.add(appointment);
            }
        } catch (SQLException e) {
            System.out.println("❌ Error getting all appointments: " + e.getMessage());
        }
        return appointments;
    }

    // Update appointment status
    public boolean updateAppointmentStatus(String appointmentId, String status) {
        String sql = "UPDATE appointments SET status = ? WHERE appointment_id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, status);
            pstmt.setString(2, appointmentId);
            return pstmt.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("❌ Error updating appointment status: " + e.getMessage());
            return false;
        }
    }

    // Add medical record to appointment
    public boolean addMedicalRecord(String appointmentId, String diagnosis, String prescription) {
        String sql = "UPDATE appointments SET diagnosis = ?, prescription = ?, status = 'COMPLETED' WHERE appointment_id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, diagnosis);
            pstmt.setString(2, prescription);
            pstmt.setString(3, appointmentId);
            return pstmt.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("❌ Error adding medical record: " + e.getMessage());
            return false;
        }
    }

    // Get emergency appointments
    public List<Appointment> getEmergencyAppointments() {
        List<Appointment> appointments = new ArrayList<>();
        String sql = "SELECT * FROM appointments WHERE priority IN ('EMERGENCY', 'HIGH') " +
                "AND status = 'SCHEDULED' ORDER BY appointment_date, appointment_time";

        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Appointment appointment = new Appointment();
                appointment.setAppointmentId(rs.getString("appointment_id"));
                appointment.setPatientId(rs.getString("patient_id"));
                appointment.setDoctorId(rs.getString("doctor_id"));
                appointment.setAppointmentDate(rs.getDate("appointment_date"));
                appointment.setAppointmentTime(rs.getString("appointment_time"));
                appointment.setPriority(rs.getString("priority"));
                appointment.setStatus(rs.getString("status"));
                appointments.add(appointment);
            }
        } catch (SQLException e) {
            System.out.println("❌ Error getting emergency appointments: " + e.getMessage());
        }
        return appointments;
    }

    // Get appointment by ID
    public Appointment getAppointmentById(String appointmentId) {
        String sql = "SELECT * FROM appointments WHERE appointment_id = ?";
        Appointment appointment = null;

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, appointmentId);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                appointment = new Appointment();
                appointment.setAppointmentId(rs.getString("appointment_id"));
                appointment.setPatientId(rs.getString("patient_id"));
                appointment.setDoctorId(rs.getString("doctor_id"));
                appointment.setAppointmentDate(rs.getDate("appointment_date"));
                appointment.setAppointmentTime(rs.getString("appointment_time"));
                appointment.setPriority(rs.getString("priority"));
                appointment.setStatus(rs.getString("status"));
                appointment.setDiagnosis(rs.getString("diagnosis"));
                appointment.setPrescription(rs.getString("prescription"));
            }
            rs.close();
        } catch (SQLException e) {
            System.out.println("❌ Error getting appointment: " + e.getMessage());
        }
        return appointment;
    }

    // Cancel appointment
    public boolean cancelAppointment(String appointmentId) {
        String sql = "UPDATE appointments SET status = 'CANCELLED' WHERE appointment_id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, appointmentId);
            return pstmt.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("❌ Error cancelling appointment: " + e.getMessage());
            return false;
        }
    }

    // Delete appointment
    public boolean deleteAppointment(String appointmentId) {
        String sql = "DELETE FROM appointments WHERE appointment_id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, appointmentId);
            return pstmt.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("❌ Error deleting appointment: " + e.getMessage());
            return false;
        }
    }

    // Get appointments by patient ID
    public List<Appointment> getAppointmentsByPatient(String patientId) {
        List<Appointment> appointments = new ArrayList<>();
        String sql = "SELECT * FROM appointments WHERE patient_id = ? ORDER BY appointment_date DESC, appointment_time DESC";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, patientId);
            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                Appointment appointment = new Appointment();
                appointment.setAppointmentId(rs.getString("appointment_id"));
                appointment.setPatientId(rs.getString("patient_id"));
                appointment.setDoctorId(rs.getString("doctor_id"));
                appointment.setAppointmentDate(rs.getDate("appointment_date"));
                appointment.setAppointmentTime(rs.getString("appointment_time"));
                appointment.setPriority(rs.getString("priority"));
                appointment.setStatus(rs.getString("status"));
                appointment.setDiagnosis(rs.getString("diagnosis"));
                appointment.setPrescription(rs.getString("prescription"));
                appointments.add(appointment);
            }
            rs.close();
        } catch (SQLException e) {
            System.out.println("❌ Error getting patient appointments: " + e.getMessage());
        }
        return appointments;
    }
}