package com.example.hooks;

import com.example.utils.ConfigReader;
import com.example.utils.DriverFactory;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Hooks class contains Cucumber hooks for test setup and teardown.
 * This class manages WebDriver lifecycle and handles screenshot capture on test failures.
 * Uses dependency injection to share WebDriver instance across step definitions.
 */
public final class Hooks {
    private final DriverFactory driverFactory;
    private final ConfigReader configReader;
    private WebDriver driver;

    /**
     * Constructor initializes Hooks with required dependencies.
     */
    public Hooks() {
        this.driverFactory = DriverFactory.getInstance();
        this.configReader = ConfigReader.getInstance();
    }

    /**
     * Before hook executed before each scenario.
     * Initializes WebDriver and navigates to base URL.
     *
     * @param scenario Cucumber scenario object
     */
    @Before
    public void setUp(final Scenario scenario) {
        System.out.println("=== Starting Scenario: " + scenario.getName() + " ===");
        
        try {
            // Initialize WebDriver
            driver = driverFactory.initializeDriver();
            System.out.println("WebDriver initialized successfully for browser: " + configReader.getBrowser());
            
            // Navigate to base URL for UI tests
            if (isUIScenario(scenario)) {
                driverFactory.navigateToBaseUrl();
                System.out.println("Navigated to base URL: " + configReader.getBaseUrl());
            }
            
        } catch (Exception e) {
            System.err.println("Failed to initialize WebDriver: " + e.getMessage());
            throw new RuntimeException("WebDriver initialization failed", e);
        }
    }

    /**
     * After hook executed after each scenario.
     * Captures screenshot on failure and quits WebDriver.
     *
     * @param scenario Cucumber scenario object
     */
    @After
    public void tearDown(final Scenario scenario) {
        try {
            // Capture screenshot if scenario failed
            if (scenario.isFailed() && isUIScenario(scenario)) {
                captureScreenshot(scenario);
            }
            
            // Print scenario result
            final String status = scenario.isFailed() ? "FAILED" : "PASSED";
            System.out.println("=== Scenario " + scenario.getName() + " " + status + " ===");
            
        } catch (Exception e) {
            System.err.println("Error in tearDown: " + e.getMessage());
        } finally {
            // Always quit WebDriver to prevent memory leaks
            if (driverFactory.isDriverInitialized()) {
                driverFactory.quitDriver();
                System.out.println("WebDriver quit successfully");
            }
        }
    }

    /**
     * Captures screenshot and attaches it to the Cucumber scenario.
     *
     * @param scenario Cucumber scenario object
     */
    private void captureScreenshot(final Scenario scenario) {
        try {
            if (driver != null && driver instanceof TakesScreenshot) {
                // Take screenshot as bytes
                final byte[] screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
                
                // Attach screenshot to Cucumber report
                scenario.attach(screenshot, "image/png", "Screenshot");
                
                // Save screenshot to file system
                saveScreenshotToFile(screenshot, scenario.getName());
                
                System.out.println("Screenshot captured for failed scenario: " + scenario.getName());
            }
        } catch (Exception e) {
            System.err.println("Failed to capture screenshot: " + e.getMessage());
        }
    }

    /**
     * Saves screenshot to file system.
     *
     * @param screenshot screenshot bytes
     * @param scenarioName scenario name for file naming
     */
    private void saveScreenshotToFile(final byte[] screenshot, final String scenarioName) {
        try {
            // Create screenshots directory if it doesn't exist
            final File screenshotsDir = new File("target/screenshots");
            if (!screenshotsDir.exists()) {
                screenshotsDir.mkdirs();
            }
            
            // Generate timestamp for unique filename
            final String timestamp = LocalDateTime.now().format(
                DateTimeFormatter.ofPattern("yyyy-MM-dd_HH-mm-ss")
            );
            
            // Clean scenario name for filename
            final String cleanScenarioName = scenarioName.replaceAll("[^a-zA-Z0-9]", "_");
            
            // Create screenshot file
            final String fileName = String.format("screenshot_%s_%s.png", cleanScenarioName, timestamp);
            final File screenshotFile = new File(screenshotsDir, fileName);
            
            // Write screenshot to file
            FileUtils.writeByteArrayToFile(screenshotFile, screenshot);
            
            System.out.println("Screenshot saved to: " + screenshotFile.getAbsolutePath());
            
        } catch (IOException e) {
            System.err.println("Failed to save screenshot to file: " + e.getMessage());
        }
    }

    /**
     * Determines if the scenario is a UI test based on tags.
     *
     * @param scenario Cucumber scenario object
     * @return true if scenario is UI test, false otherwise
     */
    private boolean isUIScenario(final Scenario scenario) {
        return scenario.getSourceTagNames().stream()
                .anyMatch(tag -> tag.contains("@UI") || tag.contains("@Web") || tag.contains("@Login"));
    }

    /**
     * Gets the current WebDriver instance.
     * This method can be used by step definitions to access the driver.
     *
     * @return WebDriver instance
     * @throws IllegalStateException if WebDriver is not initialized
     */
    public WebDriver getDriver() {
        if (driver == null) {
            throw new IllegalStateException("WebDriver is not initialized. " +
                "Make sure @Before hook has been executed.");
        }
        return driver;
    }

    /**
     * Logs test environment information.
     */
    @Before(order = 0)
    public void logTestEnvironment() {
        System.out.println("=== Test Environment Information ===");
        System.out.println("Browser: " + configReader.getBrowser());
        System.out.println("Base URL: " + configReader.getBaseUrl());
        System.out.println("Headless Mode: " + configReader.isHeadless());
        System.out.println("Implicit Wait: " + configReader.getImplicitWait() + " seconds");
        System.out.println("Explicit Wait: " + configReader.getExplicitWait() + " seconds");
        System.out.println("API Base URL: " + configReader.getApiBaseUrl());
        System.out.println("===================================");
    }

    /**
     * Cleanup hook executed after all scenarios.
     */
    @After(order = 0)
    public void globalCleanup() {
        // Perform any global cleanup if needed
        System.out.println("Global cleanup completed");
    }
}