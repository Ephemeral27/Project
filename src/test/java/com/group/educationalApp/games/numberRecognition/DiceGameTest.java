package com.group.educationalApp.games.numberRecognition;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class DiceGameTest {

    @Test
    void constructorShouldLoadGameView() throws Exception {

        JavaFXTestUtils.runOnFXThread(() -> {

            try {
                DiceGame game = new DiceGame(Difficulty.EASY);

                assertNotNull(game.getView());

            } catch (Exception e) {
                fail("Dice game failed to load: " + e.getMessage());
            }
        });
    }

    @Test
    void gameShouldLoadWithDifferentDifficulties() throws Exception {

        JavaFXTestUtils.runOnFXThread(() -> {

            try {
                DiceGame easyGame = new DiceGame(Difficulty.EASY);
                DiceGame mediumGame = new DiceGame(Difficulty.MEDIUM);
                DiceGame hardGame = new DiceGame(Difficulty.HARD);

                assertNotNull(easyGame.getView());
                assertNotNull(mediumGame.getView());
                assertNotNull(hardGame.getView());

            } catch (Exception e) {
                fail("Failed to load game with selected difficulty");
            }
        });
    }
}