package com.group.educationalApp.games.numberEstimation;

import java.io.IOException;

import com.group.educationalApp.app.api.ApiClient;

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
 * Displays a 0-100 number line and lets the student move a ball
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

    private ApiClient apiClient = new ApiClient();
    private Long classroomId;
    private String studentId;

    private static final double LINE_START_X = 20;
    private static final double LINE_END_X = 480;
    private static final double LINE_Y = 75;

    /**
     * Initializes the game state and draws the number line when the screen loads.
     */
    @FXML
    public void initialize() {
        game = new estimationGame();
        targetLabel.setText("Move the ball to: " + game.getTargetNumber());
        drawNumberLine();
    }

    /**
     * Receives the logged-in student's identifiers so this activity
     * can report score updates back to the backend.
     */
    public void setStudentSession(Long classroomId, String studentId) {
        this.classroomId = classroomId;
        this.studentId = studentId;
    }

    /**
     * Draws the base line, tick marks with labels every 10 units,
     * and the movable ball on the number line.
     */
    private void drawNumberLine() {
        numberLinePane.getChildren().clear();

        // Base line
        Line baseLine = new Line(LINE_START_X, LINE_Y, LINE_END_X, LINE_Y);
        baseLine.setStrokeWidth(2);
        numberLinePane.getChildren().add(baseLine);

        // Tick marks every 10, from 0 to 100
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

        // The ball
        ball = new Circle(8);
        ball.setStyle("-fx-fill: #369DCB;");
        ball.setCenterY(LINE_Y);
        updateBallPosition();
        numberLinePane.getChildren().add(ball);
    }

    /**
     * Converts a number value (0-100) into its corresponding x-coordinate on the number line.
     *
     * @param value the number to convert
     * @return the x-coordinate on the pane
     */
    private double valueToX(int value) {
        return LINE_START_X + (value / 100.0) * (LINE_END_X - LINE_START_X);
    }

    /**
     * Updates the ball's on-screen position to match the game's current ball position.
     */
    private void updateBallPosition() {
        ball.setCenterX(valueToX(game.getBallPosition()));
    }

    /**
     * Moves the ball one step to the left.
     */
    @FXML
    public void moveLeft() {
        game.moveBall(-1);
        updateBallPosition();
    }

    /**
     * Moves the ball one step to the right.
     */
    @FXML
    public void moveRight() {
        game.moveBall(1);
        updateBallPosition();
    }

    /**
     * Checks whether the ball is on the target number and updates the
     * result label to show whether the student was correct.
     */
    @FXML
    public void checkAnswer() {
        boolean correct = game.checkAnswer();
        if (correct) {
            resultLabel.setText("Correct! Great job!");
            resultLabel.setStyle("-fx-font-size: 18; -fx-font-weight: bold; -fx-text-fill: #58A91C;");
        try {
            apiClient.submitScore(classroomId, studentId, "Estimation", 10);
        } catch (IOException | InterruptedException e) {
            e.printStackTrace();
        }        
        } else 
            {
            resultLabel.setText("Not quite — try again!");
            resultLabel.setStyle("-fx-font-size: 18; -fx-font-weight: bold; -fx-text-fill: #CC3333;");
        }
    }

    /**
     * Returns to the activity selection screen.
     */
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