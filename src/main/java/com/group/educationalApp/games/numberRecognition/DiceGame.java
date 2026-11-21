package com.group.educationalApp.games.numberRecognition;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class DiceGame {
    private Parent view;

    public DiceGame() throws IOException {

        FXMLLoader loader = new FXMLLoader(
                getClass().getResource("/numberRecognition/dice.fxml")
        );

        view = loader.load();
    }

    public Parent getView() {
        return view;
    }
}
