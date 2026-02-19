package com.example.utils;

import java.io.IOException;
import java.io.InputStream;
import java.util.Objects;
import java.util.Properties;

/**
 * ConfigReader utility class for reading configuration properties from config.properties file.
 * This class implements singleton pattern to ensure only one instance exists throughout the application.
 * All configuration values are read from external properties file to achieve zero hardcoding.
 */
public final class ConfigReader {
    private static final String CONFIG_FILE_PATH = "config.properties";
    private static ConfigReader instance;
    private final Properties properties;

    /**
     * Private constructor to prevent direct instantiation.
     * Loads properties from the configuration file during initialization.
     */
    private ConfigReader() {
        properties = new Properties();
        loadProperties();
    }

    /**
     * Returns the singleton instance of ConfigReader.
     * Thread-safe implementation using double-checked locking pattern.
     *
     * @return ConfigReader instance
     */
    public static ConfigReader getInstance() {
        if (instance == null) {
            synchronized (ConfigReader.class) {
                if (instance == null) {
                    instance = new ConfigReader();
                }
            }
        }
        return instance;
    }

    /**
     * Loads properties from the configuration file.
     * Uses class loader to read the file from resources directory.
     *
     * @throws RuntimeException if configuration file cannot be loaded
     */
    private void loadProperties() {
        try (InputStream inputStream = getClass().getClassLoader().getResourceAsStream(CONFIG_FILE_PATH)) {
            if (inputStream == null) {
                throw new RuntimeException("Configuration file not found: " + CONFIG_FILE_PATH);
            }
            properties.load(inputStream);
        } catch (IOException e) {
            throw new RuntimeException("Failed to load configuration file: " + CONFIG_FILE_PATH, e);
        }
    }

    /**
     * Retrieves a property value by key.
     *
     * @param key the property key
     * @return the property value
     * @throws IllegalArgumentException if key is null or property is not found
     */
    public String getProperty(final String key) {
        Objects.requireNonNull(key, "Property key cannot be null");
        
        final String value = properties.getProperty(key);
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException("Property not found or empty: " + key);
        }
        return value.trim();
    }

    /**
     * Retrieves a property value by key with a default value.
     *
     * @param key the property key
     * @param defaultValue the default value if property is not found
     * @return the property value or default value
     */
    public String getProperty(final String key, final String defaultValue) {
        Objects.requireNonNull(key, "Property key cannot be null");
        
        final String value = properties.getProperty(key, defaultValue);
        return value != null ? value.trim() : defaultValue;
    }

    /**
     * Retrieves a property value as integer.
     *
     * @param key the property key
     * @return the property value as integer
     * @throws NumberFormatException if property value is not a valid integer
     */
    public int getIntProperty(final String key) {
        final String value = getProperty(key);
        try {
            return Integer.parseInt(value);
        } catch (NumberFormatException e) {
            throw new NumberFormatException("Property value is not a valid integer: " + key + " = " + value);
        }
    }

    /**
     * Retrieves a property value as boolean.
     *
     * @param key the property key
     * @return the property value as boolean
     */
    public boolean getBooleanProperty(final String key) {
        final String value = getProperty(key);
        return Boolean.parseBoolean(value);
    }

    /**
     * Gets the browser type from configuration.
     *
     * @return browser type (chrome, firefox, edge, etc.)
     */
    public String getBrowser() {
        return getProperty("browser");
    }

    /**
     * Gets the base URL from configuration.
     *
     * @return base URL for the application under test
     */
    public String getBaseUrl() {
        return getProperty("baseUrl");
    }

    /**
     * Gets the implicit wait timeout from configuration.
     *
     * @return implicit wait timeout in seconds
     */
    public int getImplicitWait() {
        return getIntProperty("implicitWait");
    }

    /**
     * Gets the explicit wait timeout from configuration.
     *
     * @return explicit wait timeout in seconds
     */
    public int getExplicitWait() {
        return getIntProperty("explicitWait");
    }

    /**
     * Gets the page load timeout from configuration.
     *
     * @return page load timeout in seconds
     */
    public int getPageLoadTimeout() {
        return getIntProperty("pageLoadTimeout");
    }

    /**
     * Gets whether to run tests in headless mode.
     *
     * @return true if headless mode is enabled, false otherwise
     */
    public boolean isHeadless() {
        return getBooleanProperty("headless");
    }

    /**
     * Gets the API base URL from configuration.
     *
     * @return API base URL
     */
    public String getApiBaseUrl() {
        return getProperty("apiBaseUrl");
    }

    /**
     * Gets the API timeout from configuration.
     *
     * @return API timeout in seconds
     */
    public int getApiTimeout() {
        return getIntProperty("api.timeout");
    }

    /**
     * Gets the test data file name from configuration.
     *
     * @return test data file name
     */
    public String getTestDataFile() {
        return getProperty("testDataFile");
    }

    /**
     * Gets the screenshot path from configuration.
     *
     * @return screenshot path
     */
    public String getScreenshotPath() {
        return getProperty("screenshotPath");
    }

    /**
     * Gets whether to take screenshot on failure.
     *
     * @return true if screenshot on failure is enabled, false otherwise
     */
    public boolean isScreenshotOnFailure() {
        return getBooleanProperty("screenshot.onFailure");
    }

    /**
     * Gets the environment from configuration.
     *
     * @return environment (QA, PROD, etc.)
     */
    public String getEnvironment() {
        return getProperty("environment");
    }

    /**
     * Gets the thread count for parallel execution.
     *
     * @return thread count
     */
    public int getThreadCount() {
        return getIntProperty("thread.count");
    }
}