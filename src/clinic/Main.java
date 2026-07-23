package clinic;

import java.util.Scanner;


public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ClinicAdmin admin = new ClinicAdmin();
        
        
     /* test case for DoctorDAO.java   
     DoctorDAO dao = new DoctorDAO();

     // Add a doctor
     Doctor doctor1 = new Doctor(105, "Dr. Sarah", "Neurology");
     dao.addDoctor(doctor1);

     // Display all doctors
     dao.displayAllDoctors(); */
        

        while (true) {

            System.out.println("\n======================================");
            System.out.println(" CLINIC APPOINTMENT MANAGEMENT SYSTEM ");
            System.out.println("======================================");
            System.out.println("1. Register Doctor");
            System.out.println("2. Register Patient");
            System.out.println("3. Book Appointment");
            System.out.println("4. Reschedule Appointment");
            System.out.println("5. Cancel Appointment");
            System.out.println("6. Search Doctor by ID");
            System.out.println("7. Search Doctor by Specialization");
            System.out.println("8. View Available Slots");
            System.out.println("9. View All Appointments");
            System.out.println("10. Generate Reminders");
            System.out.println("11. View All Doctors");
            System.out.println("12. View All Patients");
            System.out.println("0. Exit");
            System.out.print("\nEnter your choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

            // Register Doctor
            case 1:

                System.out.print("Doctor ID: ");
                int doctorId = sc.nextInt();
                sc.nextLine();

                System.out.print("Doctor Name: ");
                String doctorName = sc.nextLine();

                System.out.print("Specialization: ");
                String specialization = sc.nextLine();

                Doctor doctor = new Doctor(doctorId, doctorName, specialization);

                System.out.print("How many available slots? ");
                int totalSlots = sc.nextInt();
                sc.nextLine();

                for (int i = 1; i <= totalSlots; i++) {

                    System.out.print("Enter Slot " + i + ": ");
                    doctor.addSlot(sc.nextLine());

                }

                admin.registerDoctor(doctor);

                break;

            // Register Patient
            case 2:

                System.out.print("Patient ID: ");
                int patientId = sc.nextInt();
                sc.nextLine();

                System.out.print("Patient Name: ");
                String patientName = sc.nextLine();

                System.out.print("Age: ");
                int age = sc.nextInt();
                sc.nextLine();

                System.out.print("Contact: ");
                String contact = sc.nextLine();

                Patient patient = new Patient(patientId, patientName, age, contact);

                admin.registerPatient(patient);

                break;

            // Book Appointment
            case 3:

                System.out.print("Appointment ID: ");
                int appointmentId = sc.nextInt();

                System.out.print("Patient ID: ");
                int pId = sc.nextInt();

                System.out.print("Doctor ID: ");
                int dId = sc.nextInt();
                sc.nextLine();

                System.out.print("Enter Slot: ");
                String slot = sc.nextLine();

                admin.bookAppointment(appointmentId, pId, dId, slot);

                break;

            // Reschedule
            case 4:

                System.out.print("Appointment ID: ");
                int rescheduleId = sc.nextInt();
                sc.nextLine();

                System.out.print("New Slot: ");
                String newSlot = sc.nextLine();

                admin.rescheduleAppointment(rescheduleId, newSlot);

                break;

            // Cancel
            case 5:

                System.out.print("Appointment ID: ");
                int cancelId = sc.nextInt();

                admin.cancelAppointment(cancelId);

                break;

            // Search by ID
            case 6:

                System.out.print("Doctor ID: ");
                int searchId = sc.nextInt();

                Doctor foundDoctor = admin.searchDoctorById(searchId);

                if (foundDoctor != null) {

                    foundDoctor.displayDoctor();

                } else {

                    System.out.println("Doctor not found.");

                }

                break;

            // Search by Specialization
            case 7:

                sc.nextLine();

                System.out.print("Enter Specialization: ");

                admin.searchDoctorBySpecialization(sc.nextLine());

                break;

            // View Slots
            case 8:

                System.out.print("Doctor ID: ");

                admin.viewAvailableSlots(sc.nextInt());

                break;

            // View Appointments
            case 9:

                admin.displayAppointments();

                break;

            // Generate Reminder
            case 10:

                admin.generateReminders();

                break;

            // View Doctors
            case 11:

                admin.displayDoctors();

                break;

            // View Patients
            case 12:

                admin.displayPatients();

                break;

            // Exit
            case 0:

                System.out.println("Thank you for using the system.");

                sc.close();

                System.exit(0);

            default:

                System.out.println("Invalid choice.");

            }

        }

    }

}