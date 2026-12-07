package com.group.educationalApp.games.numberEstimation;

import java.io.IOException;

import com.group.educationalApp.app.api.ScoreService;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.Pane;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Line;
import javafx.stage.Stage;

/**
 * Controller for the Number Estimation activity.
 * Displays a 0–100 number line and lets the student move a ball
 * to a target number using the left/right buttons, then checks
 * whether the ball lands on the correct number.
 */
public class estimationController {

    @FXML private Label targetLabel;
    @FXML private Pane numberLinePane;
    @FXML private Label resultLabel;
    @FXML private Button leftButton;
    @FXML private Button checkButton;
    @FXML private Button rightButton;

    private estimationGame game;
    private Circle ball;
    private boolean scoreSubmitted = false;

    private static final double LINE_START_X = 20;
    private static final double LINE_END_X = 480;
    private static final double LINE_Y = 75;

    @FXML
    public void initialize() {
        game = new estimationGame();
        scoreSubmitted = false;
        targetLabel.setText("Move the ball to: " + game.getTargetNumber());
        drawNumberLine();
    }

    private void drawNumberLine() {
        numberLinePane.getChildren().clear();
        Line baseLine = new Line(LINE_START_X, LINE_Y, LINE_END_X, LINE_Y);
        baseLine.setStrokeWidth(2);
        numberLinePane.getChildren().add(baseLine);

        for (int i = 0; i <= 100; i += 10) {
            double x = valueToX(i);
            Line tick = new Line(x, LINE_Y - 8, x, LINE_Y + 8);
            numberLinePane.getChildren().add(tick);

            Label tickLabel = new Label(String.valueOf(i));
            tickLabel.setLayoutX(x - 8);
            tickLabel.setLayoutY(LINE_Y + 12);
            tickLabel.setStyle("-fx-font-size: 10; -fx-text-fill: #62755B;");
            numberLinePane.getChildren().add(tickLabel);
        }

        ball = new Circle(8);
        ball.setStyle("-fx-fill: #369DCB;");
        ball.setCenterY(LINE_Y);
        updateBallPosition();
        numberLinePane.getChildren().add(ball);
    }

    private double valueToX(int value) {
        return LINE_START_X + (value / 100.0) * (LINE_END_X - LINE_START_X);
    }

    private void updateBallPosition() {
        ball.setCenterX(valueToX(game.getBallPosition()));
    }

    @FXML
    public void moveLeft() {
        game.moveBall(-1);
        updateBallPosition();
    }

    @FXML
    public void moveRight() {
        game.moveBall(1);
        updateBallPosition();
    }

    @FXML
    public void checkAnswer() {
        boolean correct = game.checkAnswer();
        if (correct) {
            resultLabel.setText("Correct! Great job!");
            resultLabel.setStyle("-fx-font-size: 18; -fx-font-weight: bold; -fx-text-fill: #58A91C;");
            submitScoreOnce();
        } else {
            resultLabel.setText("Not quite — try again!");
            resultLabel.setStyle("-fx-font-size: 18; -fx-font-weight: bold; -fx-text-fill: #CC3333;");
        }
    }

    private void submitScoreOnce() {
        if (!scoreSubmitted) {
            try {
                ScoreService.submitScore("Estimation", 10);
                scoreSubmitted = true;
            } catch (IOException | InterruptedException e) {
                e.printStackTrace();
                if (e instanceof InterruptedException) {
                    Thread.currentThread().interrupt();
                }
                resultLabel.setText("Correct! But your score could not be saved.");
            }
        }
    }

    @FXML
    public void backToActivities() {
        try {
            Parent root = FXMLLoader.load(getClass().getResource("/activitySelection/activitySelection.fxml"));
            Stage stage = (Stage) checkButton.getScene().getWindow();
            stage.setScene(new Scene(root));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}