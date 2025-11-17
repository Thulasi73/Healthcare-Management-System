import com.healthcare.Model.*;
import com.healthcare. DAO.*;
import com.healthcare.Service.*;
import com.healthcare. Utils.*;
import java.util.*;
import java.text.SimpleDateFormat;

public class Main {
    private PatientDAO patientDAO;
    private DoctorDAO doctorDAO;
    private AppointmentDAO appointmentDAO;
    private MedicalRecordDAO medicalRecordDAO;
    private AppointmentScheduler scheduler;
    private HealthcareAnalytics analytics;
    private EmergencyHandler emergencyHandler;
    private Scanner scanner;

    public Main() {
        patientDAO = new PatientDAO();
        doctorDAO = new DoctorDAO();
        appointmentDAO = new AppointmentDAO();
        medicalRecordDAO = new MedicalRecordDAO();
        scheduler = new AppointmentScheduler();
        analytics = new HealthcareAnalytics();
        emergencyHandler = new EmergencyHandler();
        scanner = new Scanner(System.in);
    }

    public static void main(String[] args) {
        Main system = new Main();
        system.run();
    }

    public void run() {
        System.out.println(" 🏥  WELCOME TO SMART HEALTHCARE MANAGEMENT SYSTEM");
        System.out.println("================================================");

        // Test database connection
        if (!DatabaseConnection.testConnection()) {
            System.out.println(" ❌  Cannot connect to database. Please check your MySQL configuration.");
            return;
        }

        while (true) {
            displayMainMenu();
            int choice = getIntInput("Enter your choice: ");

            switch (choice) {
                case 1: patientManagement(); break;
                case 2: doctorManagement(); break;
                case 3: appointmentManagement(); break;
                case 4: medicalRecordsManagement(); break;
                case 5: emergencyServices(); break;
                case 6: analyticsDashboard(); break;
                case 7: dataImportExport(); break;
                case 8:
                    System.out.println(" 👋 Thank you for using Healthcare Management System!");
                    DatabaseConnection.closeConnection();
                    return;
                default:
                    System.out.println(" ❌ Invalid choice! Please try again.");
            }
        }
    }

    private void displayMainMenu() {
        System.out.println("\n 📋  MAIN MENU:");
        System.out.println("1. � �  Patient Management");
        System.out.println("2. � �  Doctor Management");
        System.out.println("3. � �  Appointment Management");
        System.out.println("4. � �  Medical Records");
        System.out.println("5. � �  Emergency Services");
        System.out.println("6. � �  Analytics Dashboard");
        System.out.println("7. � �  Data Import/Export");
        System.out.println("8. � �  Exit");
    }

    private void patientManagement() {
        while (true) {
            System.out.println("\n 󰞯  PATIENT MANAGEMENT");
            System.out.println("1. Add New Patient");
            System.out.println("2. View All Patients");
            System.out.println("3. Search Patient by ID");
            System.out.println("4. Search Patient by Name");
            System.out.println("5. Update Patient Information");
            System.out.println("6. Delete Patient");
            System.out.println("7. Back to Main Menu");

            int choice = getIntInput("Enter your choice: ");

            switch (choice) {
                case 1: addNewPatient(); break;
                case 2: viewAllPatients(); break;
                case 3: searchPatientById(); break;
                case 4: searchPatientByName(); break;
                case 5: updatePatient(); break;
                case 6: deletePatient(); break;
                case 7: return;
                default: System.out.println(" ❌  Invalid choice!");
            }
        }
    }

    private void addNewPatient() {
        try {
            System.out.println("\n ➕  ADD NEW PATIENT");
            String patientId = "P" + (1000 + new Random().nextInt(9000));

            System.out.println("Generated Patient ID: " + patientId);
            System.out.print("Enter patient name: ");
            String name = scanner.nextLine();

            int age = getIntInput("Enter age: ");

            System.out.print("Enter gender (M/F/Other): ");
            String gender = scanner.nextLine();

            System.out.print("Enter phone number: ");
            String phone = scanner.nextLine();

            System.out.print("Enter address: ");
            String address = scanner.nextLine();

            System.out.print("Enter emergency contact: ");
            String emergencyContact = scanner.nextLine();

            System.out.print("Enter blood group: ");
            String bloodGroup = scanner.nextLine();

            System.out.print("Enter allergies (if any): ");
            String allergies = scanner.nextLine();

            Patient patient = new Patient(patientId, name, age, gender, phone, address,
                    emergencyContact, bloodGroup, allergies);

            if (patientDAO.addPatient(patient)) {
                System.out.println(" ✅  Patient added successfully!");
                System.out.println(" 📋 Patient ID: " + patientId + " | Name: " + name);
            } else {
                System.out.println(" ❌ Failed to add patient!");
            }

        } catch (Exception e) {
            System.out.println(" ❌  Error adding patient: " + e.getMessage());
        }
    }

