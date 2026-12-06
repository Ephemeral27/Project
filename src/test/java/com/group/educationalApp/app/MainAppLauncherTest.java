
package com.group.educationalApp.app;

import javafx.stage.Stage;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MainAppLauncherTest {

    @BeforeAll
    static void initializeJavaFX() {
        MainAppJavaFXTestUtils.initializeJavaFX();
    }

    @Test
    void applicationShouldLoadMainScreen() throws Exception {

        MainAppJavaFXTestUtils.runOnFXThread(() -> {

            MainAppLauncher launcher =
                    new MainAppLauncher();

            Stage stage = new Stage();

            try {
                launcher.start(stage);

                // Check that the scene exists
                assertNotNull(stage.getScene());

                // Check that the FXML root loaded
                assertNotNull(stage.getScene().getRoot());

            } catch (Exception e) {
                fail("Main application failed to load: "
                        + e.getMessage());
            } finally {
                stage.close();
            }
        });
    }

    @Test
    void applicationShouldHaveCorrectWindowTitle()
            throws Exception {

        MainAppJavaFXTestUtils.runOnFXThread(() -> {

            MainAppLauncher launcher =
                    new MainAppLauncher();

            Stage stage = new Stage();

            try {
                launcher.start(stage);

                assertEquals(
                        "Main App - Testing",
                        stage.getTitle()
                );

            } catch (Exception e) {
                fail("Could not verify application title");
            } finally {
                stage.close();
            }
        });
    }

    @Test
    void applicationShouldHaveCorrectDimensions()
            throws Exception {

        MainAppJavaFXTestUtils.runOnFXThread(() -> {

            MainAppLauncher launcher =
                    new MainAppLauncher();

            Stage stage = new Stage();

            try {
                launcher.start(stage);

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

            } catch (Exception e) {
                fail("Could not verify application dimensions");
            } finally {
                stage.close();
            }
        });
    }
}
