package com.group.educationalApp.app;
import com.group.educationalApp.app.api.ApiClient;
import com.group.educationalApp.app.api.LoginResponse;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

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

        String id = studentID.getText();
        String code = classroomID.getText();

        try {

            LoginResponse response =
                    apiClient.login(id, code);

            //System.out.println("Welcome " + response.name());
            welcomeMessage.setText("Welcome " + response.name()+"!");

            //System.out.println("Grade: " + response.grade());

            //System.out.println(
                    //"Activities: " + response.allowedActivities()
            //);

        } catch (IOException | InterruptedException ex) {

            ex.printStackTrace();

        } catch (RuntimeException ex) {

            //System.out.println(ex.getMessage());
            welcomeMessage.setText("Incorrect Student ID or classroom code");

        }
    }

}
