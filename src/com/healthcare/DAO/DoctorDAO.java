package com.healthcare.DAO;


import com.healthcare.Model.Doctor;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DoctorDAO {

    // Get all doctors
    public List<Doctor> getAllDoctors() {
        List<Doctor> doctors = new ArrayList<>();
        String sql = "SELECT * FROM doctors ORDER BY department, name";

        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Doctor doctor = new Doctor();
                doctor.setDoctorId(rs.getString("doctor_id"));
                doctor.setName(rs.getString("name"));
                doctor.setSpecialization(rs.getString("specialization"));
                doctor.setDepartment(rs.getString("department"));
                doctor.setPhone(rs.getString("phone"));
                doctor.setEmail(rs.getString("email"));
                doctor.setAvailability(rs.getString("availability"));
                doctor.setConsultationFee(rs.getDouble("consultation_fee"));
                doctors.add(doctor);
            }
        } catch (SQLException e) {
            System.out.println(" ❌ Error getting doctors: " + e.getMessage());
        }
        return doctors;
    }

    // Get doctor by ID
    public Doctor getDoctorById(String doctorId) {
        String sql = "SELECT * FROM doctors WHERE doctor_id = ?";
        Doctor doctor = null;

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, doctorId);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                doctor = new Doctor();
                doctor.setDoctorId(rs.getString("doctor_id"));
                doctor.setName(rs.getString("name"));
                doctor.setSpecialization(rs.getString("specialization"));
                doctor.setDepartment(rs.getString("department"));
                doctor.setPhone(rs.getString("phone"));
                doctor.setEmail(rs.getString("email"));
                doctor.setAvailability(rs.getString("availability"));
                doctor.setConsultationFee(rs.getDouble("consultation_fee"));
            }
            rs.close();
        } catch (SQLException e) {
            System.out.println(" ❌ Error getting doctor: " + e.getMessage());
        }
        return doctor;
    }

    // Get doctors by department
    public List<Doctor> getDoctorsByDepartment(String department) {
        List<Doctor> doctors = new ArrayList<>();
        String sql = "SELECT * FROM doctors WHERE department = ? ORDER BY name";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, department);
            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                Doctor doctor = new Doctor();
                doctor.setDoctorId(rs.getString("doctor_id"));
                doctor.setName(rs.getString("name"));
                doctor.setSpecialization(rs.getString("specialization"));
                doctor.setDepartment(rs.getString("department"));
                doctor.setPhone(rs.getString("phone"));
                doctor.setEmail(rs.getString("email"));
                doctor.setAvailability(rs.getString("availability"));
                doctor.setConsultationFee(rs.getDouble("consultation_fee"));
                doctors.add(doctor);
            }
            rs.close();
        } catch (SQLException e) {
            System.out.println("❌ Error getting doctors by department: " + e.getMessage());
        }
        return doctors;
    }

    // Get available doctors
    public List<Doctor> getAvailableDoctors() {
        List<Doctor> doctors = new ArrayList<>();
        String sql = "SELECT * FROM doctors WHERE availability = 'Available' ORDER BY "+
        "department, name";

        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Doctor doctor = new Doctor();
                doctor.setDoctorId(rs.getString("doctor_id"));
                doctor.setName(rs.getString("name"));
                doctor.setSpecialization(rs.getString("specialization"));
                doctor.setDepartment(rs.getString("department"));
                doctor.setPhone(rs.getString("phone"));
                doctor.setEmail(rs.getString("email"));
                doctor.setAvailability(rs.getString("availability"));
                doctor.setConsultationFee(rs.getDouble("consultation_fee"));
                doctors.add(doctor);
            }
        } catch (SQLException e) {
            System.out.println("❌ Error getting available doctors: " + e.getMessage());
        }
        return doctors;
    }

    // Update doctor availability
    public boolean updateDoctorAvailability(String doctorId, String availability) {
        String sql = "UPDATE doctors SET availability = ? WHERE doctor_id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, availability);
            pstmt.setString(2, doctorId);
            return pstmt.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("❌ Error updating doctor availability: " + e.getMessage());
            return false;
        }
    }

    // Add new doctor
    public boolean addDoctor(Doctor doctor) {
        String sql = "INSERT INTO doctors (doctor_id, name, specialization, department, phone, "+
      "  email, availability, consultation_fee) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, doctor.getDoctorId());
            pstmt.setString(2, doctor.getName());
            pstmt.setString(3, doctor.getSpecialization());
            pstmt.setString(4, doctor.getDepartment());
            pstmt.setString(5, doctor.getPhone());
            pstmt.setString(6, doctor.getEmail());
            pstmt.setString(7, doctor.getAvailability());
            pstmt.setDouble(8, doctor.getConsultationFee());

            return pstmt.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("❌ Error adding doctor: " + e.getMessage());
            return false;
        }
    }
}
