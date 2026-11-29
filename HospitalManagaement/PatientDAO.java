import java.sql.*;

public class PatientDAO {


    public void registerPatient(Patient p) {

        String sql = "INSERT INTO patients VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, p.getPatientId());
            ps.setString(2, p.getName());
            ps.setInt(3, p.getAge());
            ps.setString(4, p.getDisease());
            ps.setString(5, p.getDoctorName());
            ps.setDouble(6, p.getConsultationFee());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Patient Registered Successfully!");
            }

        } catch (SQLException e) {
            System.out.println("Register Error: " + e.getMessage());
        }
    }

    public void displayPatients() {

        String sql = "SELECT * FROM patients";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            System.out.println("\n===== PATIENT RECORDS =====");

            while (rs.next()) {

                Patient p = new Patient(
                    rs.getInt("patientId"),
                    rs.getString("patientName"),
                    rs.getInt("age"),
                    rs.getString("disease"),
                    rs.getString("doctorName"),
                    rs.getDouble("consultationFee")
                );

                p.displayDetails();
                System.out.println("-------------------------");
            }

        } catch (SQLException e) {
            System.out.println("Display Error: " + e.getMessage());
        }
    }

    public void searchPatient(int patientId) {

        String sql = "SELECT * FROM patients WHERE patientId = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, patientId);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    Patient p = new Patient(
                        rs.getInt("patientId"),
                        rs.getString("patientName"),
                        rs.getInt("age"),
                        rs.getString("disease"),
                        rs.getString("doctorName"),
                        rs.getDouble("consultationFee")
                    );

                    System.out.println("\n===== PATIENT FOUND =====");
                    p.displayDetails();

                } else {
                    System.out.println("Patient Not Found!");
                }
            }

        } catch (SQLException e) {
            System.out.println("Search Error: " + e.getMessage());
        }
    }
    public void updateDoctor(int patientId, String newDoctorName) {

        String sql = "UPDATE patients SET doctorName = ? WHERE patientId = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, newDoctorName);
            ps.setInt(2, patientId);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Doctor Assignment Updated Successfully!");
            } else {
                System.out.println("Patient Not Found!");
            }

        } catch (SQLException e) {
            System.out.println("Update Error: " + e.getMessage());
        }
    }

    public void deletePatient(int patientId) {

        String sql = "DELETE FROM patients WHERE patientId = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, patientId);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Patient Deleted Successfully!");
            } else {
                System.out.println("Patient Not Found!");
            }

        } catch (SQLException e) {
            System.out.println("Delete Error: " + e.getMessage());
        }
    }
}