    private void viewAllPatients() {
        System.out.println("\n 📋  ALL PATIENTS");
                List<Patient> patients = patientDAO.getAllPatients();

        if (patients.isEmpty()) {
            System.out.println("No patients found!");
            return;
        }

        System.out.println("Total Patients: " + patients.size());
        for (Patient patient : patients) {
            System.out.println("────────────────────────────────────────");
            System.out.println(patient);
        }
    }

    private void searchPatientById() {
        System.out.print("\n 🔍 Enter Patient ID: ");
        String patientId = scanner.nextLine();

        Patient patient = patientDAO.getPatientById(patientId);
        if (patient != null) {
            System.out.println("\n ✅ Patient Found:");
            System.out.println("   ID: " + patient.getPatientId());
            System.out.println("   Name: " + patient.getName());
            System.out.println("   Age: " + patient.getAge());
            System.out.println("   Gender: " + patient.getGender());
            System.out.println("   Phone: " + patient.getPhone());
            System.out.println("   Address: " + patient.getAddress());
            System.out.println("   Emergency Contact: " + patient.getEmergencyContact());
            System.out.println("   Blood Group: " + patient.getBloodGroup());
            System.out.println("   Allergies: " + patient.getAllergies());
            System.out.println("   Registered: " + patient.getRegistrationDate());
        } else {
            System.out.println(" ❌ Patient not found!");
        }
    }

    private void searchPatientByName() {
        System.out.print("\n 🔍  Enter Patient Name: ");
        String name = scanner.nextLine();

        List<Patient> patients = patientDAO.searchPatientsByName(name);
        if (patients.isEmpty()) {
            System.out.println(" ❌  No patients found with name: " + name);
            return;
        }

        System.out.println("\n ✅  Found " + patients.size() + " patients:");
        for (Patient patient : patients) {
            System.out.println("   " + patient);
        }
    }

    private void updatePatient() {
        System.out.print("\n ✏  Enter Patient ID to update: ");
        String patientId = scanner.nextLine();

        Patient patient = patientDAO.getPatientById(patientId);
        if (patient == null) {
            System.out.println(" ❌  Patient not found!");
            return;
        }

        System.out.println("Current details: " + patient);

        System.out.print("Enter new name (press enter to keep current): ");
        String name = scanner.nextLine();
        if (!name.isEmpty()) patient.setName(name);

        System.out.print("Enter new age (press 0 to keep current): ");
        int age = getIntInput("");
        if (age > 0) patient.setAge(age);

        System.out.print("Enter new phone (press enter to keep current): ");
        String phone = scanner.nextLine();
        if (!phone.isEmpty()) patient.setPhone(phone);

        System.out.print("Enter new address (press enter to keep current): ");
        String address = scanner.nextLine();
        if (!address.isEmpty()) patient.setAddress(address);

        System.out.print("Enter new emergency contact (press enter to keep current): ");
        String emergencyContact = scanner.nextLine();
        if (!emergencyContact.isEmpty()) patient.setEmergencyContact(emergencyContact);

        System.out.print("Enter new blood group (press enter to keep current): ");
        String bloodGroup = scanner.nextLine();
        if (!bloodGroup.isEmpty()) patient.setBloodGroup(bloodGroup);

        System.out.print("Enter new allergies (press enter to keep current): ");
        String allergies = scanner.nextLine();
        if (!allergies.isEmpty()) patient.setAllergies(allergies);

        if (patientDAO.updatePatient(patient)) {
            System.out.println(" ✅  Patient information updated successfully!");
        }
        else {
            System.out.println(" ❌  Failed to update patient information!");
        }
    }

    private void deletePatient() {
        System.out.print("\n 🗑  Enter Patient ID to delete: ");
        String patientId = scanner.nextLine();

        System.out.print("Are you sure you want to delete patient " + patientId + "? (yes/no): ");
        String confirmation = scanner.nextLine();

        if (confirmation.equalsIgnoreCase("yes")) {
            if (patientDAO.deletePatient(patientId)) {
                System.out.println(" ✅  Patient deleted successfully!");
            }
            else {
                System.out.println(" ❌ Failed to delete patient!");
            }
        } else {
            System.out.println(" ❌  Deletion cancelled.");
        }
    }

    private void doctorManagement() {
        while (true) {
            System.out.println("\n 🩺  DOCTOR MANAGEMENT");
            System.out.println("1. View All Doctors");
            System.out.println("2. View Available Doctors");
            System.out.println("3. View Doctors by Department");
            System.out.println("4. Search Doctor by ID");
            System.out.println("5. Add New Doctor");
            System.out.println("6. Update Doctor Availability");
            System.out.println("7. Back to Main Menu");

            int choice = getIntInput("Enter your choice: ");

            switch (choice) {
                case 1: viewAllDoctors(); break;
                case 2: viewAvailableDoctors(); break;
                case 3: viewDoctorsByDepartment(); break;
                case 4: searchDoctorById(); break;
                case 5: addNewDoctor(); break;
                case 6: updateDoctorAvailability(); break;
                case 7: return;
                default: System.out.println(" ❌  Invalid choice!");
            }
        }
    }

