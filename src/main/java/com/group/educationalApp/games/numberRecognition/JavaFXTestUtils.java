package com.group.educationalApp.games.numberRecognition;

import javafx.application.Platform;
import java.util.concurrent.FutureTask;

/**
 * Test helper that starts the JavaFX toolkit once and runs code on the
 * JavaFX application thread.
 */
public class JavaFXTestUtils {

    /** Tracks whether the JavaFX toolkit has already been started. */
    private static boolean started = false;

    /**
     * Starts the JavaFX toolkit if it has not been started yet.
     */
    public static synchronized void initializeJavaFX() {
        if (!started) {
            try {
                Platform.startup(() -> {});
            } catch (IllegalStateException e) {
                // JavaFX was already initialized
            }

            Platform.setImplicitExit(false);
            started = true;
        }
    }

    /**
     * Runs the given action on the JavaFX application thread and waits for it to finish.
     *
     * @param action the code to run
     * @throws Exception if the action fails or the wait is interrupted
     */
    public static void runOnFXThread(Runnable action)
            throws Exception {

        initializeJavaFX();

        if (Platform.isFxApplicationThread()) {
            action.run();
            return;
        }

        FutureTask<Void> task = new FutureTask<>(() -> {
            action.run();
            return null;
        });

        Platform.runLater(task);
        task.get();
    }
}