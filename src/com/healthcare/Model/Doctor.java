package com.healthcare.Model;

public class Doctor {
    private String doctorId;
    private String name;
    private String specialization;
    private String department;
    private String phone;
    private String email;
    private String availability;
    private double consultationFee;

    // Constructors
    public Doctor() {}

    public Doctor(String doctorId, String name, String specialization, String department,
                  String phone, String email, String availability, double consultationFee) {
        this.doctorId = doctorId;
        this.name = name;
        this.specialization = specialization;
        this.department = department;
        this.phone = phone;
        this.email = email;
        this.availability = availability;
        this.consultationFee = consultationFee;
    }

    // Getters
    public String getDoctorId() {
        return doctorId;
    }
    public String getName() {
        return name;
    }
    public String getSpecialization() {
        return specialization;
    }
    public String getDepartment() {
        return department;
    }
    public String getPhone() {
        return phone;
    }
    public String getEmail() {
        return email;
    }
    public String getAvailability() {
        return availability;
    }
    public double getConsultationFee() {
        return consultationFee;
    }

    // Setters
    public void setDoctorId(String doctorId) {
        this.doctorId = doctorId;
    }
    public void setName(String name) {
        this.name = name;
    }
    public void setSpecialization(String specialization) {
        this.specialization = specialization;
    }
    public void setDepartment(String department) {
        this.department = department;
    }
    public void setPhone(String phone) {
        this.phone = phone;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    public void setAvailability(String availability) {
        this.availability = availability;
    }
    public void setConsultationFee(double consultationFee) {
        this.consultationFee = consultationFee;
    }

    @Override
    public String toString() {
        return String.format("Dr. %s (%s) - %s | Fee: ₹%.2f | Status: %s",
                name, specialization, department, consultationFee, availability);
    }
}