package com.group.educationalApp.games.numberRecognition;

import javafx.application.Platform;
import java.util.concurrent.FutureTask;

public class JavaFXTestUtils {

    private static boolean started = false;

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
