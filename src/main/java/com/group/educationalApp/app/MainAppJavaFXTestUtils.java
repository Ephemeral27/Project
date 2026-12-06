
package com.group.educationalApp.app;

import javafx.application.Platform;

import java.util.concurrent.FutureTask;

public class MainAppJavaFXTestUtils {

    private static boolean started = false;

    public static synchronized void initializeJavaFX() {

        if (!started) {
            try {
                Platform.startup(() -> {});
            } catch (IllegalStateException e) {
                // JavaFX has already started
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
