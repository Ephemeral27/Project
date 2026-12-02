package com.group.educationalApp.app;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.Parent;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import java.io.IOException;

import javafx.application.Application;

public class MainAppLauncher extends Application {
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

    public static void main(String[] args) {
        launch(args);
    }
}
