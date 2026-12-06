
package com.group.educationalApp.games.numberRecognition;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;
import javafx.scene.control.TextField;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class DiceControllerTest {

    private DiceController controller;

    private TextField studentAnswer;
    private Label score;
    private Label tries;
    private Label answerMessage;
    private ProgressBar progressBar;

    @BeforeAll
    static void setupJavaFX() {
        JavaFXTestUtils.initializeJavaFX();
    }

    private void setupController() throws Exception {

        JavaFXTestUtils.runOnFXThread(() -> {
            try {
                FXMLLoader loader = new FXMLLoader(
                        getClass().getResource(
                                "/numberRecognition/dice.fxml"
                        )
                );

                Parent root = loader.load();

                controller = loader.getController();

                studentAnswer = (TextField) root.lookup(
                        "#studentAnswer"
                );

                score = (Label) root.lookup("#score");
                tries = (Label) root.lookup("#tries");

                answerMessage = (Label) root.lookup(
                        "#answerMessage"
                );

                progressBar = (ProgressBar) root.lookup(
                        "#progressBar"
                );

                controller.setDifficulty(Difficulty.EASY);

            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        });
    }

    @Test
    void initializeShouldResetGameValues() throws Exception {

        setupController();

        JavaFXTestUtils.runOnFXThread(() -> {

            assertEquals(0, controller.getScore());
            assertEquals(5, controller.triesValue);

            assertEquals("Score: 0", score.getText());
            assertEquals("Tries left: 5", tries.getText());

            assertEquals(0.0, progressBar.getProgress(), 0.001);
        });
    }

    @Test
    void setDifficultyShouldSetCorrectLimit() throws Exception {

        setupController();

        JavaFXTestUtils.runOnFXThread(() -> {

            controller.setDifficulty(Difficulty.EASY);
            assertEquals(3, controller.limit);

            controller.setDifficulty(Difficulty.MEDIUM);
            assertEquals(6, controller.limit);

            controller.setDifficulty(Difficulty.HARD);
            assertEquals(9, controller.limit);
        });
    }

    @Test
    void setTriesShouldUpdateValueAndLabel() throws Exception {

        setupController();

        JavaFXTestUtils.runOnFXThread(() -> {

            controller.setTries(3);

            assertEquals(3, controller.triesValue);
            assertEquals("Tries left: 3", tries.getText());
        });
    }

    @Test
    void decreaseTriesShouldSubtractOne() throws Exception {

        setupController();

        JavaFXTestUtils.runOnFXThread(() -> {

            controller.setTries(5);
            controller.decreaseTries();

            assertEquals(4, controller.triesValue);
            assertEquals("Tries left: 4", tries.getText());
        });
    }

    @Test
    void triesShouldNeverBecomeNegative() throws Exception {

        setupController();

        JavaFXTestUtils.runOnFXThread(() -> {

            controller.setTries(0);

            controller.decreaseTries();

            assertEquals(0, controller.triesValue);
        });
    }

    @Test
    void correctAnswerShouldIncreaseScore() throws Exception {

        setupController();

        JavaFXTestUtils.runOnFXThread(() -> {

            controller.setDifficulty(Difficulty.EASY);

            controller.correctAnswer = 10;

            studentAnswer.setText("10");

            controller.checkAnswer(null);

            assertEquals(1, controller.getScore());
            assertEquals(5, controller.triesValue);

            assertTrue(
                    answerMessage.getText().contains("correct")
            );
        });
    }

    @Test
    void incorrectAnswerShouldDecreaseTries() throws Exception {

        setupController();

        JavaFXTestUtils.runOnFXThread(() -> {

            controller.correctAnswer = 10;

            studentAnswer.setText("5");

            controller.checkAnswer(null);

            assertEquals(0, controller.getScore());
            assertEquals(4, controller.triesValue);

            assertTrue(
                    answerMessage.getText().contains("isn't quite right")
            );
        });
    }

    @Test
    void invalidAnswerShouldNotDecreaseTries() throws Exception {

        setupController();

        JavaFXTestUtils.runOnFXThread(() -> {

            studentAnswer.setText("hello");

            controller.checkAnswer(null);

            assertEquals(0, controller.getScore());
            assertEquals(5, controller.triesValue);

            assertTrue(
                    answerMessage.getText().contains("valid number")
            );
        });
    }

    @Test
    void noTriesLeftShouldDisplayFinalScore() throws Exception {

        setupController();

        JavaFXTestUtils.runOnFXThread(() -> {

            controller.noTriesLeft();

            assertEquals(
                    "Congrats, your score is 0/5!",
                    answerMessage.getText()
            );
        });
    }

    @Test
    void correctAnswerShouldIncreaseProgress() throws Exception {

        setupController();

        JavaFXTestUtils.runOnFXThread(() -> {

            controller.correctAnswer = 10;

            studentAnswer.setText("10");

            controller.checkAnswer(null);

            assertEquals(
                    0.2,
                    progressBar.getProgress(),
                    0.001
            );
        });
    }
}
