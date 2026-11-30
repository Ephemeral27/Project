package com.group.educationalApp.games.numberRecognition;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class DiceGame{
    private Parent view;
    private Difficulty difficulty;

    public DiceGame(Difficulty difficulty) throws IOException {
        this.difficulty = difficulty;
        FXMLLoader loader = new FXMLLoader(
                getClass().getResource("/numberRecognition/dice.fxml")
        );

        view = loader.load();
        //set difficulty in controller
        DiceController controller = loader.getController();

        controller.setDifficulty(difficulty);
    }

    public Parent getView() {
        return view;
    }
}
