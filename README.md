# 🏥 Clinic Appointment Management System

A Java-based **Clinic Appointment Management System** developed using **Object-Oriented Programming (OOP)**, **JDBC**, and **MySQL**. The application allows clinic staff to manage doctors, patients, appointments, and doctor availability through a console-based interface.

---

## 📌 Features

- Register Doctors
- Register Patients
- Book Appointments
- Reschedule Appointments
- Cancel Appointments
- Search Doctor by ID
- Search Doctor by Specialization
- View Available Doctor Slots
- View All Doctors
- View All Patients
- View All Appointments
- Generate Appointment Reminders

---

## 🛠️ Technologies Used

- Java
- JDBC
- MySQL
- Eclipse IDE
- Git & GitHub

---

## 📂 Project Structure

```
ClinicAppointmentManagement/
│
├── src/
│   ├── clinic/
│   │   ├── Doctor.java
│   │   ├── Patient.java
│   │   ├── Appointment.java
│   │   ├── ClinicAdmin.java
│   │   └── Main.java
│   │
│   └── database/
│       ├── DBConnection.java
│       ├── DoctorDAO.java
│       ├── PatientDAO.java
│       ├── AppointmentDAO.java
│       └── TestConnection.java
```

---

## 🗄️ Database

Database Name:

```
clinic_management
```

Tables:

- doctors
- patients
- appointments
- doctor_slots

---

## ▶️ How to Run

1. Clone the repository.

```bash
git clone https://github.com/<your-username>/Clinic-Appointment-Management-System.git
```

2. Open the project in Eclipse.

3. Create a MySQL database named:

```
clinic_management
```

4. Execute the SQL scripts to create the required tables.

5. Update the database credentials in:

```
DBConnection.java
```

6. Run `Main.java`.

---

## 📸 Application Menu

```
1. Register Doctor
2. Register Patient
3. Book Appointment
4. Reschedule Appointment
5. Cancel Appointment
6. Search Doctor by ID
7. Search Doctor by Specialization
8. View Available Slots
9. View All Appointments
10. Generate Reminders
11. View All Doctors
12. View All Patients
0. Exit
```

---

## 📖 Concepts Demonstrated

- Object-Oriented Programming
- Classes & Objects
- Encapsulation
- Constructors
- Collections (ArrayList)
- JDBC
- DAO (Data Access Object) Pattern
- CRUD Operations
- MySQL Database Integration
- Exception Handling

---

## 🚀 Future Improvements

- Login and authentication
- Appointment conflict detection
- GUI using JavaFX or Swing
- Export reports to PDF/Excel
- Input validation improvements

---

## 👨‍💻 Author

**Nandan Krishna**

Built as a Java OOP + JDBC learning project.
