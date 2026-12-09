package com.group.educationalApp.games.numberRecognition;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.Parent;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import java.io.IOException;

/**
 * Launches the Number Recognition activity as a standalone application for testing.
 */
public class DiceGameLauncher extends Application {
    /** Default number of tries. */
    protected static int tries = 3;
    /**
     * Loads the Number Recognition Dice Game's difficulty screen
     */
    @Override
    //changed from exception to IOExeption
    public void start(Stage gameStage) throws IOException {

        FXMLLoader loader = new FXMLLoader(
                getClass().getResource("/numberRecognition/difficultySelection.fxml")
        );

        Parent root = loader.load();

        gameStage.setTitle("Difficulty Selection - Testing");
        gameStage.setScene(new Scene(root, 600, 600));
        gameStage.show();
        //DiceGame diceGame = new DiceGame();

        //Parent root = diceGame.getView();

        //gameStage.setTitle("Dice Game - Testing");
        //gameStage.setScene(new Scene(root,600,600)); //scene width and height check with others to keep consistent
        //gameStage.show();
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