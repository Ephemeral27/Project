package com.group.educationalApp.games.numberRecognition;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.Parent;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

public class DiceGameLauncher extends Application {
    protected static int tries = 3;
    @Override
    public void start(Stage gameStage) throws Exception {

        DiceGame diceGame = new DiceGame();

        Parent root = diceGame.getView();

        gameStage.setTitle("Dice Game - Testing");
        gameStage.setScene(new Scene(root,600,600)); //scene width and height check with others to keep consistent
        gameStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}