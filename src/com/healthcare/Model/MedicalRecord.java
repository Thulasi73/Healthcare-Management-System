package com.healthcare.Model;

import java.util.Date;

public class MedicalRecord {
    private int recordId;
    private String patientId;
    private String doctorId;
    private Date visitDate;
    private String diagnosis;
    private String treatment;
    private String medicationPrescribed;
    private String notes;

    // Constructors
    public MedicalRecord() {}

    public MedicalRecord(String patientId, String doctorId, Date visitDate,
                         String diagnosis, String treatment, String medicationPrescribed, String notes) {
        this.patientId = patientId;
        this.doctorId = doctorId;
        this.visitDate = visitDate;
        this.diagnosis = diagnosis;
        this.treatment = treatment;
        this.medicationPrescribed = medicationPrescribed;
        this.notes = notes;
    }

    // Getters
    public int getRecordId() {
        return recordId;
    }
    public String getPatientId() {
        return patientId;
    }
    public String getDoctorId() {
        return doctorId;
    }
    public Date getVisitDate() {
        return visitDate;
    }
    public String getDiagnosis() {
        return diagnosis;
    }
    public String getTreatment() {
        return treatment;
    }
    public String getMedicationPrescribed() {
        return medicationPrescribed;
    }
    public String getNotes() {
        return notes;
    }

    // Setters
    public void setRecordId(int recordId) {
        this.recordId = recordId;
    }
    public void setPatientId(String patientId) {
        this.patientId = patientId;
    }
    public void setDoctorId(String doctorId) {
        this.doctorId = doctorId;
    }
    public void setVisitDate(Date visitDate) {
        this.visitDate = visitDate;
    }
    public void setDiagnosis(String diagnosis) {
        this.diagnosis = diagnosis;
    }
    public void setTreatment(String treatment) {
        this.treatment = treatment;
    }
    public void setMedicationPrescribed(String medicationPrescribed) {
        this.medicationPrescribed = medicationPrescribed;
    }
    public void setNotes(String notes) {
        this.notes = notes;
    }

    @Override
    public String toString() {
        return String.format("MedicalRecord[ID: %d, Patient: %s, Doctor: %s, Diagnosis: %s]",
                recordId, patientId, doctorId,
                diagnosis.length() > 20 ? diagnosis.substring(0, 20) + "..." : diagnosis);
    }
}