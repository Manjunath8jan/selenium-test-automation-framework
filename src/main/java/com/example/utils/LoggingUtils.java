package com.example.utils;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Objects;

/**
 * LoggingUtils class provides centralized logging functionality for the test framework.
 * This utility class standardizes logging across the framework with different log levels.
 * Supports structured logging with timestamps and categorization.
 */
public final class LoggingUtils {
    private static final DateTimeFormatter TIMESTAMP_FORMAT = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss.SSS");
    private static final String LOG_FORMAT = "[%s] [%s] [%s] %s";
    
    public enum LogLevel {
        INFO, DEBUG, WARN, ERROR
    }

    /**
     * Private constructor to prevent instantiation.
     */
    private LoggingUtils() {
        // Utility class
    }

    /**
     * Logs an info message.
     *
     * @param category log category (e.g., "TEST", "API", "UI")
     * @param message log message
     */
    public static void info(final String category, final String message) {
        log(LogLevel.INFO, category, message);
    }

    /**
     * Logs a debug message.
     *
     * @param category log category
     * @param message log message
     */
    public static void debug(final String category, final String message) {
        log(LogLevel.DEBUG, category, message);
    }

    /**
     * Logs a warning message.
     *
     * @param category log category
     * @param message log message
     */
    public static void warn(final String category, final String message) {
        log(LogLevel.WARN, category, message);
    }

    /**
     * Logs an error message.
     *
     * @param category log category
     * @param message log message
     */
    public static void error(final String category, final String message) {
        log(LogLevel.ERROR, category, message);
    }

    /**
     * Logs an error message with exception.
     *
     * @param category log category
     * @param message log message
     * @param throwable exception to log
     */
    public static void error(final String category, final String message, final Throwable throwable) {
        log(LogLevel.ERROR, category, message + " - Exception: " + throwable.getMessage());
        throwable.printStackTrace();
    }

    /**
     * Core logging method.
     *
     * @param level log level
     * @param category log category
     * @param message log message
     */
    private static void log(final LogLevel level, final String category, final String message) {
        Objects.requireNonNull(level, "Log level cannot be null");
        Objects.requireNonNull(category, "Category cannot be null");
        Objects.requireNonNull(message, "Message cannot be null");

        final String timestamp = LocalDateTime.now().format(TIMESTAMP_FORMAT);
        final String logEntry = String.format(LOG_FORMAT, timestamp, level, category, message);
        
        // Print to console (can be extended to write to files)
        System.out.println(logEntry);
    }

    /**
     * Logs test step information.
     *
     * @param stepDescription description of the test step
     */
    public static void logTestStep(final String stepDescription) {
        info("TEST_STEP", stepDescription);
    }

    /**
     * Logs test result.
     *
     * @param testName name of the test
     * @param result test result (PASS/FAIL)
     */
    public static void logTestResult(final String testName, final String result) {
        info("TEST_RESULT", testName + " - " + result);
    }

    /**
     * Logs API request details.
     *
     * @param method HTTP method
     * @param endpoint API endpoint
     * @param statusCode response status code
     */
    public static void logApiRequest(final String method, final String endpoint, final int statusCode) {
        info("API", String.format("%s %s - Status: %d", method, endpoint, statusCode));
    }

    /**
     * Logs UI action.
     *
     * @param action UI action performed
     * @param element element description
     */
    public static void logUiAction(final String action, final String element) {
        info("UI", String.format("%s on %s", action, element));
    }

    /**
     * Logs configuration information.
     *
     * @param configKey configuration key
     * @param configValue configuration value
     */
    public static void logConfig(final String configKey, final String configValue) {
        info("CONFIG", String.format("%s = %s", configKey, configValue));
    }
}