    private void viewAllDoctors() {
        System.out.println("\n 🩺  ALL DOCTORS");
        List<Doctor> doctors = doctorDAO.getAllDoctors();

        if (doctors.isEmpty()) {
            System.out.println("No doctors found!");
            return;
        }

        for (Doctor doctor : doctors) {
            System.out.println("────────────────────────────────────────");
            System.out.println(doctor);
        }
    }

    private void viewAvailableDoctors() {
        System.out.println("\n ✅  AVAILABLE DOCTORS");
        List<Doctor> doctors = doctorDAO.getAvailableDoctors();

        if (doctors.isEmpty()) {
            System.out.println("No available doctors found!");
            return;
        }

        for (Doctor doctor : doctors) {
            System.out.println("   " + doctor);
        }
    }

    private void viewDoctorsByDepartment() {
        System.out.print("\n 🏥  Enter Department: ");
        String department = scanner.nextLine();

        List<Doctor> doctors = doctorDAO.getDoctorsByDepartment(department);
        if (doctors.isEmpty()) {
            System.out.println(" ❌  No doctors found in department: " + department);
            return;
        }

        System.out.println("\n 󰞯  DOCTORS IN " + department.toUpperCase() + ":");
        for (Doctor doctor : doctors) {
            System.out.println("   " + doctor);
        }
    }

    private void searchDoctorById() {
        System.out.print("\n 🔍  Enter Doctor ID: ");
        String doctorId = scanner.nextLine();

        Doctor doctor = doctorDAO.getDoctorById(doctorId);
        if (doctor != null) {
            System.out.println("\n ✅  Doctor Found:");
            System.out.println("   ID: " + doctor.getDoctorId());
            System.out.println("   Name: " + doctor.getName());
            System.out.println("   Specialization: " + doctor.getSpecialization());
            System.out.println("   Department: " + doctor.getDepartment());
            System.out.println("   Phone: " + doctor.getPhone());
            System.out.println("   Email: " + doctor.getEmail());
            System.out.println("   Availability: " + doctor.getAvailability());
            System.out.println("   Consultation Fee: ₹" + doctor.getConsultationFee());
        } else {
            System.out.println(" ❌ Doctor not found!");
        }
    }

    private void addNewDoctor() {
        try {
            System.out.println("\n ➕  ADD NEW DOCTOR");
            String doctorId = "D" + (100 + new Random().nextInt(900));
            System.out.println("Generated Doctor ID: " + doctorId);

            System.out.print("Enter doctor name: ");
            String name = scanner.nextLine();

            System.out.print("Enter specialization: ");
            String specialization = scanner.nextLine();

            System.out.print("Enter department: ");
            String department = scanner.nextLine();

            System.out.print("Enter phone number: ");
            String phone = scanner.nextLine();

            System.out.print("Enter email: ");
            String email = scanner.nextLine();

            System.out.print("Enter availability (Available/On Leave/Emergency Only): ");
            String availability = scanner.nextLine();

            double consultationFee = getDoubleInput("Enter consultation fee: ");

            Doctor doctor = new Doctor(doctorId, name, specialization, department,
                    phone, email, availability, consultationFee);

            if (doctorDAO.addDoctor(doctor)) {
                System.out.println(" ✅  Doctor added successfully!");
            } else {
                System.out.println(" ❌ Failed to add doctor!");
            }

        } catch (Exception e) {
            System.out.println(" ❌ Error adding doctor: " + e.getMessage());
        }
    }

    private void updateDoctorAvailability() {
        System.out.print("\n ✏  Enter Doctor ID: ");
        String doctorId = scanner.nextLine();

        Doctor doctor = doctorDAO.getDoctorById(doctorId);
        if (doctor == null) {
            System.out.println(" ❌  Doctor not found!");
            return;
        }

        System.out.println("Current availability: " + doctor.getAvailability());
        System.out.print("Enter new availability (Available/On Leave/Emergency Only): ");
        String availability = scanner.nextLine();

        if (doctorDAO.updateDoctorAvailability(doctorId, availability)) {
            System.out.println(" ✅  Doctor availability updated successfully!");
        } else {
            System.out.println(" ❌ Failed to update doctor availability!");
        }
    }

