package database;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import clinic.Patient;

public class PatientDAO {

    // ===============================
    // Add Patient
    // ===============================
    public void addPatient(Patient patient) {

        String sql = "INSERT INTO patients (patient_id, name, age, contact) VALUES (?, ?, ?, ?)";

        try (
                Connection conn = DBConnection.getConnection();
                PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, patient.getPatientId());
            pstmt.setString(2, patient.getName());
            pstmt.setInt(3, patient.getAge());
            pstmt.setString(4, patient.getContact());

            pstmt.executeUpdate();

            System.out.println("Patient added successfully.");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // ===============================
    // Search Patient by ID
    // ===============================
    public Patient searchPatientById(int id) {

        String sql = "SELECT * FROM patients WHERE patient_id = ?";

        try (
                Connection conn = DBConnection.getConnection();
                PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, id);

            try (ResultSet rs = pstmt.executeQuery()) {

                if (rs.next()) {

                    return new Patient(
                            rs.getInt("patient_id"),
                            rs.getString("name"),
                            rs.getInt("age"),
                            rs.getString("contact"));
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    // ===============================
    // Get All Patients
    // ===============================
    public List<Patient> getAllPatients() {

        List<Patient> patients = new ArrayList<>();

        String sql = "SELECT * FROM patients";

        try (
                Connection conn = DBConnection.getConnection();
                PreparedStatement pstmt = conn.prepareStatement(sql);
                ResultSet rs = pstmt.executeQuery()) {

            while (rs.next()) {

                Patient patient = new Patient(
                        rs.getInt("patient_id"),
                        rs.getString("name"),
                        rs.getInt("age"),
                        rs.getString("contact"));

                patients.add(patient);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return patients;
    }

    // ===============================
    // Update Patient
    // ===============================
    public void updatePatient(Patient patient) {

        String sql = "UPDATE patients SET name = ?, age = ?, contact = ? WHERE patient_id = ?";

        try (
                Connection conn = DBConnection.getConnection();
                PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, patient.getName());
            pstmt.setInt(2, patient.getAge());
            pstmt.setString(3, patient.getContact());
            pstmt.setInt(4, patient.getPatientId());

            int rows = pstmt.executeUpdate();

            if (rows > 0)
                System.out.println("Patient updated successfully.");
            else
                System.out.println("Patient not found.");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // ===============================
    // Delete Patient
    // ===============================
    public void deletePatient(int patientId) {

        String sql = "DELETE FROM patients WHERE patient_id = ?";

        try (
                Connection conn = DBConnection.getConnection();
                PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, patientId);

            int rows = pstmt.executeUpdate();

            if (rows > 0)
                System.out.println("Patient deleted successfully.");
            else
                System.out.println("Patient not found.");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

}