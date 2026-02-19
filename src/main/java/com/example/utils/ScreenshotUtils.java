package com.example.utils;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Objects;

/**
 * ScreenshotUtils class provides utility methods for capturing and managing screenshots.
 * This utility class supports taking screenshots on test failures and organizing them properly.
 * Integrates with the framework's configuration for screenshot paths and settings.
 */
public final class ScreenshotUtils {
    private final ConfigReader configReader;
    private final String screenshotPath;
    private static final DateTimeFormatter DATE_FORMAT = DateTimeFormatter.ofPattern("yyyy-MM-dd_HH-mm-ss");

    /**
     * Constructor initializes ScreenshotUtils with configuration settings.
     */
    public ScreenshotUtils() {
        this.configReader = ConfigReader.getInstance();
        this.screenshotPath = configReader.getScreenshotPath();
        createScreenshotDirectory();
    }

    /**
     * Creates screenshot directory if it doesn't exist.
     */
    private void createScreenshotDirectory() {
        final File directory = new File(screenshotPath);
        if (!directory.exists()) {
            directory.mkdirs();
        }
    }

    /**
     * Takes a screenshot and saves it with a timestamp.
     *
     * @param driver WebDriver instance
     * @param testName name of the test for screenshot naming
     * @return path to the saved screenshot
     */
    public String takeScreenshot(final WebDriver driver, final String testName) {
        Objects.requireNonNull(driver, "WebDriver instance cannot be null");
        Objects.requireNonNull(testName, "Test name cannot be null");

        try {
            final TakesScreenshot takesScreenshot = (TakesScreenshot) driver;
            final File sourceFile = takesScreenshot.getScreenshotAs(OutputType.FILE);
            
            final String timestamp = LocalDateTime.now().format(DATE_FORMAT);
            final String fileName = testName.replaceAll("[^a-zA-Z0-9]", "_") + "_" + timestamp + ".png";
            final File destinationFile = new File(screenshotPath, fileName);
            
            FileUtils.copyFile(sourceFile, destinationFile);
            
            System.out.println("Screenshot captured: " + destinationFile.getAbsolutePath());
            return destinationFile.getAbsolutePath();
            
        } catch (IOException e) {
            System.err.println("Failed to capture screenshot: " + e.getMessage());
            throw new RuntimeException("Screenshot capture failed", e);
        }
    }

    /**
     * Takes a screenshot on test failure.
     *
     * @param driver WebDriver instance
     * @param testName name of the failed test
     * @return path to the saved screenshot
     */
    public String takeFailureScreenshot(final WebDriver driver, final String testName) {
        return takeScreenshot(driver, "FAILED_" + testName);
    }

    /**
     * Takes a screenshot if configured to do so on failure.
     *
     * @param driver WebDriver instance
     * @param testName name of the test
     * @return path to screenshot if taken, null otherwise
     */
    public String takeScreenshotIfEnabled(final WebDriver driver, final String testName) {
        if (configReader.isScreenshotOnFailure()) {
            return takeFailureScreenshot(driver, testName);
        }
        return null;
    }

    /**
     * Gets the screenshot directory path.
     *
     * @return screenshot directory path
     */
    public String getScreenshotPath() {
        return screenshotPath;
    }

    /**
     * Cleans up old screenshots (older than specified days).
     *
     * @param daysToKeep number of days to keep screenshots
     */
    public void cleanupOldScreenshots(final int daysToKeep) {
        final File directory = new File(screenshotPath);
        if (!directory.exists()) {
            return;
        }

        final long cutoffTime = System.currentTimeMillis() - (daysToKeep * 24L * 60L * 60L * 1000L);
        final File[] files = directory.listFiles((dir, name) -> name.toLowerCase().endsWith(".png"));

        if (files != null) {
            for (File file : files) {
                if (file.lastModified() < cutoffTime) {
                    if (file.delete()) {
                        System.out.println("Deleted old screenshot: " + file.getName());
                    }
                }
            }
        }
    }
}