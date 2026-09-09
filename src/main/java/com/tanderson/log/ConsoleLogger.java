package com.tanderson.log;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;

public class ConsoleLogger {
    private static LogLevel displayLevel = LogLevel.DEBUG;

    private static void log(String message, LogLevel level) {
        if (level.compareTo(displayLevel) <= 0) {
            DateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS");
            Date date = new Date();
            String dateString = dateFormat.format(date);

            System.out.println(dateString + " [" + level.toString() + "] " + message);
        }
    }

    public static void error(String message) {
        log(message, LogLevel.ERROR);
    }

    public static void info(String message) {
        log(message, LogLevel.INFO);
    }

    public static void warn(String message) {
        log(message, LogLevel.WARN);
    }

    public static void debug(String message) {
        log(message, LogLevel.DEBUG);
    }

    public static void trace(String message) {
        log(message, LogLevel.TRACE);
    }

    public static void changeLogLevel(LogLevel level) {
        displayLevel = level;
    }

    public static LogLevel getLogLevel() {
        return displayLevel;
    }
}
