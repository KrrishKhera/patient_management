package com.pms;
import java.sql.Connection;
import com.pms.db.DBConnection;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Main extends Application {


    @Override
    public void start(Stage stage) throws Exception {

        Connection conn = DBConnection.getConnection();
        if (conn != null) {
            System.out.println("Connection test success!");
        } else {
            System.out.println("Connection test FAILED!");
        }

        FXMLLoader loader = new FXMLLoader(getClass().getResource("/pms/login.fxml"));
        Scene scene = new Scene(loader.load(), 900, 600);
        scene.getStylesheets().add(getClass().getResource("/pms/style.css").toExternalForm());

        stage.setTitle("Patient Management System");
        stage.centerOnScreen();
        stage.setMinWidth(900);
        stage.setMinHeight(600);

        stage.setScene(scene);
        stage.show();
    }


    public static void main(String[] args) {
        launch();
    }
}
