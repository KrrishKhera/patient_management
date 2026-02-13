package com.pms.controller;

import com.pms.dao.PatientDAO;
import com.pms.model.Patient;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.scene.Node;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

public class ViewPatientsController {

    @FXML private TableView<Patient> patientTable;
    @FXML private TableColumn<Patient, Integer> idCol;
    @FXML private TableColumn<Patient, String> nameCol;
    @FXML private TableColumn<Patient, Integer> ageCol;
    @FXML private TableColumn<Patient, String> genderCol;
    @FXML private TableColumn<Patient, String> diagCol;
    @FXML private TableColumn<Patient, String> contactCol;

    private PatientDAO patientDAO = new PatientDAO();

    @FXML
    public void initialize() {
        // Link table columns to Patient model fields
        idCol.setCellValueFactory(new PropertyValueFactory<>("patientId"));
        nameCol.setCellValueFactory(new PropertyValueFactory<>("name"));
        ageCol.setCellValueFactory(new PropertyValueFactory<>("age"));
        genderCol.setCellValueFactory(new PropertyValueFactory<>("gender"));
        diagCol.setCellValueFactory(new PropertyValueFactory<>("diagnosis"));
        contactCol.setCellValueFactory(new PropertyValueFactory<>("contactNo"));

        loadPatients();
    }

    private void loadPatients() {
        ObservableList<Patient> patientList =
                FXCollections.observableArrayList(patientDAO.getAllPatients());
        patientTable.setItems(patientList);
    }

    @FXML
    private void goBack(ActionEvent event) throws Exception {
        Parent root = FXMLLoader.load(getClass().getResource("/pms/dashboard.fxml"));
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.setScene(new Scene(root, 900, 600));
        stage.setTitle("Patient Management System");
    }
}
