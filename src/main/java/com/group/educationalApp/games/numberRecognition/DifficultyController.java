package com.group.educationalApp.games.numberRecognition;
import javafx.fxml.FXML;
import javafx.event.ActionEvent;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.fxml.FXMLLoader;
import javafx.stage.Stage;

import java.io.IOException;

/**
 * Controller for the difficulty selection page. Starts the dice activity
 * with the level the student picks.
 */
public class DifficultyController {
    /**
     * Loads the number recognition activity with the Difficulty level EASY
     * @param event the button click that triggered the method
     * @throws IOException if the activity cannot be loaded
     */
    @FXML
    public void selectEasy(ActionEvent event) throws IOException{
        startGame(event, Difficulty.EASY);
    }
    /**
     * Loads the number recognition activity with the Difficulty level MEDIUM
     * @param event the button click that triggered the method
     * @throws IOException if the activity cannot be loaded
     */
    @FXML
    public void selectMedium(ActionEvent event) throws IOException{
        startGame(event, Difficulty.MEDIUM);
    }
    /**
     * Loads the number recognition activity with the Difficulty level HARD
     * @param event the button click that triggered the method
     * @throws IOException if the activity cannot be loaded
     */
    @FXML
    public void selectHard(ActionEvent event) throws IOException{
        startGame(event, Difficulty.HARD);
    }

    /**
     * Creates and loads a new dice game activity with the selected difficulty level
     * @param event the Node the triggered the start method
     * @param difficulty the selected difficulty level
     * @throws IOException if an error occurs while loading the activity
     */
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