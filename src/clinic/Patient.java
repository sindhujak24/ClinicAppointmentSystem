package clinic;

public class Patient {

    private int patientId;
    private String name;
    private int age;
    private String contact;

    // Constructor
    public Patient(int patientId, String name, int age, String contact) {
        this.patientId = patientId;
        this.name = name;
        this.age = age;
        this.contact = contact;
    }

    // Getters
    public int getPatientId() {
        return patientId;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getContact() {
        return contact;
    }

    // Display Patient Details
    public void displayPatient() {
        System.out.println("========== Patient Details ==========");
        System.out.println("Patient ID : " + patientId);
        System.out.println("Name       : " + name);
        System.out.println("Age        : " + age);
        System.out.println("Contact    : " + contact);
        System.out.println("=====================================");
    }
}