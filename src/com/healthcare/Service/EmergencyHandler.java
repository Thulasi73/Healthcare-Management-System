package com.healthcare.Service;


import com.healthcare.Model.Appointment;
import java.util.*;

public class EmergencyHandler {
    private Map<String, Integer> bedAvailability;
    private List<String> emergencyContacts;

    public EmergencyHandler() {
        bedAvailability = new HashMap<>();
        emergencyContacts = new ArrayList<>();

        bedAvailability.put("ICU", 5);
        bedAvailability.put("Emergency Ward", 10);
        bedAvailability.put("General Ward", 20);
        bedAvailability.put("Isolation Ward", 8);

        emergencyContacts.add("Ambulance: 108");
        emergencyContacts.add("Emergency Desk: 9876543210");
        emergencyContacts.add("Cardiology Emergency: 9765432109");
        emergencyContacts.add("Neurology Emergency: 9654321098");
        emergencyContacts.add("Pediatrics Emergency: 9543210987");
    }

    public boolean allocateBed(String wardType) {
        Integer availableBeds = bedAvailability.get(wardType);
        if (availableBeds != null && availableBeds > 0) {
            bedAvailability.put(wardType, availableBeds - 1);
            System.out.println(" ✅ Bed allocated in " + wardType + ". Remaining beds: " +
            (availableBeds - 1));
            return true;
        } else {
            System.out.println("❌ No beds available in " + wardType);
            return false;
        }
    }

    public void releaseBed(String wardType) {
        Integer availableBeds = bedAvailability.get(wardType);
        if (availableBeds != null) {
            bedAvailability.put(wardType, availableBeds + 1);
            System.out.println("✅ Bed released in " + wardType + ". Available beds: " +
            (availableBeds + 1));
        }
    }

    public void displayBedStatus() {
        System.out.println("\n 🛏 HOSPITAL BED STATUS:");
        for (Map.Entry<String, Integer> entry : bedAvailability.entrySet()) {
            String status = entry.getValue() > 0 ? " ✅ Available" : " ❌ Full";
            System.out.println("   " + entry.getKey() + ": " + entry.getValue() + " beds - " + status);
        }
    }

    public void displayEmergencyContacts() {
        System.out.println("\n 🚨 EMERGENCY CONTACTS:");
        for (String contact : emergencyContacts) {
            System.out.println(" � �  " + contact);
        }
    }

    public void handleEmergency(Appointment appointment) {
        System.out.println("\n 🚨 PROCESSING EMERGENCY CASE:");
        System.out.println("   Patient: " + appointment.getPatientId());
        System.out.println("   Priority: " + appointment.getPriority());
        System.out.println("   Time: " + appointment.getAppointmentTime());

        if ("EMERGENCY".equals(appointment.getPriority())) {
            if (allocateBed("ICU")) {
                System.out.println(" ➕ ICU bed allocated automatically");
            } else if (allocateBed("Emergency Ward")) {
                System.out.println(" ➕ Emergency Ward bed allocated");
            }
        }
    }

    public int getAvailableBeds(String wardType) {
        return bedAvailability.getOrDefault(wardType, 0);
    }

    public boolean hasAvailableBeds(String wardType) {
        return getAvailableBeds(wardType) > 0;
    }

    public void addEmergencyContact(String contact) {
        emergencyContacts.add(contact);
    }

    public List<String> getEmergencyContacts() {
        return new ArrayList<>(emergencyContacts);
    }
}
