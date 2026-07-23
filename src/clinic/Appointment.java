package clinic;

public class Appointment {

    private int appointmentId;
    private Patient patient;
    private Doctor doctor;
    private String appointmentDateTime;
    private boolean reminderSent;

    // Constructor
    public Appointment(int appointmentId, Patient patient, Doctor doctor, String appointmentDateTime) {
        this.appointmentId = appointmentId;
        this.patient = patient;
        this.doctor = doctor;
        this.appointmentDateTime = appointmentDateTime;
        this.reminderSent = false;
    }
    
    public Appointment(int appointmentId,
            Patient patient,
            Doctor doctor,
            String appointmentDateTime,
            boolean reminderSent) {
    	this.appointmentId = appointmentId;
        this.patient = patient;
        this.doctor = doctor;
        this.appointmentDateTime = appointmentDateTime;
        this.reminderSent = reminderSent;
        }

    // Getters
    public int getAppointmentId() {
        return appointmentId;
    }

    public Patient getPatient() {
        return patient;
    }

    public Doctor getDoctor() {
        return doctor;
    }

    public String getAppointmentDateTime() {
        return appointmentDateTime;
    }

    public boolean isReminderSent() {
        return reminderSent;
    }

    // Setter
    public void setAppointmentDateTime(String appointmentDateTime) {
        this.appointmentDateTime = appointmentDateTime;
    }

    public void setReminderSent(boolean reminderSent) {
        this.reminderSent = reminderSent;
    }

    // Display Appointment
    public void displayAppointment() {

        System.out.println("\n========== Appointment Details ==========");
        System.out.println("Appointment ID : " + appointmentId);
        System.out.println("Patient        : " + patient.getName());
        System.out.println("Doctor         : " + doctor.getName());
        System.out.println("Specialization : " + doctor.getSpecialization());
        System.out.println("Date & Time    : " + appointmentDateTime);
        System.out.println("Reminder Sent  : " + reminderSent);
        System.out.println("=========================================");
    }
}