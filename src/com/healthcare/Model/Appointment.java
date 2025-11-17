package com.healthcare.Model;

import java.util.Date;

public class Appointment implements Comparable<Appointment> {
    private String appointmentId;
    private String patientId;
    private String doctorId;
    private Date appointmentDate;
    private String appointmentTime;
    private String priority;
    private String status;
    private String diagnosis;
    private String prescription;

    // Constructors
    public Appointment() {}

    public Appointment(String appointmentId, String patientId, String doctorId,
                       Date appointmentDate, String appointmentTime, String priority) {
        this.appointmentId = appointmentId;
        this.patientId = patientId;
        this.doctorId = doctorId;
        this.appointmentDate = appointmentDate;
        this.appointmentTime = appointmentTime;
        this.priority = priority;
        this.status = "SCHEDULED";
    }

    // Getters
    public String getAppointmentId() {
        return appointmentId;
    }
    public String getPatientId() {
        return patientId;
    }
    public String getDoctorId() {
        return doctorId;
    }
    public Date getAppointmentDate() {
        return appointmentDate;
    }
    public String getAppointmentTime() {
        return appointmentTime;
    }
    public String getPriority() {
        return priority;
    }
    public String getStatus() {
        return status;
    }
    public String getDiagnosis() {
        return diagnosis;
    }
    public String getPrescription() {
        return prescription;
    }

    // Setters
    public void setAppointmentId(String appointmentId) {
        this.appointmentId = appointmentId;
    }
    public void setPatientId(String patientId) {
        this.patientId = patientId;
    }
    public void setDoctorId(String doctorId) {
        this.doctorId = doctorId;
    }
    public void setAppointmentDate(Date appointmentDate) {
        this.appointmentDate = appointmentDate;
    }
    public void setAppointmentTime(String appointmentTime) {
        this.appointmentTime = appointmentTime;
    }
    public void setPriority(String priority) {
        this.priority = priority;
    }
    public void setStatus(String status) {
        this.status = status;
    }
    public void setDiagnosis(String diagnosis) {
        this.diagnosis = diagnosis;
    }
    public void setPrescription(String prescription) {
        this.prescription = prescription;
    }

    @Override
    public int compareTo(Appointment other) {
        int thisPriority = getPriorityValue(this.priority);
        int otherPriority = getPriorityValue(other.priority);
        return Integer.compare(otherPriority, thisPriority);
    }

    private int getPriorityValue(String priority) {
        switch (priority.toUpperCase()) {
            case "EMERGENCY": return 4;
            case "HIGH": return 3;
            case "NORMAL": return 2;
            case "LOW": return 1;
            default: return 0;
        }
    }

    @Override
    public String toString() {
        return String.format("Appointment[ID: %s, Patient: %s," +
                        " Doctor: %s, Time: %s, Priority: %s]",
        appointmentId, patientId, doctorId, appointmentTime, priority);
    }
}