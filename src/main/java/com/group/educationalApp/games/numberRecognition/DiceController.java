package com.group.educationalApp.games.numberRecognition;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.ProgressBar;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;


import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.control.Button;

import javafx.event.ActionEvent;
import javafx.stage.Stage;
//import java.awt.*;
//import java.awt.event.ActionEvent;
import javax.swing.*;
import java.io.IOException;
import java.util.Objects;
import java.util.Random;

import com.group.educationalApp.app.api.ScoreService;

/**
 * Controller for the Number Recognition dice activity. Shows four dice and
 * asks the student to enter their sum, tracking score, tries, and progress.
 */
public class DiceController {
    /** Tracks whether the score has already been submitted for this round. */
    private boolean scoreSubmitted = false;

    /** Button that returns the student to the activity selection page. */
    @FXML
    public Button backToActivitiesButton;

    /** Highest number a die can show, set by the chosen difficulty. */
    int limit;

    /** Sum of the four dice currently shown. */
    int correctAnswer;

    /** Number of questions the student has answered correctly. */
    int scoreValue;

    /** Number of tries the student has left. */
    int triesValue;

    /** Current fill amount of the progress bar, from 0 to 1. */
    double progress;

    /** Label that shows the student's current score. */
    @FXML
    private Label score;

    /** Label that shows how many tries are left. */
    @FXML
    private Label tries;

    /** Progress bar that fills as the student scores points. */
    @FXML
    private ProgressBar progressBar;

    /** Label that shows feedback after each answer. */
    @FXML
    private Label answerMessage;

    /** Text field where the student types their answer. */
    @FXML
    private TextField studentAnswer;

    /** Button that submits the student's answer. */
    @FXML
    private Button check;

    /** Image view for the first die. */
    @FXML
    private ImageView diceImage1;

    /** Image view for the second die. */
    @FXML
    private ImageView diceImage2;

    /** Image view for the third die. */
    @FXML
    private ImageView diceImage3;

    /** Image view for the fourth die. */
    @FXML
    private ImageView diceImage4;

    //set limit based on difficulty

    /**
     *Sets the activity's difficulty limit based on the given difficulty
     * @param difficulty the given difficulty selected by the user: easy, medium, hard
     */
    public void setDifficulty(Difficulty difficulty){
        limit = difficulty.getMaxValue();
    }
    //go back to difficulty page

    /**
     *returns the user to the difficulty selection page and updates the user's score
     * @param event the node that triggered the method ( a button )
     * @throws IOException if the FXML file cannot be accessed or an error occurs while doing so
     */
    public void backToDifficultyPage(ActionEvent event) throws IOException {

        FXMLLoader loader = new FXMLLoader(
                getClass().getResource("/numberRecognition/difficultySelection.fxml")
        );

        Parent root = loader.load();

        // Find the current window
        Stage stage = (Stage) ((Node) event.getSource())
                .getScene().getWindow();

        // Switch from difficulty screen to dice game
        stage.setScene(new Scene(root, 600, 600));
        //update score
        updateScore();
    }
    /**
     * Initializes the activity. Resets Score, Tries (the students available attempts) and the progress bar
     *
     */
    @FXML
    public void initialize() {
        // Initialize score
        resetScore();
        //scoreValue = 0;
        score.setText("Score: " + scoreValue);

        // Initialize tries
        setTries(5);

        scoreSubmitted = false;
    }

    /**
     * Generates 4 dice values between 1 and the given difficulty limit
     * Loads the dice images to the screen.
     * Also updates the correctAnswer variable
     */
    public void rollDice(){
        //call setscore and settries
        //trying to change score setup
        //setTries();

        //int limit = 6;
        //int correctAnswer;
        Random rand = new Random();
        int randomNum1 = rand.nextInt(1, limit + 1);
        int randomNum2 = rand.nextInt(1, limit + 1);
        int randomNum3 = rand.nextInt(1, limit + 1);
        int randomNum4 = rand.nextInt(1, limit + 1);
        //set right answer
        correctAnswer = randomNum1 + randomNum2 + randomNum3 + randomNum4;
        //get string values
        //String num1String = String.valueOf(randomNum1);
        //String num2String = String.valueOf(randomNum2);
        //String num3String = String.valueOf(randomNum3);
        //String num4String = String.valueOf(randomNum4);

        diceImage1.setImage(loadDiceImage(randomNum1));
        diceImage2.setImage(loadDiceImage(randomNum2));
        diceImage3.setImage(loadDiceImage(randomNum3));
        diceImage4.setImage(loadDiceImage(randomNum4));

    }
    //get image paths

