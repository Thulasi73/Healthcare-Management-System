package com.healthcare.Service;

import com.healthcare.Model.*;
import java.util.*;

public class HealthcareAnalytics {
    private Map<String, Integer> departmentPatientCount;
    private Map<String, Integer> doctorAppointmentCount;
    private Map<String, Integer> priorityCount;

    public HealthcareAnalytics() {
        departmentPatientCount = new HashMap<>();
        doctorAppointmentCount = new HashMap<>();
        priorityCount = new HashMap<>();
    }

    public void analyzePatientData(List<Patient> patients) {
        Map<String, Integer> ageGroups = new HashMap<>();
        ageGroups.put("0-18", 0);
        ageGroups.put("19-35", 0);
        ageGroups.put("36-50", 0);
        ageGroups.put("51-65", 0);
        ageGroups.put("65+", 0);

        for (Patient patient : patients) {
            int age = patient.getAge();
            if (age <= 18) ageGroups.put("0-18", ageGroups.get("0-18") + 1);
            else if (age <= 35) ageGroups.put("19-35", ageGroups.get("19-35") + 1);
            else if (age <= 50) ageGroups.put("36-50", ageGroups.get("36-50") + 1);
            else if (age <= 65) ageGroups.put("51-65", ageGroups.get("51-65") + 1);
            else ageGroups.put("65+", ageGroups.get("65+") + 1);
        }

        System.out.println("\n📊 PATIENT AGE DISTRIBUTION:");
        for (Map.Entry<String, Integer> entry : ageGroups.entrySet()) {
            System.out.println("   " + entry.getKey() + " years: " + entry.getValue() + " patients");
        }
    }

    public void analyzeAppointmentData(List<Appointment> appointments) {
        priorityCount.clear();
        doctorAppointmentCount.clear();

        for (Appointment appointment : appointments) {
            String priority = appointment.getPriority();
            priorityCount.put(priority, priorityCount.getOrDefault(priority, 0) + 1);

            String doctorId = appointment.getDoctorId();
            doctorAppointmentCount.put(doctorId, doctorAppointmentCount.getOrDefault(doctorId,
                    0) + 1);
        }

        System.out.println("\n📊 APPOINTMENT PRIORITY DISTRIBUTION:");
        for (Map.Entry<String, Integer> entry : priorityCount.entrySet()) {
            System.out.println("   " + entry.getKey() + ": " + entry.getValue() + " appointments");
        }
    }

    public void displayTopDoctors() {
        List<Map.Entry<String, Integer>> sortedDoctors = new
                ArrayList<>(doctorAppointmentCount.entrySet());
        Collections.sort(sortedDoctors, (a, b) -> b.getValue().compareTo(a.getValue()));

        System.out.println("\n🏆 TOP DOCTORS BY APPOINTMENT COUNT:");
        int count = 1;
        for (Map.Entry<String, Integer> entry : sortedDoctors) {
            if (count > 5) break;
            System.out.println("   " + count + ". Doctor " + entry.getKey() + ": " + entry.getValue() + " appointments");
                    count++;
        }
    }

    public void generateDepartmentReport(Map<String, Integer> departmentStats) {
        System.out.println("\n 🏥 DEPARTMENT WISE REPORT:");
        for (Map.Entry<String, Integer> entry : departmentStats.entrySet()) {
            System.out.println("   " + entry.getKey() + ": " + entry.getValue() + " patients");
        }
    }

    public void generateMonthlyReport() {
        System.out.println("\n 📈 MONTHLY HEALTHCARE REPORT");
                System.out.println("   Total Patients: 150");
        System.out.println("   Total Appointments: 320");
        System.out.println("   Emergency Cases: 45");
        System.out.println("   Revenue: ₹1,85,000");
        System.out.println("   Most Busy Department: Cardiology");
    }

    public Map<String, Integer> getDepartmentStats() {
        return departmentPatientCount;
    }

    public Map<String, Integer> getDoctorStats() {
        return doctorAppointmentCount;
    }

    public Map<String, Integer> getPriorityStats() {
        return priorityCount;
    }
}