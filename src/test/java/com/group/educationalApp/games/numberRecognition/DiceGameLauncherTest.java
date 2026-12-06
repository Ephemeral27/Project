
package com.group.educationalApp.games.numberRecognition;

import javafx.stage.Stage;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class DiceGameLauncherTest {

    @Test
    void startShouldLoadDifficultyScreen() throws Exception {

        JavaFXTestUtils.runOnFXThread(() -> {

            try {
                DiceGameLauncher launcher =
                        new DiceGameLauncher();

                Stage stage = new Stage();

                launcher.start(stage);

                assertNotNull(stage.getScene());
                assertNotNull(stage.getScene().getRoot());

                assertEquals(
                        600,
                        stage.getScene().getWidth(),
                        1
                );

                assertEquals(
                        600,
                        stage.getScene().getHeight(),
                        1
                );

                stage.close();

            } catch (Exception e) {
                fail("Application failed to start: " + e.getMessage());
            }
        });
    }
}