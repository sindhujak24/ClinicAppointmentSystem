package clinic;

import java.util.ArrayList;

public class Doctor {

    private int doctorId;
    private String name;
    private String specialization;
    private ArrayList<String> availableSlots;

    // Constructor
    public Doctor(int doctorId, String name, String specialization) {
        this.doctorId = doctorId;
        this.name = name;
        this.specialization = specialization;
        this.availableSlots = new ArrayList<>();
    }

    // Getters
    public int getDoctorId() {
        return doctorId;
    }

    public String getName() {
        return name;
    }

    public String getSpecialization() {
        return specialization;
    }

    public ArrayList<String> getAvailableSlots() {
        return availableSlots;
    }

    // Add a slot
    public void addSlot(String slot) {
        availableSlots.add(slot);
    }

    // Remove a slot
    public void removeSlot(String slot) {
        availableSlots.remove(slot);
    }

    // Display details
    public void displayDoctor() {
        System.out.println("========== Doctor Details ==========");
        System.out.println("Doctor ID       : " + doctorId);
        System.out.println("Name            : " + name);
        System.out.println("Specialization  : " + specialization);
        System.out.println("Available Slots : " + availableSlots);
        System.out.println("====================================");
    }
}