    private void appointmentManagement() {
        while (true) {
            System.out.println("\n 📅 APPOINTMENT MANAGEMENT");
            System.out.println("1. Schedule New Appointment");
            System.out.println("2. View All Appointments");
            System.out.println("3. View Doctor's Appointments");
            System.out.println("4. Search Appointment by ID");
            System.out.println("5. Complete Appointment");
            System.out.println("6. Cancel Appointment");
            System.out.println("7. Back to Main Menu");

            int choice = getIntInput("Enter your choice: ");

            switch (choice) {
                case 1: scheduleAppointment(); break;
                case 2: viewAllAppointments(); break;
                case 3: viewDoctorAppointments(); break;
                case 4: searchAppointmentById(); break;
                case 5: completeAppointment(); break;
                case 6: cancelAppointment(); break;
                case 7: return;
                default: System.out.println(" ❌  Invalid choice!");
            }
        }
    }

    private void scheduleAppointment() {
        try {
            System.out.println("\n ➕  SCHEDULE NEW APPOINTMENT");

                    // Show available doctors
            List<Doctor> doctors = doctorDAO.getAvailableDoctors();
            if (doctors.isEmpty()) {
                System.out.println(" ❌  No available doctors found!");
                return;
            }

            System.out.println("Available Doctors:");
            for (int i = 0; i < doctors.size(); i++) {
                System.out.println((i + 1) + ". " + doctors.get(i));
            }

            int doctorChoice = getIntInput("Select doctor (number): ") - 1;
            if (doctorChoice < 0 || doctorChoice >= doctors.size()) {
                System.out.println(" ❌  Invalid doctor selection!");
                return;
            }

            Doctor selectedDoctor = doctors.get(doctorChoice);

            System.out.print("Enter Patient ID: ");
            String patientId = scanner.nextLine();

            // Verify patient exists
            Patient patient = patientDAO.getPatientById(patientId);
            if (patient == null) {
                System.out.println(" ❌  Patient not found! Please register patient first.");
                return;
            }

            System.out.print("Enter appointment date (YYYY-MM-DD): ");
            String dateStr = scanner.nextLine();

            System.out.print("Enter appointment time (HH:MM): ");
            String time = scanner.nextLine();

            System.out.println("Select priority:");
            for (int i = 0; i < PriorityConstants.PRIORITIES.length; i++) {
                System.out.println((i + 1) + ". " + PriorityConstants.PRIORITIES[i]);
            }
            int priorityChoice = getIntInput("Enter choice: ") - 1;
            if (priorityChoice < 0 || priorityChoice >= PriorityConstants.PRIORITIES.length) {
                System.out.println(" ❌ Invalid priority selection!");
                return;
            }
            String priority = PriorityConstants.PRIORITIES[priorityChoice];

            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            Date appointmentDate = sdf.parse(dateStr);

            String appointmentId = "A" + (5000 + new Random().nextInt(5000));
            Appointment appointment = new Appointment(appointmentId, patientId,
                    selectedDoctor.getDoctorId(),
                    appointmentDate, time, priority);

            if (appointmentDAO.scheduleAppointment(appointment)) {
                scheduler.scheduleAppointment(appointment);
                System.out.println(" ✅ Appointment scheduled successfully!");
                System.out.println("   Appointment ID: " + appointmentId);
                System.out.println("   Doctor: Dr. " + selectedDoctor.getName());
                System.out.println("   Patient: " + patient.getName());
                System.out.println("   Date: " + dateStr + " " + time);
                System.out.println("   Priority: " + priority);
            } else {
                System.out.println(" ❌  Failed to schedule appointment!");
            }

        } catch (Exception e) {
            System.out.println(" ❌  Error scheduling appointment: " + e.getMessage());
        }
    }

    private void viewAllAppointments() {
        System.out.println("\n 📋  ALL APPOINTMENTS");

        List<Appointment> appointments = appointmentDAO.getAllAppointments();
        if (appointments.isEmpty()) {
            System.out.println("No appointments found!");
            return;
        }

        for (Appointment app : appointments) {
            String statusIcon = " ✅ ";
            if ("SCHEDULED".equals(app.getStatus()))
                statusIcon = " ⏳ ";
            else if ("IN_PROGRESS".equals(app.getStatus()))
                statusIcon = " 🔵 ";
            else if ("CANCELLED".equals(app.getStatus()))
                statusIcon = " ❌ ";

            System.out.println(statusIcon + " " + app);
        }
    }

