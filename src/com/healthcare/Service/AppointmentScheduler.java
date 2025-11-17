package com.healthcare.Service;

import com.healthcare.Model.Appointment;
import java.util.*;

public class AppointmentScheduler {
    private PriorityQueue<Appointment> emergencyQueue;
    private Map<String, List<Appointment>> doctorSchedules;

    public AppointmentScheduler() {
        emergencyQueue = new PriorityQueue<>();
        doctorSchedules = new HashMap<>();
    }

    public void scheduleAppointment(Appointment appointment) {
        if ("EMERGENCY".equals(appointment.getPriority()) ||
                "HIGH".equals(appointment.getPriority())) {
            emergencyQueue.offer(appointment);
            System.out.println("🚨 Added to emergency queue: " +
            appointment.getAppointmentId());
        }

        String doctorId = appointment.getDoctorId();
        doctorSchedules.putIfAbsent(doctorId, new ArrayList<>());
        doctorSchedules.get(doctorId).add(appointment);

        Collections.sort(doctorSchedules.get(doctorId), (a1, a2) ->
                a1.getAppointmentTime().compareTo(a2.getAppointmentTime()));
    }

    public Appointment getNextEmergency() {
        return emergencyQueue.poll();
    }

    public List<Appointment> getDoctorAppointments(String doctorId) {
        return doctorSchedules.getOrDefault(doctorId, new ArrayList<>());
    }

    public void displayEmergencyQueue() {
        System.out.println("\n🚨 EMERGENCY APPOINTMENTS QUEUE:");
        if (emergencyQueue.isEmpty()) {
            System.out.println("   No emergency appointments");
            return;
        }

        PriorityQueue<Appointment> tempQueue = new PriorityQueue<>(emergencyQueue);
        int count = 1;
        while (!tempQueue.isEmpty()) {
            Appointment app = tempQueue.poll();
            System.out.println("   " + count + ". " + app);
            count++;
        }
    }

    public void displayDoctorSchedule(String doctorId) {
        List<Appointment> appointments = doctorSchedules.get(doctorId);
        if (appointments == null || appointments.isEmpty()) {
            System.out.println("No appointments scheduled for this doctor.");
            return;
        }

        System.out.println("\n📅 DOCTOR " + doctorId + " SCHEDULE:");
        for (Appointment app : appointments) {
            String statusIcon = "✅ ";
            if ("SCHEDULED".equals(app.getStatus()))
                statusIcon = "⏳ ";
            else if ("IN_PROGRESS".equals(app.getStatus()))
                statusIcon = "🔵 ";

            System.out.println(statusIcon + " " + app.getAppointmentTime() + " - " +
                    app.getPatientId() + " (" + app.getPriority() + ")");
        }
    }

    public boolean hasEmergencyAppointments() {
        return !emergencyQueue.isEmpty();
    }

    public int getEmergencyQueueSize() {
        return emergencyQueue.size();
    }

    public void clearEmergencyQueue() {
        emergencyQueue.clear();
    }
}