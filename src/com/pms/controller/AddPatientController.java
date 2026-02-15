package com.pms.controller;

import com.pms.dao.PatientDAO;
import com.pms.model.Patient;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.Node;
import javafx.scene.control.*;
import javafx.stage.Stage;

public class AddPatientController {

    @FXML private TextField nameField;
    @FXML private TextField ageField;
    @FXML private ComboBox<String> genderBox;
    @FXML private TextArea diagnosisArea;
    @FXML private TextField contactField;

    private PatientDAO patientDAO = new PatientDAO();

    @FXML
    public void initialize() {
        genderBox.getItems().addAll("Male", "Female", "Other");
    }

    @FXML
    private void handleAddPatient() {
        try {
            String name = nameField.getText();
            int age = Integer.parseInt(ageField.getText());
            String gender = genderBox.getValue();
            String diagnosis = diagnosisArea.getText();
            String contact = contactField.getText();

            Patient patient = new Patient(name, age, gender, diagnosis, contact);
            System.out.println("Add button clicked");

            patientDAO.insertPatient(patient); // 🔥 SAVE TO DATABASE

            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Success");
            alert.setHeaderText(null);
            alert.setContentText("Patient added successfully!");
            alert.showAndWait();

            clearFields();

        } catch (Exception e) {
            e.printStackTrace();
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setContentText("Error adding patient. Please check inputs.");
            alert.showAndWait();
        }
    }

    private void clearFields() {
        nameField.clear();
        ageField.clear();
        genderBox.setValue(null);
        diagnosisArea.clear();
        contactField.clear();
    }

    @FXML
    private void goBack(ActionEvent event) throws Exception {
        Parent root = FXMLLoader.load(getClass().getResource("/pms/dashboard.fxml"));
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.setScene(new Scene(root, 900, 600));
    }
}