    private void viewDoctorAppointments() {
        System.out.print("\n 🔍  Enter Doctor ID: ");
        String doctorId = scanner.nextLine();

        System.out.print("Enter date (YYYY-MM-DD) or press enter for today: ");
        String dateStr = scanner.nextLine();

        try {
            Date date;
            if (dateStr.isEmpty()) {
                date = new Date();
            } else {
                SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
                date = sdf.parse(dateStr);
            }

            List<Appointment> appointments =
                    appointmentDAO.getAppointmentsByDoctor(doctorId, date);

            if (appointments.isEmpty()) {
                System.out.println("No appointments found for this doctor on the selected date!");
                return;
            }

            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            System.out.println("\n 📋  APPOINTMENTS for Doctor " + doctorId + " on " +
            sdf.format(date) + ":");
            for (Appointment app : appointments) {
                String statusIcon = " ✅  ";
                if ("SCHEDULED".equals(app.getStatus()))
                    statusIcon = " ⏳  ";
                else if ("IN_PROGRESS".equals(app.getStatus()))
                    statusIcon = " 🔵  ";


                System.out.println(statusIcon + " " + app.getAppointmentTime() + " - " +
                        app.getPatientId() + " (" + app.getPriority() + ") - " + app.getStatus());
            }

        } catch (Exception e) {
            System.out.println(" ❌ Error fetching appointments: " + e.getMessage());
        }
    }

    private void searchAppointmentById() {
        System.out.print("\n 🔍  Enter Appointment ID: ");
        String appointmentId = scanner.nextLine();

        Appointment appointment = appointmentDAO.getAppointmentById(appointmentId);
        if (appointment != null) {
            System.out.println("\n ✅ Appointment Found:");
            System.out.println("   ID: " + appointment.getAppointmentId());
            System.out.println("   Patient: " + appointment.getPatientId());
            System.out.println("   Doctor: " + appointment.getDoctorId());
            System.out.println("   Date: " + appointment.getAppointmentDate());
            System.out.println("   Time: " + appointment.getAppointmentTime());
            System.out.println("   Priority: " + appointment.getPriority());
            System.out.println("   Status: " + appointment.getStatus());
            if (appointment.getDiagnosis() != null) {
                System.out.println("   Diagnosis: " + appointment.getDiagnosis());
            }
            if (appointment.getPrescription() != null) {
                System.out.println("   Prescription: " + appointment.getPrescription());
            }
        } else {
            System.out.println(" ❌ Appointment not found!");
        }
    }

    private void completeAppointment() {
        System.out.print("\n ✅  Enter Appointment ID to complete: ");
        String appointmentId = scanner.nextLine();

        Appointment appointment = appointmentDAO.getAppointmentById(appointmentId);
        if (appointment == null) {
            System.out.println(" ❌  Appointment not found!");
            return;
        }

        System.out.print("Enter diagnosis: ");
        String diagnosis = scanner.nextLine();

        System.out.print("Enter prescription: ");
        String prescription = scanner.nextLine();

        if (appointmentDAO.addMedicalRecord(appointmentId, diagnosis, prescription)) {
            System.out.println(" ✅ Appointment completed and medical record updated!");
        } else {
            System.out.println(" ❌ Failed to complete appointment!");
        }
    }

    private void cancelAppointment() {
        System.out.print("\n ❌ Enter Appointment ID to cancel: ");
        String appointmentId = scanner.nextLine();

        System.out.print("Are you sure you want to cancel this appointment? (yes/no): ");
        String confirmation = scanner.nextLine();

        if (confirmation.equalsIgnoreCase("yes")) {
            if (appointmentDAO.cancelAppointment(appointmentId)) {
                System.out.println(" ✅  Appointment cancelled successfully!");
            } else {
                System.out.println(" ❌  Failed to cancel appointment!");
            }
        } else {
            System.out.println(" ❌ Cancellation cancelled.");
        }
    }

    private void medicalRecordsManagement() {
        while (true) {
            System.out.println("\n 📋  MEDICAL RECORDS MANAGEMENT");
            System.out.println("1. View Patient Medical History");
            System.out.println("2. View All Medical Records");
            System.out.println("3. Search Medical Record by ID");
            System.out.println("4. Add Medical Record");
            System.out.println("5. Update Medical Record");
            System.out.println("6. Back to Main Menu");

            int choice = getIntInput("Enter your choice: ");

            switch (choice) {
                case 1: viewPatientMedicalHistory(); break;
                case 2: viewAllMedicalRecords(); break;
                case 3: searchMedicalRecordById(); break;
                case 4: addMedicalRecord(); break;
                case 5: updateMedicalRecord(); break;
                case 6: return;
                default: System.out.println(" ❌  Invalid choice!");
            }
        }
    }

