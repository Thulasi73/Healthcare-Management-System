package com.healthcare.Model;

import java.util.Date;

public class Patient {
    private String patientId;
    private String name;
    private int age;
    private String gender;
    private String phone;
    private String address;
    private String emergencyContact;
    private String bloodGroup;
    private String allergies;
    private Date registrationDate;

    // Constructors
    public Patient() {}

    public Patient(String patientId, String name, int age, String gender, String phone,
                   String address, String emergencyContact, String bloodGroup, String allergies) {
        this.patientId = patientId;
        this.name = name;
        this.age = age;
        this.gender = gender;
        this.phone = phone;
        this.address = address;
        this.emergencyContact = emergencyContact;
        this.bloodGroup = bloodGroup;
        this.allergies = allergies;
        this.registrationDate = new Date();
    }

    // Full constructor with registration date
    public Patient(String patientId, String name, int age, String gender, String phone,
                   String address, String emergencyContact, String bloodGroup, String allergies, Date registrationDate) {
        this.patientId = patientId;
        this.name = name;
        this.age = age;
        this.gender = gender;
        this.phone = phone;
        this.address = address;
        this.emergencyContact = emergencyContact;
        this.bloodGroup = bloodGroup;
        this.allergies = allergies;
        this.registrationDate = registrationDate;
    }

    // Getters
    public String getPatientId() { return patientId; }
    public String getName() { return name; }
    public int getAge() { return age; }
    public String getGender() { return gender; }
    public String getPhone() { return phone; }
    public String getAddress() { return address; }
    public String getEmergencyContact() { return emergencyContact; }
    public String getBloodGroup() { return bloodGroup; }
    public String getAllergies() { return allergies; }
    public Date getRegistrationDate() { return registrationDate; }

    // Setters
    public void setPatientId(String patientId) { this.patientId = patientId; }
    public void setName(String name) { this.name = name; }
    public void setAge(int age) { this.age = age; }
    public void setGender(String gender) { this.gender = gender; }
    public void setPhone(String phone) { this.phone = phone; }
    public void setAddress(String address) { this.address = address; }
    public void setEmergencyContact(String emergencyContact) { this.emergencyContact = emergencyContact; }
    public void setBloodGroup(String bloodGroup) { this.bloodGroup = bloodGroup; }
    public void setAllergies(String allergies) { this.allergies = allergies; }
    public void setRegistrationDate(Date registrationDate) { this.registrationDate = registrationDate; }

    @Override
    public String toString() {
        return String.format("Patient[ID: %s, Name: %s, Age: %d, Phone: %s, Blood: %s]", patientId, name, age, phone, bloodGroup);
    }
}