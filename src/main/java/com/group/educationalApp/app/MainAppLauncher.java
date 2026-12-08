package com.group.educationalApp.app;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.Parent;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import java.io.IOException;

import javafx.application.Application;

/**
 * Launches the application on the login page.
 */
public class MainAppLauncher extends Application {

    /**
     * Loads the login page and shows it in the main window.
     *
     * @param gameStage the main window provided by JavaFX
     * @throws IOException if the login FXML file cannot be loaded
     */
    @Override
    //changed from exception to IOExeption
    public void start(Stage gameStage) throws IOException {

        FXMLLoader loader = new FXMLLoader(
                getClass().getResource("/MainApp/MainApp.fxml")
        );

        Parent root = loader.load();

        gameStage.setTitle("Main App - Testing");
        gameStage.setScene(new Scene(root, 600, 600));
        gameStage.show();

    }

    /**
     * Application entry point.
     *
     * @param args command line arguments
     */
    public static void main(String[] args) {
        launch(args);
    }
}