    private void viewPatientMedicalHistory() {
        System.out.print("\n 🔍  Enter Patient ID: ");
        String patientId = scanner.nextLine();

        List<MedicalRecord> records = medicalRecordDAO.getMedicalRecordsByPatient(patientId);
        if (records.isEmpty()) {
            System.out.println("No medical records found for this patient!");
            return;
        }

        Patient patient = patientDAO.getPatientById(patientId);
        System.out.println("\n 📋 MEDICAL HISTORY for " + patient.getName() + " (ID: " + patientId + "):");
        for (MedicalRecord record : records) {
            System.out.println("────────────────────────────────────────");
            System.out.println("Record ID: " + record.getRecordId());
            System.out.println("Visit Date: " + record.getVisitDate());
            System.out.println("Doctor ID: " + record.getDoctorId());
            System.out.println("Diagnosis: " + record.getDiagnosis());
            System.out.println("Treatment: " + record.getTreatment());
            System.out.println("Medication: " + record.getMedicationPrescribed());
            System.out.println("Notes: " + record.getNotes());
        }
    }

    private void viewAllMedicalRecords() {
        System.out.println("\n 📋  ALL MEDICAL RECORDS");

        List<MedicalRecord> records = medicalRecordDAO.getAllMedicalRecords();
        if (records.isEmpty()) {
            System.out.println("No medical records found!");
            return;
        }

        for (MedicalRecord record : records) {
            System.out.println("────────────────────────────────────────");
            System.out.println(record);
        }
    }

    private void searchMedicalRecordById() {
        System.out.print("\n 🔍  Enter Medical Record ID: ");
        int recordId = getIntInput("");

        MedicalRecord record = medicalRecordDAO.getMedicalRecordById(recordId);
        if (record != null) {
            System.out.println("\n ✅ Medical Record Found:");
            System.out.println("   Record ID: " + record.getRecordId());
            System.out.println("   Patient ID: " + record.getPatientId());
            System.out.println("   Doctor ID: " + record.getDoctorId());
            System.out.println("   Visit Date: " + record.getVisitDate());
            System.out.println("   Diagnosis: " + record.getDiagnosis());
            System.out.println("   Treatment: " + record.getTreatment());
            System.out.println("   Medication: " + record.getMedicationPrescribed());
            System.out.println("   Notes: " + record.getNotes());
        } else {
            System.out.println(" ❌ Medical record not found!");
        }
    }

    private void addMedicalRecord() {
        try {
            System.out.println("\n ➕  ADD MEDICAL RECORD");
            System.out.print("Enter Patient ID: ");
            String patientId = scanner.nextLine();

            // Verify patient exists
            if (patientDAO.getPatientById(patientId) == null) {
                System.out.println(" ❌  Patient not found!");
                return;
            }

            System.out.print("Enter Doctor ID: ");
            String doctorId = scanner.nextLine();

            // Verify doctor exists
            if (doctorDAO.getDoctorById(doctorId) == null) {
                System.out.println(" ❌  Doctor not found!");
                return;
            }

            System.out.print("Enter visit date (YYYY-MM-DD): ");
            String dateStr = scanner.nextLine();

            System.out.print("Enter diagnosis: ");
            String diagnosis = scanner.nextLine();

            System.out.print("Enter treatment: ");
            String treatment = scanner.nextLine();

            System.out.print("Enter medication prescribed: ");
            String medication = scanner.nextLine();

            System.out.print("Enter notes: ");
            String notes = scanner.nextLine();

            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            Date visitDate = sdf.parse(dateStr);

            MedicalRecord record = new MedicalRecord(patientId, doctorId, visitDate, diagnosis, treatment, medication, notes);

            if (medicalRecordDAO.addMedicalRecord(record)) {
                System.out.println(" ✅  Medical record added successfully!");
            } else {
                System.out.println(" ❌ Failed to add medical record!");
            }

        } catch (Exception e) {
            System.out.println(" ❌  Error adding medical record: " + e.getMessage());
        }
    }

    private void updateMedicalRecord() {
        System.out.print("\n ✏  Enter Medical Record ID to update: ");
        int recordId = getIntInput("");

        MedicalRecord record = medicalRecordDAO.getMedicalRecordById(recordId);
        if (record == null) {
            System.out.println(" ❌ Medical record not found!");
            return;
        }

        System.out.println("Current diagnosis: " + record.getDiagnosis());
        System.out.print("Enter new diagnosis (press enter to keep current): ");
        String diagnosis = scanner.nextLine();
        if (!diagnosis.isEmpty()) record.setDiagnosis(diagnosis);

        System.out.println("Current treatment: " + record.getTreatment());
        System.out.print("Enter new treatment (press enter to keep current): ");
        String treatment = scanner.nextLine();
        if (!treatment.isEmpty()) record.setTreatment(treatment);

        System.out.println("Current medication: " + record.getMedicationPrescribed());
        System.out.print("Enter new medication (press enter to keep current): ");
        String medication = scanner.nextLine();
        if (!medication.isEmpty()) record.setMedicationPrescribed(medication);

        System.out.println("Current notes: " + record.getNotes());
        System.out.print("Enter new notes (press enter to keep current): ");
        String notes = scanner.nextLine();
        if (!notes.isEmpty()) record.setNotes(notes);

        if (medicalRecordDAO.updateMedicalRecord(record)) {
            System.out.println(" ✅  Medical record updated successfully!");
        } else {
            System.out.println("  ❌ Failed to update medical record!");
        }
    }

