package com.group.educationalApp.activitySelection;

import javafx.fxml.FXML;
import com.group.educationalApp.app.api.StudentSession;
import com.group.educationalApp.app.api.LoginResponse;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.Parent;
import javafx.stage.Stage;

import java.io.IOException;

public class ActivitySelectionController {
    @FXML
    public Button numberEstimationButton;
    
    @FXML
    public void initialize() {

        LoginResponse student = StudentSession.getStudent();

        // Disable activities if no student is logged in
        if (student == null) {
            numberEstimationButton.setDisable(true);
            numberRecognitionButton.setDisable(true);
            return;
        }

        // Enable only activities allowed by the backend
        numberEstimationButton.setDisable(
            !student.allowedActivities().contains("Estimation")
        );

        numberRecognitionButton.setDisable(
            !student.allowedActivities().contains("NumberRecognition")
        );
    }
    
    @FXML
    public Button backToLogin;
    /**
     * Handles the Number Recognition button click.
     * Currently prints a message to the console.
     */
   // @FXML
   // private void openNumberRecognition() {
        //System.out.println("Number Recognition selected");
    //}
    @FXML
    private Button numberRecognitionButton;
    @FXML
    private void openNumberRecognition() throws IOException {

        FXMLLoader loader = new FXMLLoader(
                getClass().getResource("/numberRecognition/difficultySelection.fxml")
        );

        Parent root = loader.load();

        Stage stage = (Stage) numberRecognitionButton
                .getScene().getWindow();

        stage.setTitle("Number Recognition");
        stage.setScene(new Scene(root, 600, 600));
        stage.show();
    }

    /**
     * Handles the Number Estimation button click.
     * Currently prints a message to the console.
     */
    @FXML
    private void openNumberEstimation() throws IOException {

        FXMLLoader loader = new FXMLLoader(
                getClass().getResource("/numberRecognition/estimation.fxml")
        );

        Parent root = loader.load();

        Stage stage = (Stage) numberEstimationButton
                .getScene().getWindow();

        stage.setTitle("Number Recognition");
        stage.setScene(new Scene(root, 600, 600));
        stage.show();
    }

    /**
     * Handles the Back to Login button click.
     * Loads the login page and displays it in the current window.
     *
     * @throws IOException if the login FXML file cannot be loaded
     */
    @FXML
    private void openLogin() throws IOException {
    	StudentSession.clear();

        FXMLLoader loader = new FXMLLoader(
                getClass().getResource("/MainApp/MainApp.fxml")
        );

        Parent root = loader.load();

        Stage stage = (Stage) backToLogin
                .getScene().getWindow();

        stage.setTitle("Number Recognition");
        stage.setScene(new Scene(root, 600, 600));
        stage.show();
    }
}
