package database;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import clinic.Doctor;

public class DoctorDAO {

    // ===============================
    // Add Doctor
    // ===============================
	public boolean addDoctor(Doctor doctor) {

		String sql = "INSERT INTO doctors (doctor_id, name, specialization) VALUES (?, ?, ?)";

		try (
		        Connection conn = DBConnection.getConnection();
		        PreparedStatement pstmt = conn.prepareStatement(sql)) {

		    pstmt.setInt(1, doctor.getDoctorId());
		    pstmt.setString(2, doctor.getName());
		    pstmt.setString(3, doctor.getSpecialization());

		    return pstmt.executeUpdate() > 0;

		} catch (SQLException e) {
		    e.printStackTrace();
		}

		return false;
    }

    // ===============================
    // Search Doctor by ID
    // ===============================
    public Doctor searchDoctorById(int id) {

        String sql = "SELECT * FROM doctors WHERE doctor_id = ?";

        try (
                Connection conn = DBConnection.getConnection();
                PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, id);

            try (ResultSet rs = pstmt.executeQuery()) {

                if (rs.next()) {

                    return new Doctor(
                            rs.getInt("doctor_id"),
                            rs.getString("name"),
                            rs.getString("specialization"));
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    // ===============================
    // Search Doctor by Specialization
    // ===============================
    public List<Doctor> searchDoctorBySpecialization(String specialization) {

        List<Doctor> doctors = new ArrayList<>();

        String sql = "SELECT * FROM doctors WHERE specialization = ?";

        try (
                Connection conn = DBConnection.getConnection();
                PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, specialization);

            try (ResultSet rs = pstmt.executeQuery()) {

                while (rs.next()) {

                    Doctor doctor = new Doctor(
                            rs.getInt("doctor_id"),
                            rs.getString("name"),
                            rs.getString("specialization"));

                    doctors.add(doctor);
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return doctors;
    }

    // ===============================
    // Display All Doctors
    // ===============================
    public List<Doctor> getAllDoctors() {

        List<Doctor> doctors = new ArrayList<>();

        String sql = "SELECT * FROM doctors";

        try (
                Connection conn = DBConnection.getConnection();
                PreparedStatement pstmt = conn.prepareStatement(sql);
                ResultSet rs = pstmt.executeQuery()) {

            while (rs.next()) {

                Doctor doctor = new Doctor(
                        rs.getInt("doctor_id"),
                        rs.getString("name"),
                        rs.getString("specialization"));

                doctors.add(doctor);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return doctors;
    }

    // ===============================
    // Update Doctor
    // ===============================
    public void updateDoctor(Doctor doctor) {

        String sql = "UPDATE doctors SET name = ?, specialization = ? WHERE doctor_id = ?";

        try (
                Connection conn = DBConnection.getConnection();
                PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, doctor.getName());
            pstmt.setString(2, doctor.getSpecialization());
            pstmt.setInt(3, doctor.getDoctorId());

            int rows = pstmt.executeUpdate();

            if (rows > 0)
                System.out.println("Doctor updated successfully.");
            else
                System.out.println("Doctor not found.");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // ===============================
    // Delete Doctor
    // ===============================
    public void deleteDoctor(int doctorId) {

        String sql = "DELETE FROM doctors WHERE doctor_id = ?";

        try (
                Connection conn = DBConnection.getConnection();
                PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, doctorId);

            int rows = pstmt.executeUpdate();

            if (rows > 0)
                System.out.println("Doctor deleted successfully.");
            else
                System.out.println("Doctor not found.");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
 // ===============================
 // Add Doctor Slot
 // ===============================
 public boolean addSlot(int doctorId, String slot) {

     String sql = "INSERT INTO doctor_slots (doctor_id, slot_time) VALUES (?, ?)";

     try (
             Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

         pstmt.setInt(1, doctorId);
         pstmt.setString(2, slot);

         return pstmt.executeUpdate() > 0;

     } catch (SQLException e) {
         e.printStackTrace();
     }

     return false;
 }
 
//===============================
//Remove Doctor Slot
//===============================
public boolean removeSlot(int doctorId, String slot) {

  String sql = "DELETE FROM doctor_slots WHERE doctor_id = ? AND slot_time = ?";

  try (
          Connection conn = DBConnection.getConnection();
          PreparedStatement pstmt = conn.prepareStatement(sql)) {

      pstmt.setInt(1, doctorId);
      pstmt.setString(2, slot);

      return pstmt.executeUpdate() > 0;

  } catch (SQLException e) {
      e.printStackTrace();
  }

  return false;
}

//===============================
//Get Available Slots
//===============================
public List<String> getAvailableSlots(int doctorId) {

 List<String> slots = new ArrayList<>();

 String sql = "SELECT slot_time FROM doctor_slots WHERE doctor_id = ? ORDER BY slot_time";

 try (
         Connection conn = DBConnection.getConnection();
         PreparedStatement pstmt = conn.prepareStatement(sql)) {

     pstmt.setInt(1, doctorId);

     try (ResultSet rs = pstmt.executeQuery()) {

         while (rs.next()) {

             slots.add(rs.getString("slot_time"));

         }

     }

 } catch (SQLException e) {
     e.printStackTrace();
 }

 return slots;
}

//===============================
//Delete All Slots
//===============================
public boolean clearSlots(int doctorId) {

 String sql = "DELETE FROM doctor_slots WHERE doctor_id = ?";

 try (
         Connection conn = DBConnection.getConnection();
         PreparedStatement pstmt = conn.prepareStatement(sql)) {

     pstmt.setInt(1, doctorId);

     pstmt.executeUpdate();

     return true;

 } catch (SQLException e) {
     e.printStackTrace();
 }

 return false;
}

}