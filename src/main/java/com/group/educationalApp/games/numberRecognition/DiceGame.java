package com.group.educationalApp.games.numberRecognition;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

/**
 * Wraps the dice activity view and configures its controller with the chosen difficulty.
 */
public class DiceGame{
    /** The loaded layout of the dice activity. */
    private Parent view;

    /** The difficulty the student selected. */
    private Difficulty difficulty;

    /**
     * Loads the Number Recognition Dice activity
     * @param difficulty the selected difficulty setting by the user for the activity
     * @throws IOException if the FXML file cannot be accessed or an error occurs while doing so
     */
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

    /**
     * Returns the loaded dice activity layout.
     *
     * @return the root node of the dice activity
     */
    public Parent getView() {
        return view;
    }
}