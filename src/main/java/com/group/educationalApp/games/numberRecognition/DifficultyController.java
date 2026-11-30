package com.group.educationalApp.games.numberRecognition;
import javafx.fxml.FXML;
import javafx.event.ActionEvent;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.fxml.FXMLLoader;
import javafx.stage.Stage;

import java.io.IOException;
public class DifficultyController {

    @FXML
    public void selectEasy(ActionEvent event) throws IOException{
        startGame(event, Difficulty.EASY);
    }
    @FXML
    public void selectMedium(ActionEvent event) throws IOException{
        startGame(event, Difficulty.MEDIUM);
    }
    @FXML
    public void selectHard(ActionEvent event) throws IOException{
        startGame(event, Difficulty.HARD);
    }

    private void startGame(ActionEvent event, Difficulty difficulty)
            throws IOException {

        // Create the game with the selected difficulty
        DiceGame diceGame = new DiceGame(difficulty);

        // Get the game's visual layout
        Parent root = diceGame.getView();

        // Find the current window
        Stage stage = (Stage) ((Node) event.getSource())
                .getScene().getWindow();

        // Switch from difficulty screen to dice game
        stage.setScene(new Scene(root, 600, 600));
    }

}
