package clinic;

import java.util.ArrayList;

public class ClinicAdmin {

    private ArrayList<Doctor> doctors;
    private ArrayList<Patient> patients;
    private ArrayList<Appointment> appointments;

    public ClinicAdmin() {
        doctors = new ArrayList<>();
        patients = new ArrayList<>();
        appointments = new ArrayList<>();
    }

    // ===============================
    // Register Doctor
    // ===============================
    public void registerDoctor(Doctor doctor) {
        doctors.add(doctor);
        System.out.println("Doctor registered successfully.");
    }

    // ===============================
    // Register Patient
    // ===============================
    public void registerPatient(Patient patient) {
        patients.add(patient);
        System.out.println("Patient registered successfully.");
    }

    // ===============================
    // Search Doctor by ID
    // ===============================
    public Doctor searchDoctorById(int id) {

        for (Doctor doctor : doctors) {
            if (doctor.getDoctorId() == id) {
                return doctor;
            }
        }

        return null;
    }

    // ===============================
    // Search Patient by ID
    // ===============================
    public Patient searchPatientById(int id) {

        for (Patient patient : patients) {
            if (patient.getPatientId() == id) {
                return patient;
            }
        }

        return null;
    }

    // ===============================
    // Search Doctor by Specialization
    // ===============================
    public void searchDoctorBySpecialization(String specialization) {

        boolean found = false;

        for (Doctor doctor : doctors) {

            if (doctor.getSpecialization().equalsIgnoreCase(specialization)) {

                doctor.displayDoctor();
                found = true;

            }

        }

        if (!found) {
            System.out.println("No doctor found.");
        }

    }

    // ===============================
    // Book Appointment
    // ===============================
    public void bookAppointment(int appointmentId,
                                int patientId,
                                int doctorId,
                                String slot) {

        Patient patient = searchPatientById(patientId);
        Doctor doctor = searchDoctorById(doctorId);

        if (patient == null) {
            System.out.println("Patient not found.");
            return;
        }

        if (doctor == null) {
            System.out.println("Doctor not found.");
            return;
        }

        if (!doctor.getAvailableSlots().contains(slot)) {
            System.out.println("Slot not available.");
            return;
        }

        Appointment appointment =
                new Appointment(appointmentId, patient, doctor, slot);

        appointments.add(appointment);

        doctor.removeSlot(slot);

        System.out.println("Appointment booked successfully.");

    }

    // ===============================
    // Cancel Appointment
    // ===============================
    public void cancelAppointment(int appointmentId) {

        Appointment appointment = null;

        for (Appointment a : appointments) {

            if (a.getAppointmentId() == appointmentId) {

                appointment = a;
                break;

            }

        }

        if (appointment == null) {

            System.out.println("Appointment not found.");
            return;

        }

        appointment.getDoctor().addSlot(appointment.getAppointmentDateTime());

        appointments.remove(appointment);

        System.out.println("Appointment cancelled.");

    }

    // ===============================
    // Reschedule Appointment
    // ===============================
    public void rescheduleAppointment(int appointmentId,
                                      String newSlot) {

        for (Appointment appointment : appointments) {

            if (appointment.getAppointmentId() == appointmentId) {

                Doctor doctor = appointment.getDoctor();

                if (!doctor.getAvailableSlots().contains(newSlot)) {

                    System.out.println("Requested slot not available.");
                    return;

                }

                doctor.addSlot(appointment.getAppointmentDateTime());

                doctor.removeSlot(newSlot);

                appointment.setAppointmentDateTime(newSlot);

                System.out.println("Appointment rescheduled.");

                return;

            }

        }

        System.out.println("Appointment not found.");

    }

    // ===============================
    // View Available Slots
    // ===============================
    public void viewAvailableSlots(int doctorId) {

        Doctor doctor = searchDoctorById(doctorId);

        if (doctor == null) {

            System.out.println("Doctor not found.");
            return;

        }

        System.out.println("\nAvailable Slots");

        for (String slot : doctor.getAvailableSlots()) {

            System.out.println(slot);

        }

    }

    // ===============================
    // Display Doctors
    // ===============================
    public void displayDoctors() {

        if (doctors.isEmpty()) {

            System.out.println("No doctors registered.");
            return;

        }

        for (Doctor doctor : doctors) {

            doctor.displayDoctor();

        }

    }

    // ===============================
    // Display Patients
    // ===============================
    public void displayPatients() {

        if (patients.isEmpty()) {

            System.out.println("No patients registered.");
            return;

        }

        for (Patient patient : patients) {

            patient.displayPatient();

        }

    }

    // ===============================
    // Display Appointments
    // ===============================
    public void displayAppointments() {

        if (appointments.isEmpty()) {

            System.out.println("No appointments found.");
            return;

        }

        for (Appointment appointment : appointments) {

            appointment.displayAppointment();

        }

    }

    // ===============================
    // Generate Reminders
    // ===============================
    public void generateReminders() {

        if (appointments.isEmpty()) {

            System.out.println("No appointments scheduled.");
            return;

        }

        System.out.println("\n===== Appointment Reminders =====");

        for (Appointment appointment : appointments) {

            if (!appointment.isReminderSent()) {

                System.out.println("--------------------------------");
                System.out.println("Patient : "
                        + appointment.getPatient().getName());

                System.out.println("Doctor  : "
                        + appointment.getDoctor().getName());

                System.out.println("Time    : "
                        + appointment.getAppointmentDateTime());

                appointment.setReminderSent(true);

            }

        }

    }

}