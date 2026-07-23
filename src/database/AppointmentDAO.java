package database;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import clinic.Appointment;
import clinic.Doctor;
import clinic.Patient;

public class AppointmentDAO {

    private DoctorDAO doctorDAO = new DoctorDAO();
    private PatientDAO patientDAO = new PatientDAO();

    // ===============================
    // Add Appointment
    // ===============================
    public boolean addAppointment(Appointment appointment) {

        String sql = "INSERT INTO appointments "
                + "(appointment_id, patient_id, doctor_id, appointment_time, reminder_sent) "
                + "VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, appointment.getAppointmentId());
            pstmt.setInt(2, appointment.getPatient().getPatientId());
            pstmt.setInt(3, appointment.getDoctor().getDoctorId());
            pstmt.setString(4, appointment.getAppointmentDateTime());
            pstmt.setBoolean(5, appointment.isReminderSent());

            return pstmt.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }
    // ===============================
    // Search Appointment by ID
    // ===============================
    public Appointment searchAppointmentById(int appointmentId) {

        String sql = "SELECT * FROM appointments WHERE appointment_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, appointmentId);

            try (ResultSet rs = pstmt.executeQuery()) {

                if (rs.next()) {

                    Patient patient =
                            patientDAO.searchPatientById(rs.getInt("patient_id"));

                    Doctor doctor =
                            doctorDAO.searchDoctorById(rs.getInt("doctor_id"));

                    return new Appointment(
                            rs.getInt("appointment_id"),
                            patient,
                            doctor,
                            rs.getString("appointment_time"),
                            rs.getBoolean("reminder_sent"));
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    // ===============================
    // Get All Appointments
    // ===============================
    public List<Appointment> getAllAppointments() {

        List<Appointment> appointments = new ArrayList<>();

        String sql = "SELECT * FROM appointments";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {

            while (rs.next()) {

                Patient patient =
                        patientDAO.searchPatientById(rs.getInt("patient_id"));

                Doctor doctor =
                        doctorDAO.searchDoctorById(rs.getInt("doctor_id"));

                Appointment appointment = new Appointment(
                        rs.getInt("appointment_id"),
                        patient,
                        doctor,
                        rs.getString("appointment_time"),
                        rs.getBoolean("reminder_sent"));

                appointments.add(appointment);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return appointments;
    }

    // ===============================
    // Update Appointment
    // ===============================
    public void updateAppointment(Appointment appointment) {

        String sql = "UPDATE appointments "
                + "SET appointment_time = ?, reminder_sent = ? "
                + "WHERE appointment_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, appointment.getAppointmentDateTime());
            pstmt.setBoolean(2, appointment.isReminderSent());
            pstmt.setInt(3, appointment.getAppointmentId());

            int rows = pstmt.executeUpdate();

            if (rows > 0)
                System.out.println("Appointment updated successfully.");
            else
                System.out.println("Appointment not found.");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // ===============================
    // Delete Appointment
    // ===============================
    public void deleteAppointment(int appointmentId) {

        String sql = "DELETE FROM appointments WHERE appointment_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, appointmentId);

            int rows = pstmt.executeUpdate();

            if (rows > 0)
                System.out.println("Appointment cancelled successfully.");
            else
                System.out.println("Appointment not found.");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

}