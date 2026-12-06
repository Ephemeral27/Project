
package com.group.educationalApp.app;

import com.group.educationalApp.app.api.ApiClient;
import com.group.educationalApp.app.api.LoginResponse;

import javafx.event.ActionEvent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class MainAppControllerTest {

    private MainAppController controller;
    private ApiClient apiClient;

    private TextField studentID;
    private TextField classroomID;
    private Label welcomeMessage;

    private Stage stage;
    private Button button;

    @BeforeAll
    static void initializeJavaFX() {
        MainAppJavaFXTestUtils.initializeJavaFX();
    }

    private void setupController() {

        controller = new MainAppController();

        // Create a mock backend
        apiClient = mock(ApiClient.class);

        // Inject mock into controller
        controller.setApiClient(apiClient);

        // Initialize JavaFX controls
        studentID = new TextField();
        classroomID = new TextField();
        welcomeMessage = new Label();

        controller.studentID = studentID;
        controller.classroomID = classroomID;
        controller.welcomeMessage = welcomeMessage;

        // Create a window and button for navigation tests
        stage = new Stage();
        button = new Button("Login");

        stage.setScene(
                new Scene(new StackPane(button), 600, 600)
        );
    }

    @Test
    void setWelcomeMessageShouldUpdateLabel() throws Exception {

        MainAppJavaFXTestUtils.runOnFXThread(() -> {

            setupController();

            controller.setWelcomeMessage("Welcome Salma!");

            assertEquals(
                    "Welcome Salma!",
                    welcomeMessage.getText()
            );
        });
    }

    @Test
    void successfulLoginShouldDisplayWelcomeMessage()
            throws Exception {

        MainAppJavaFXTestUtils.runOnFXThread(() -> {

            setupController();

            studentID.setText("123");
            classroomID.setText("ABC");

            LoginResponse response = mock(LoginResponse.class);

            when(response.name()).thenReturn("Salma");

            try {
                when(apiClient.login("123", "ABC"))
                        .thenReturn(response);

                controller.loginStudent(
                        new ActionEvent(button, button)
                );

                assertEquals(
                        "Welcome Salma!",
                        welcomeMessage.getText()
                );

                assertNotNull(stage.getScene());
                assertNotNull(stage.getScene().getRoot());

                // Verify backend was called with correct credentials
                verify(apiClient).login("123", "ABC");

                // Verify that the activity selection screen loaded
                assertEquals(
                        "Activity Selection",
                        stage.getTitle()
                );

            } catch (Exception e) {
                fail("Successful login failed: " + e.getMessage());
            } finally {
                stage.close();
            }
        });
    }

    @Test
    void incorrectCredentialsShouldDisplayError()
            throws Exception {

        MainAppJavaFXTestUtils.runOnFXThread(() -> {

            setupController();

            studentID.setText("999");
            classroomID.setText("WRONG");

            try {
                when(apiClient.login("999", "WRONG"))
                        .thenThrow(new RuntimeException("Invalid login"));

                controller.loginStudent(
                        new ActionEvent(button, button)
                );

                assertEquals(
                        "Incorrect Student ID or classroom code",
                        welcomeMessage.getText()
                );

                // Verify the backend received the credentials
                verify(apiClient).login("999", "WRONG");

                // The student should remain on the login screen
                assertNull(stage.getTitle());

            } catch (Exception e) {
                fail("Incorrect login test failed");
            } finally {
                stage.close();
            }
        });
    }

    @Test
    void emptyStudentIDShouldDisplayValidationMessage()
            throws Exception {

        MainAppJavaFXTestUtils.runOnFXThread(() -> {

            setupController();

            studentID.setText("");
            classroomID.setText("ABC");

            controller.loginStudent(
                    new ActionEvent(button, button)
            );

            assertEquals(
                    "Please enter your Student ID and classroom code.",
                    welcomeMessage.getText()
            );

            // The API should not be called
            verifyNoInteractions(apiClient);

            stage.close();
        });
    }

    @Test
    void emptyClassroomIDShouldDisplayValidationMessage()
            throws Exception {

        MainAppJavaFXTestUtils.runOnFXThread(() -> {

            setupController();

            studentID.setText("123");
            classroomID.setText("");

            controller.loginStudent(
                    new ActionEvent(button, button)
            );

            assertEquals(
                    "Please enter your Student ID and classroom code.",
                    welcomeMessage.getText()
            );

            verifyNoInteractions(apiClient);

            stage.close();
        });
    }

    @Test
    void whitespaceShouldBeRemovedFromCredentials()
            throws Exception {

        MainAppJavaFXTestUtils.runOnFXThread(() -> {

            setupController();

            studentID.setText(" 123 ");
            classroomID.setText(" ABC ");

            LoginResponse response = mock(LoginResponse.class);

            when(response.name()).thenReturn("Salma");

            try {
                when(apiClient.login("123", "ABC"))
                        .thenReturn(response);

                controller.loginStudent(
                        new ActionEvent(button, button)
                );

                verify(apiClient).login("123", "ABC");

                assertEquals(
                        "Welcome Salma!",
                        welcomeMessage.getText()
                );

            } catch (Exception e) {
                fail("Whitespace test failed");
            } finally {
                stage.close();
            }
        });
    }

    @Test
    void networkErrorShouldDisplayErrorMessage()
            throws Exception {

        MainAppJavaFXTestUtils.runOnFXThread(() -> {

            setupController();

            studentID.setText("123");
            classroomID.setText("ABC");

            try {
                when(apiClient.login("123", "ABC"))
                        .thenThrow(new IOException("Server unavailable"));

                controller.loginStudent(
                        new ActionEvent(button, button)
                );

                assertEquals(
                        "Something went wrong. Please try again.",
                        welcomeMessage.getText()
                );

            } catch (Exception e) {
                fail("Network error test failed"+ e.getMessage(), e);
            } finally {
                stage.close();
            }
        });
    }

    @Test
    void interruptedRequestShouldDisplayErrorMessage()
            throws Exception {

        MainAppJavaFXTestUtils.runOnFXThread(() -> {

            setupController();

            studentID.setText("123");
            classroomID.setText("ABC");

            try {
                when(apiClient.login("123", "ABC"))
                        .thenThrow(new InterruptedException());

                controller.loginStudent(
                        new ActionEvent(button, button)
                );

                assertEquals(
                        "Something went wrong. Please try again.",
                        welcomeMessage.getText()
                );

            } catch (Exception e) {
                fail("Interrupted request test failed");
            } finally {
                stage.close();
            }
        });
    }
}
