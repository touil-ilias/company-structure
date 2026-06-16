package com.company.ui;

import java.util.logging.Logger;

public class SafeRunner {

    private static final Logger logger = Logger.getLogger(SafeRunner.class.getName());

    private SafeRunner() {}

    public static void run(Runnable action, String errorMessage) {
        try {
            action.run();
        } catch (Exception e) {
            logger.severe("Eccezione intercettata da SafeRunner: " + e.getMessage());
            System.out.println(errorMessage);
        }
    }
}
