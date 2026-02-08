package com.pms.controller;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.scene.Node;
import javafx.event.ActionEvent;

public class DashboardController {

    private void loadScene(ActionEvent event, String fxml) throws Exception {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/pms/" + fxml));
        Scene scene = new Scene(loader.load());
        Stage stage = (Stage)((Node)event.getSource()).getScene().getWindow();
        stage.setScene(scene);
        stage.show();
    }

    @FXML private void goToAddPatient(ActionEvent e) throws Exception { loadScene(e, "add_patient.fxml"); }
    @FXML private void goToViewPatients(ActionEvent e) throws Exception { loadScene(e, "view_patients.fxml"); }
    @FXML
    private void goToDeletePatient(ActionEvent event) throws Exception {
        Parent root = FXMLLoader.load(getClass().getResource("/pms/delete_patient.fxml"));
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.setScene(new Scene(root, 900, 600));
    }

    @FXML private void logout(ActionEvent e) throws Exception { loadScene(e, "login.fxml"); }
}