    private void emergencyServices() {
        while (true) {
            System.out.println("\n 🚨 EMERGENCY SERVICES");
            System.out.println("1. View Emergency Queue");
            System.out.println("2. Process Next Emergency");
            System.out.println("3. View Emergency Appointments");
            System.out.println("4. View Bed Status");
            System.out.println("5. Allocate Bed");
            System.out.println("6. Release Bed");
            System.out.println("7. Emergency Contacts");
            System.out.println("8. Back to Main Menu");

            int choice = getIntInput("Enter your choice: ");

            switch (choice) {
                case 1:
                    scheduler.displayEmergencyQueue();
                    break;
                case 2:
                    Appointment nextEmergency = scheduler.getNextEmergency();
                    if (nextEmergency != null) {
                        emergencyHandler.handleEmergency(nextEmergency);
                    } else {
                        System.out.println(" ✅ No emergency cases in queue!");
                    }
                    break;
                case 3:
                    List<Appointment> emergencies = appointmentDAO.getEmergencyAppointments();
                    if (emergencies.isEmpty()) {
                        System.out.println("No emergency appointments found!");
                    } else {
                        System.out.println("\n 📋  EMERGENCY APPOINTMENTS:");
                        for (Appointment app : emergencies) {
                            System.out.println("   " + app);
                        }
                    }
                    break;
                case 4:
                    emergencyHandler.displayBedStatus();
                    break;
                case 5:
                    System.out.print("Enter ward type (ICU/Emergency Ward/General Ward/Isolation Ward): ");
                    String wardType = scanner.nextLine();
                    emergencyHandler.allocateBed(wardType);
                    break;
                case 6:
                    System.out.print("Enter ward type to release bed: ");
                    String releaseWard = scanner.nextLine();
                    emergencyHandler.releaseBed(releaseWard);
                    break;
                case 7:
                    emergencyHandler.displayEmergencyContacts();
                    break;
                case 8:
                    return;
                default:
                    System.out.println(" ❌  Invalid choice!");
            }
        }
    }

    private void analyticsDashboard() {
        System.out.println("\n 📊 ANALYTICS DASHBOARD");

                // Patient analytics
        List<Patient> patients = patientDAO.getAllPatients();
        System.out.println("Total Patients: " + patients.size());
        analytics.analyzePatientData(patients);

        // Appointment analytics
        List<Appointment> appointments = appointmentDAO.getAllAppointments();
        System.out.println("Total Appointments: " + appointments.size());
        analytics.analyzeAppointmentData(appointments);

        analytics.displayTopDoctors();
        analytics.generateMonthlyReport();

        // Department stats
        Map<String, Integer> departmentStats = new HashMap<>();
        departmentStats.put("Cardiology", 45);
        departmentStats.put("Neurology", 32);
        departmentStats.put("Pediatrics", 28);
        departmentStats.put("Orthopedics", 39);
        departmentStats.put("Surgery", 25);

        analytics.generateDepartmentReport(departmentStats);
        emergencyHandler.displayBedStatus();

        // Emergency stats
        System.out.println("\n 🚨 EMERGENCY STATISTICS:");
        System.out.println("   Emergency appointments in queue: " +
                scheduler.getEmergencyQueueSize());
        System.out.println("   ICU beds available: " +
                emergencyHandler.getAvailableBeds("ICU"));
        System.out.println("   Emergency Ward beds available: " +
                emergencyHandler.getAvailableBeds("Emergency Ward"));
    }

    private void dataImportExport() {
        while (true) {
            System.out.println("\n 📁  DATA IMPORT/EXPORT");
            System.out.println("1. Export Patients to CSV");
            System.out.println("2. Import Patients from CSV");
            System.out.println("3. Export Doctors to CSV");
            System.out.println("4. Import Doctors from CSV");
            System.out.println("5. Export Appointments to CSV");
            System.out.println("6. Import Appointments from CSV");
            System.out.println("7. Export Medical Records to CSV");
            System.out.println("8. Import Medical Records from CSV");
            System.out.println("9. Back to Main Menu");

            int choice = getIntInput("Enter your choice: ");

            switch (choice) {
                case 1:
                    exportPatients();
                    break;
                case 2:
                    importPatients();
                    break;
                case 3:
                    exportDoctors();
                    break;
                case 4:
                    importDoctors();
                    break;
                case 5:
                    exportAppointments();
                    break;
                case 6:
                    importAppointments();
                    break;
                case 7:
                    exportMedicalRecords();
                    break;
                case 8:
                    importMedicalRecords();
                    break;
                case 9:
                    return;
                default:
                    System.out.println(" ❌  Invalid choice!");
            }
        }
    }

