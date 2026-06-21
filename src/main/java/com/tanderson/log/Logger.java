package com.tanderson.log;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;

public interface Logger {
    LogLevel displayLevel =  LogLevel.TRACE;

    private static void log(String message, LogLevel level) {
        if (level.compareTo(displayLevel) <= 0) {
            DateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS");
            Date date = new Date();
            String dateString = dateFormat.format(date);

            System.out.println(dateString + " [" + level.toString() + "] " + message);
        }
    }

    static void error(String message) {
        log(message, LogLevel.ERROR);
    }

    static void info(String message) {
        log(message, LogLevel.INFO);
    }

    static void warn(String message) {
        log(message, LogLevel.WARN);
    }

    static void debug(String message) {
        log(message, LogLevel.DEBUG);
    }

    static void trace(String message) {
        log(message, LogLevel.TRACE);
    }
}
