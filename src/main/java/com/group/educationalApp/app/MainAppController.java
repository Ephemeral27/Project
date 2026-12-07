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

public class MainAppController {
    @FXML
    public TextField studentID;
    @FXML
    public TextField classroomID;

    @FXML
    public Label welcomeMessage;

    //private final ApiClient apiClient = new ApiClient();

    //testing
    private ApiClient apiClient = new ApiClient();
    // Package-private: allows tests to inject a mock API client
    void setApiClient(ApiClient apiClient) {
        this.apiClient = apiClient;
    }

    @FXML
    public void setWelcomeMessage(String message){
        welcomeMessage.setText(message);
    }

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