    // Individual import/export methods for better organization
    private void exportPatients() {
        List<Patient> patients = patientDAO.getAllPatients();
        if (patients.isEmpty()) {
            System.out.println(" ❌  No patients to export!");
        } else {
            System.out.print("Enter file path for export (e.g., C:/patients.csv): ");
            String filePath = scanner.nextLine();
            CSVImporter.exportPatientsToCSV(patients, filePath);
        }
    }

    private void importPatients() {
        System.out.print("Enter CSV file path to import: ");
        String importPath = scanner.nextLine();
        List<Patient> importedPatients = CSVImporter.importPatientsFromCSV(importPath);
        if (!importedPatients.isEmpty()) {
            System.out.println("Importing " + importedPatients.size() + " patients...");
            int successCount = 0;
            for (Patient patient : importedPatients) {
                if (patientDAO.addPatient(patient)) {
                    successCount++;
                }
            }
            System.out.println(" ✅  Successfully imported " + successCount + " patients!");
        } else {
            System.out.println(" ❌  No patients found to import!");
        }
    }

    private void exportDoctors() {
        List<Doctor> doctors = doctorDAO.getAllDoctors();
        if (doctors.isEmpty()) {
            System.out.println(" ❌  No doctors to export!");
        } else {
            System.out.print("Enter file path for export (e.g., C:/doctors.csv): ");
            String filePath = scanner.nextLine();
            CSVImporter.exportDoctorsToCSV(doctors, filePath);
        }
    }

    private void importDoctors() {
        System.out.print("Enter CSV file path to import: ");
        String importPath = scanner.nextLine();
        List<Doctor> importedDoctors = CSVImporter.importDoctorsFromCSV(importPath);
        if (!importedDoctors.isEmpty()) {
            System.out.println("Importing " + importedDoctors.size() + " doctors...");
            int successCount = 0;
            for (Doctor doctor : importedDoctors) {
                if (doctorDAO.addDoctor(doctor)) {
                    successCount++;
                }
            }
            System.out.println(" ✅  Successfully imported " + successCount + " doctors!");
        } else {
            System.out.println(" ❌  No doctors found to import!");
        }
    }

    private void exportAppointments() {
        List<Appointment> appointments = appointmentDAO.getAllAppointments();
        if (appointments.isEmpty()) {
            System.out.println(" ❌  No appointments to export!");
        } else {
            System.out.print("Enter file path for export (e.g., C:/appointments.csv): ");
            String filePath = scanner.nextLine();
            CSVImporter.exportAppointmentsToCSV(appointments, filePath);
        }
    }

    private void importAppointments() {
        System.out.print("Enter CSV file path to import: ");
        String importPath = scanner.nextLine();
        List<Appointment> importedAppointments = CSVImporter.importAppointmentsFromCSV(importPath);
        if (!importedAppointments.isEmpty()) {
            System.out.println("Importing " + importedAppointments.size() + " appointments...");
            int successCount = 0;
            for (Appointment appointment : importedAppointments) {
                if (appointmentDAO.addAppointment(appointment)) {
                    successCount++;
                }
            }
            System.out.println(" ✅  Successfully imported " + successCount + " appointments!");
        } else {
            System.out.println(" ❌  No appointments found to import!");
        }
    }

    private void exportMedicalRecords() {
        List<MedicalRecord> medicalRecords = medicalRecordDAO.getAllMedicalRecords();
        if (medicalRecords.isEmpty()) {
            System.out.println(" ❌  No medical records to export!");
        } else {
            System.out.print("Enter file path for export (e.g., C:/medical_records.csv): ");
            String filePath = scanner.nextLine();
            CSVImporter.exportMedicalRecordsToCSV(medicalRecords, filePath);
        }
    }

    private void importMedicalRecords() {
        System.out.print("Enter CSV file path to import: ");
        String importPath = scanner.nextLine();
        List<MedicalRecord> importedMedicalRecords = CSVImporter.importMedicalRecordsFromCSV(importPath);
        if (!importedMedicalRecords.isEmpty()) {
            System.out.println("Importing " + importedMedicalRecords.size() + " medical records...");
            int successCount = 0;
            for (MedicalRecord record : importedMedicalRecords) {
                if (medicalRecordDAO.addMedicalRecord(record)) {
                    successCount++;
                }
            }
            System.out.println(" ✅  Successfully imported " + successCount + " medical records!");
        } else {
            System.out.println(" ❌  No medical records found to import!");
        }
    }

    private int getIntInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                return Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println(" ❌  Please enter a valid number!");
            }
        }
    }

    private double getDoubleInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                return Double.parseDouble(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println(" ❌ Please enter a valid number!");
            }
        }
    }
}