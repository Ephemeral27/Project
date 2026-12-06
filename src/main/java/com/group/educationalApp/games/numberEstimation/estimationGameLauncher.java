package com.group.educationalApp.games.numberEstimation;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

/**
 * Launches the Number Estimation activity as a standalone JavaFX application.
 */
public class estimationGameLauncher extends Application {

    /**
     * Loads the estimation screen and displays it in the primary stage.
     *
     * @param primaryStage the main window provided by JavaFX
     * @throws Exception if the FXML file cannot be loaded
     */
    @Override
    public void start(Stage primaryStage) throws Exception {
        Parent root = FXMLLoader.load(getClass().getResource("/numberRecognition/estimation.fxml"));
        Scene scene = new Scene(root);
        primaryStage.setTitle("Number Estimation");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    /**
     * Application entry point.
     *
     * @param args command-line arguments (unused)
     */
    public static void main(String[] args) {
        launch(args);
    }
}