
package com.group.educationalApp.games.numberRecognition;

import javafx.event.ActionEvent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class DifficultyControllerTest {

    private void testDifficultySelection(
            DifficultyController controller,
            Difficulty difficulty) throws Exception {

        JavaFXTestUtils.runOnFXThread(() -> {

            try {
                Stage stage = new Stage();

                Button button = new Button("Select");

                stage.setScene(
                        new Scene(new StackPane(button), 600, 600)
                );

                ActionEvent event = new ActionEvent(
                        button,
                        button
                );

                switch (difficulty) {

                    case EASY ->
                            controller.selectEasy(event);

                    case MEDIUM ->
                            controller.selectMedium(event);

                    case HARD ->
                            controller.selectHard(event);
                }

                assertNotNull(stage.getScene());
                assertNotNull(stage.getScene().getRoot());

                // The original button should no longer
                // be the root of the current scene.
                assertNotSame(
                        button.getParent(),
                        stage.getScene().getRoot()
                );

                stage.close();

            } catch (Exception e) {
                fail("Failed to select difficulty: " + e.getMessage());
            }
        });
    }

    @Test
    void selectingEasyShouldLoadGame() throws Exception {

        testDifficultySelection(
                new DifficultyController(),
                Difficulty.EASY
        );
    }

    @Test
    void selectingMediumShouldLoadGame() throws Exception {

        testDifficultySelection(
                new DifficultyController(),
                Difficulty.MEDIUM
        );
    }

    @Test
    void selectingHardShouldLoadGame() throws Exception {

        testDifficultySelection(
                new DifficultyController(),
                Difficulty.HARD
        );
    }
}
