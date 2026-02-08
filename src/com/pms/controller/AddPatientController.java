package com.pms.controller;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.Node;
import javafx.stage.Stage;

public class AddPatientController {

    @FXML private TextField idField;
    @FXML private TextField nameField;
    @FXML private TextField ageField;
    @FXML private ComboBox<String> genderBox;
    @FXML private TextArea diagnosisArea;
    @FXML private TextField contactField;

    @FXML
    public void initialize() {
        genderBox.getItems().addAll("Male", "Female", "Other");
    }

    @FXML
    private void handleAddPatient() {
        String id = idField.getText();
        String name = nameField.getText();
        String age = ageField.getText();
        String gender = genderBox.getValue();
        String diagnosis = diagnosisArea.getText();
        String contact = contactField.getText();

        System.out.println("Patient Added:");
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Gender: " + gender);
        System.out.println("Diagnosis: " + diagnosis);
        System.out.println("Contact: " + contact);

        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Success");
        alert.setHeaderText(null);
        alert.setContentText("Patient added successfully!");
        alert.showAndWait();

        idField.clear();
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