    /**
     * Retrieves and returns the Dice image at the file path created using the given diceValue
     * @param diceValue the given dice number whose image we want to return
     * @return newDice the dice image with the value diceValue
     */
    private Image loadDiceImage(int diceValue) {
        String path = "/numberRecognition/"+diceValue+".png";
        Image newDice = new Image(Objects.requireNonNull(getClass().getResourceAsStream(path)));
        return newDice;
    }

    /**
     * Retrieves the student's answer and checks if it is the correct answer
     * if it is the correct answer:
     * loads the congratulation message, increases the score, and loads a new dice value
     * if the answer is incorrect:
     * loads a message prompting the student to try again, decreases tries, and loads a new dice value
     * @param event the node that triggered the method ( a button )
     * @throws java.lang.NumberFormatException is the value entered by the student is not a valid integer
     */
    public void checkAnswer(ActionEvent event){
        //get student answer
        //if(studentAnswer.getText() instanceof Integer){
        int givenAnswer = -1;
        try {
            givenAnswer = Integer.parseInt(studentAnswer.getText());

        }
        catch(java.lang.NumberFormatException e){
            answerMessage.setText("OOPs, you didn't enter a valid number, try again!");
            return;
        }
        //check if it matches the correct answer
        if (givenAnswer == correctAnswer){
            answerMessage.setText("Congrats! "+givenAnswer+" is the correct value!");
            //increase score
            increaseScore();
            //generate new value
            rollDice();
        }
        else {
            answerMessage.setText(""+givenAnswer+" isn't quite right, try again!");
            decreaseTries();
            rollDice();
        }

    }


    /**
     * updates the number of tries the user has
     * @param value the number of tries given to the user
     */
    public void setTries(int value){
        triesValue = value;
        tries.setText("Tries left: "+triesValue);
    }

    /**
     * decreases the number of tries the user has
     */
    public void decreaseTries(){
        if (triesValue >0) {
            setTries(--triesValue);
        }
        if (triesValue == 0){
            noTriesLeft();
        }
    }

    /**
     * loads the user's final score once they have run out of tries
     */
    public void noTriesLeft(){

        //print score
        answerMessage.setText("Congrats, your score is "+scoreValue+"/5!");
        //save score somehow to student profile
        updateScore();
    }


    /**
     * resets the user's score and progress bar to 0 when the game resets
     */
    private void resetScore(){
        scoreValue = 0;
        progress = 0;
        progressBar.setProgress(progress);
    }

    /**
     * increases the user's score and updates the progress bar whenever they get a question correct
     */
    private void increaseScore(){
        scoreValue ++;
        score.setText("Score: " + scoreValue);
        progress += 0.2;
        progressBar.setProgress(progress);

        if (scoreValue == 5) {
            completeScore();
            updateScore();
        }
    }

    /**
     * loads a message letting the user know they got a full score and save their score
     */
    private void completeScore(){
        answerMessage.setText("Your have gotten all 5 points! Select try again to try another level!");
        //update students score and save it
    }

    /**
     * returns the user's score
     * @return the user's final score once the activity is completed
     */
    public int getScore(){
        return scoreValue;
    }

    /**
     * Returns the user to the activities page. Updates user's score
     */
    @FXML
    public void backToActivities() {
        try {
            Parent root = FXMLLoader.load(
                    getClass().getResource("/activitySelection/activitySelection.fxml")
            );

            Stage stage = (Stage) backToActivitiesButton.getScene().getWindow();

            stage.setScene(new Scene(root));
            //save score
            updateScore();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    //setting score
    /**
     * Submits the student's score once, and shows a message if saving fails.
     */
    public void updateScore(){
        if (!scoreSubmitted) {

            try {

                ScoreService.submitScore("NumberRecognition", scoreValue);

                scoreSubmitted = true;

                System.out.println("Score submitted successfully!");

            } catch (IOException | InterruptedException ex) {

                ex.printStackTrace();

                if (ex instanceof InterruptedException) {
                    Thread.currentThread().interrupt();
                }

                answerMessage.setText(
                        "Your score could not be saved. Please try again."
                );
            }
        }
    }

}