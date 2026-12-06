package com.group.educationalApp.app;
import com.group.educationalApp.app.api.ApiClient;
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

public class MainAppController {
    @FXML
    public TextField studentID;
    @FXML
    public TextField classroomID;

    @FXML
    public Label welcomeMessage;

    private final ApiClient apiClient = new ApiClient();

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

        try {

            LoginResponse response =
                    apiClient.login(id, code);

            //System.out.println("Welcome " + response.name());
            welcomeMessage.setText("Welcome " + response.name()+"!");

            //System.out.println("Grade: " + response.grade());

            //System.out.println(
                    //"Activities: " + response.allowedActivities()
            //);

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

        } catch (IOException | InterruptedException ex) {

            ex.printStackTrace();

            welcomeMessage.setText("Something went wrong. Please try again.");

        } catch (RuntimeException ex) {

            ex.printStackTrace();

            welcomeMessage.setText("Incorrect Student ID or classroom code");

        }
    }

}
