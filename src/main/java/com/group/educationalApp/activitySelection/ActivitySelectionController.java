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

/**
 * Controller for the activity selection page. Enables only the activities
 * the logged in student is allowed to use and opens the chosen activity.
 */
public class ActivitySelectionController {

    /** Button that opens the Number Estimation activity. */
    @FXML
    public Button numberEstimationButton;

    /** Button that opens the Number Recognition activity. */
    @FXML
    private Button numberRecognitionButton;

    /** Button that logs the student out and returns to the login page. */
    @FXML
    public Button backToLogin;

    /**
     * Disables the activity buttons if no student is logged in, otherwise
     * enables only the activities allowed by the backend.
     */
    @FXML
    public void initialize() {

        LoginResponse student = StudentSession.getStudent();

        if (student == null) {
            numberEstimationButton.setDisable(true);
            numberRecognitionButton.setDisable(true);
            return;
        }

        numberEstimationButton.setDisable(
            !student.allowedActivities().contains("Estimation")
        );

        numberRecognitionButton.setDisable(
            !student.allowedActivities().contains("NumberRecognition")
        );
    }

    /**
     * Opens the Number Recognition difficulty selection page.
     *
     * @throws IOException if the difficulty selection FXML file cannot be loaded
     */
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
     * Opens the Number Estimation activity.
     *
     * @throws IOException if the estimation FXML file cannot be loaded
     */
    @FXML
    private void openNumberEstimation() throws IOException {

        FXMLLoader loader = new FXMLLoader(
                getClass().getResource("/numberRecognition/estimation.fxml")
        );

        Parent root = loader.load();

        Stage stage = (Stage) numberEstimationButton
                .getScene().getWindow();

        stage.setTitle("Number Estimation");
        stage.setScene(new Scene(root, 600, 600));
        stage.show();
    }

    /**
     * Clears the current student session and returns to the login page.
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

        stage.setTitle("Login");
        stage.setScene(new Scene(root, 600, 600));
        stage.show();
    }
}