package com.pms.dao;

import com.pms.db.DBConnection;
import com.pms.model.Patient;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class PatientDAO {
    public void insertPatient(Patient patient) {
        String sql = "INSERT INTO patients(name, age, gender, diagnosis, contact_no) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, patient.getName());
            stmt.setInt(2, patient.getAge());
            stmt.setString(3, patient.getGender());
            stmt.setString(4, patient.getDiagnosis());
            stmt.setString(5, patient.getContactNo());

            stmt.executeUpdate();
            System.out.println("Patient inserted successfully!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public List<Patient> getAllPatients() {
        List<Patient> patients = new ArrayList<>();
        String sql = "SELECT * FROM patients";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Patient p = new Patient(
                        rs.getInt("patient_id"),
                        rs.getString("name"),
                        rs.getInt("age"),
                        rs.getString("gender"),
                        rs.getString("diagnosis"),
                        rs.getString("contact_no")
                );
                patients.add(p);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return patients;
    }

    public void deletePatient(int id) {
        String sql = "DELETE FROM patients WHERE patient_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            int rows = stmt.executeUpdate();

            if (rows > 0) {
                System.out.println("Patient deleted successfully");
            } else {
                System.out.println("No patient found with that ID.");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}
