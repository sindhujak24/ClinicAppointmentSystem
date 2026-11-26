# Clinic Appointment Management System

A Java console application for managing clinic doctors, patients, and appointments. It uses JDBC to store and retrieve records in a MySQL database.

## Features

- Register doctors and patients
- Search for doctors by ID or specialization
- Create, reschedule, cancel, and list appointments
- List registered doctors and patients
- Generate appointment reminders and record their sent status

The menu includes a doctor-slot option, but viewing available slots is not implemented yet.

## Technology

- Java 21
- MySQL with JDBC
- DAO (Data Access Object) classes for database operations
- Eclipse project configuration

## Project layout

```text
src/
├── clinic/
│   ├── Appointment.java
│   ├── ClinicAdmin.java
│   ├── Doctor.java
│   ├── Main.java
│   └── Patient.java
└── database/
    ├── AppointmentDAO.java
    ├── DBConnection.java
    ├── DoctorDAO.java
    ├── PatientDAO.java
    └── TestConnection.java
```

## Setup and run

1. Clone the repository and open it as a Java project in Eclipse.
2. Install MySQL and create a database named `clinic_management`.
3. Create the tables expected by the DAO classes: `doctors`, `patients`, `appointments`, and `doctor_slots`. The database schema script is not included in this repository.
4. Add MySQL Connector/J to the project classpath.
5. Set the MySQL username and password in `src/database/DBConnection.java`. Do not commit real database credentials.
6. Run `src/clinic/Main.java`.

The console menu lets you register doctors and patients, manage appointments, search doctors, view records, and generate reminders.

## Author

**Sindhuja**

Developed as a clinic appointment management project using Java, JDBC, and MySQL.
