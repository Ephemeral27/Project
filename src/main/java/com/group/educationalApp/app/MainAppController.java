package com.group.educationalApp.app;
import com.group.educationalApp.app.api.ApiClient;
import com.group.educationalApp.app.api.StudentSession;
import com.group.educationalApp.app.api.LoginResponse;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import java.io.IOException;

import javafx.animation.PauseTransition;
import javafx.util.Duration;
import com.group.educationalApp.app.api.StudentSession;

/**
 * Controller for the login page. Validates the student ID and classroom code,
 * logs the student in through the API, and moves to the activity selection page.
 */
public class MainAppController {

    /** Text field where the student enters their student ID. */
    @FXML
    public TextField studentID;

    /** Text field where the student enters their classroom code. */
    @FXML
    public TextField classroomID;

    /** Label that shows welcome and error messages. */
    @FXML
    public Label welcomeMessage;

    //private final ApiClient apiClient = new ApiClient();

    //testing
    /** Client used to send login requests to the backend. */
    private ApiClient apiClient = new ApiClient();

    /**
     * Replaces the default API client, used so tests can inject a mock.
     *
     * @param apiClient the API client to use for login requests
     */
    // Package-private: allows tests to inject a mock API client
    void setApiClient(ApiClient apiClient) {
        this.apiClient = apiClient;
    }

    /**
     * Displays the given message in the welcome label.
     *
     * @param message the text to display
     */
    @FXML
    public void setWelcomeMessage(String message){
        welcomeMessage.setText(message);
    }

    /**
     * Logs the student in using the entered student ID and classroom code.
     * Shows an error message if a field is empty, the login fails, or the next
     * page cannot be loaded. On success, shows a welcome message and loads the
     * activity selection page after a short delay.
     *
     * @param event the button click that triggered the login
     */
    @FXML
    public void loginStudent(ActionEvent event) {
        //testing
        welcomeMessage.setText("");
        String id = studentID.getText().trim();
        String code = classroomID.getText().trim();
        //make sure both inputs are flled
        if (id.isEmpty() || code.isEmpty()) {
            welcomeMessage.setText(
                    "Please enter your Student ID and classroom code."
            );
            return;
        }
        try {

            LoginResponse response =
                    apiClient.login(id, code);
            StudentSession.setStudent(response);
            
            welcomeMessage.setText("Welcome " + response.name()+"!");

            // 2. Create a timer for 2 seconds
            PauseTransition pause = new PauseTransition(Duration.seconds(1));
            pause.setOnFinished(e -> {
            try {
                // 3. Load the activity selection page
                FXMLLoader loader = new FXMLLoader(
                        getClass().getResource("/activitySelection/activitySelection.fxml")
                );

                Parent root = loader.load();

                // 4. Get the current window
                Stage stage = (Stage) ((Node) event.getSource())
                        .getScene().getWindow();

                // 5. Change the current scene
                stage.setScene(new Scene(root, 600, 600));
                stage.setTitle("Activity Selection");
            }
            catch (IOException ex) {

                ex.printStackTrace();

                welcomeMessage.setText(
                        "Something went wrong. Please try again."
                );

            }
            });
            //starts timer
            pause.play();
        }
        //testing
        catch (InterruptedException ex) {
            Thread.currentThread().interrupt();
            welcomeMessage.setText(
                    "Something went wrong. Please try again."
            );
        }

        catch (RuntimeException ex) {

            ex.printStackTrace();

            welcomeMessage.setText("Incorrect Student ID or classroom code");

        }
        catch (IOException ex) {

            ex.printStackTrace();

            welcomeMessage.setText(
                    "Something went wrong. Please try again."
            );

        }

    }

}