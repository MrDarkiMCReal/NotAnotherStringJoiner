package org.mrdarkimc.notanotherstringjoiner;

import java.lang.System.Logger;
import java.lang.System.Logger.Level;

public class NASJLog {
    private static final Logger LOGGER = System.getLogger("NASJLogger");

    public static void log(String text) {
        LOGGER.log(Level.INFO, text);
    }

    public static void log(Level level, String text) {
        LOGGER.log(level, text);
    }
}
