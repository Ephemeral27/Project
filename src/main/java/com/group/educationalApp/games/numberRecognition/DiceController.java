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
public class DiceController {
    int limit;
    int correctAnswer;
    int scoreValue;
    int triesValue;
    double progress;
    @FXML
    private Label score;
    @FXML
    private Label tries;
    @FXML
    private ProgressBar progressBar;
    @FXML
    private Label answerMessage;
    @FXML
    private TextField studentAnswer;

    @FXML
    private Button check;

    @FXML
    private ImageView diceImage1;

    @FXML
    private ImageView diceImage2;

    @FXML
    private ImageView diceImage3;

    @FXML
    private ImageView diceImage4;

    //set limit based on difficulty
    public void setDifficulty(Difficulty difficulty){
        limit = difficulty.getMaxValue();
    }
    //go back to difficulty page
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
    }

    public void rollDice(){
        //call setscore and settries
        setTries();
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
    private Image loadDiceImage(int diceValue) {
        String path = "/numberRecognition/"+diceValue+".png";
        Image newDice = new Image(Objects.requireNonNull(getClass().getResourceAsStream(path)));
        return newDice;
    }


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
            //DiceGameLauncher.tries --;
            //have a method that lowers tries and another that handles when the user runs out of tires
            decreaseTries();
        }
        //return messages
        //update score
        //subtract chances
    }

    public void setTries(){
        triesValue = 3;
        tries.setText("Tries left: "+triesValue);
    }
    public void setTries(int value){
        triesValue = value;
        tries.setText("Tries left: "+triesValue);
    }
    public void decreaseTries(){
        setTries(--triesValue);
        if (triesValue == 0){
            noTriesLeft();
        }
    }
    public void noTriesLeft(){
        //maybe make it change scenes instead first with a load screen??
        answerMessage.setText("You weren't able to recognise this number, let's try another!");
        resetScore();
        rollDice();
    }
    //add score using progress bar (watch vid)
    private void resetScore(){
        scoreValue = 0;
        progress = 0;
        progressBar.setProgress(progress);
    }
    private void increaseScore(){
        scoreValue ++;
        progress += 0.2;
        progressBar.setProgress(progress);
    }
    public int getScore(){
        return scoreValue;
    }
}
