package com.group.educationalApp.activitySelection;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

/**
 * Launches the activity selection page as a standalone application.
 */
public class ActivitySelectionLauncher extends Application {

    /**
     * Loads the activity selection page and displays the window.
     *
     * @param stage the main window
     * @throws Exception if the FXML file cannot be loaded
     */
    @Override
    public void start(Stage stage) throws Exception {

        FXMLLoader loader = new FXMLLoader(
            getClass().getResource("/activitySelection/activitySelection.fxml")
        );

        Scene scene = new Scene(loader.load(), 600, 600);

        stage.setTitle("Activity Selection");
        stage.setScene(scene);
        stage.setResizable(false);
        stage.show();
    }

    /**
     * Launches the JavaFX application.
     *
     * @param args command line arguments
     */
    public static void main(String[] args) {
        launch(args);
    }
}