package com.example.utils;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.safari.SafariDriver;

import java.time.Duration;
import java.util.Objects;

/**
 * DriverFactory class implements singleton pattern with ThreadLocal WebDriver management.
 * This ensures thread-safe WebDriver instances for parallel test execution.
 * The factory is responsible for creating, initializing, and managing WebDriver lifecycle.
 */
public final class DriverFactory {
    private static DriverFactory instance;
    private final ThreadLocal<WebDriver> driverThreadLocal = new ThreadLocal<>();
    private final ConfigReader configReader;

    /**
     * Private constructor to prevent direct instantiation.
     * Initializes ConfigReader instance for reading browser configuration.
     */
    private DriverFactory() {
        this.configReader = ConfigReader.getInstance();
    }

    /**
     * Returns the singleton instance of DriverFactory.
     * Thread-safe implementation using double-checked locking pattern.
     *
     * @return DriverFactory instance
     */
    public static DriverFactory getInstance() {
        if (instance == null) {
            synchronized (DriverFactory.class) {
                if (instance == null) {
                    instance = new DriverFactory();
                }
            }
        }
        return instance;
    }

    /**
     * Initializes WebDriver based on browser configuration.
     * Sets up implicit wait, page load timeout, and window maximization.
     *
     * @return WebDriver instance
     * @throws IllegalArgumentException if unsupported browser is specified
     */
    public WebDriver initializeDriver() {
        final String browser = configReader.getBrowser().toLowerCase();
        WebDriver driver;

        switch (browser) {
            case "chrome":
                driver = createChromeDriver();
                break;
            case "firefox":
                driver = createFirefoxDriver();
                break;
            case "edge":
                driver = createEdgeDriver();
                break;
            case "safari":
                driver = createSafariDriver();
                break;
            default:
                throw new IllegalArgumentException("Unsupported browser: " + browser + 
                    ". Supported browsers: chrome, firefox, edge, safari");
        }

        configureDriver(driver);
        driverThreadLocal.set(driver);
        return driver;
    }

    /**
     * Creates and configures Chrome WebDriver.
     *
     * @return configured ChromeDriver instance
     */
    private WebDriver createChromeDriver() {
        WebDriverManager.chromedriver().setup();
        final ChromeOptions options = new ChromeOptions();
        
        // Add common Chrome options
        options.addArguments("--disable-dev-shm-usage");
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-gpu");
        options.addArguments("--disable-extensions");
        options.addArguments("--remote-allow-origins=*");
        
        if (configReader.isHeadless()) {
            options.addArguments("--headless");
        }
        
        return new ChromeDriver(options);
    }

    /**
     * Creates and configures Firefox WebDriver.
     *
     * @return configured FirefoxDriver instance
     */
    private WebDriver createFirefoxDriver() {
        WebDriverManager.firefoxdriver().setup();
        final FirefoxOptions options = new FirefoxOptions();
        
        if (configReader.isHeadless()) {
            options.addArguments("--headless");
        }
        
        return new FirefoxDriver(options);
    }

    /**
     * Creates and configures Edge WebDriver.
     *
     * @return configured EdgeDriver instance
     */
    private WebDriver createEdgeDriver() {
        WebDriverManager.edgedriver().setup();
        final EdgeOptions options = new EdgeOptions();
        
        if (configReader.isHeadless()) {
            options.addArguments("--headless");
        }
        
        return new EdgeDriver(options);
    }

    /**
     * Creates Safari WebDriver.
     * Note: Safari doesn't support headless mode.
     *
     * @return SafariDriver instance
     */
    private WebDriver createSafariDriver() {
        return new SafariDriver();
    }

    /**
     * Configures WebDriver with timeouts and window settings.
     *
     * @param driver WebDriver instance to configure
     */
    private void configureDriver(final WebDriver driver) {
        Objects.requireNonNull(driver, "WebDriver instance cannot be null");
        
        // Set timeouts
        driver.manage().timeouts().implicitlyWait(
            Duration.ofSeconds(configReader.getImplicitWait())
        );
        driver.manage().timeouts().pageLoadTimeout(
            Duration.ofSeconds(configReader.getPageLoadTimeout())
        );
        
        // Maximize window if not in headless mode
        if (!configReader.isHeadless()) {
            driver.manage().window().maximize();
        }
    }

    /**
     * Gets the WebDriver instance for the current thread.
     *
     * @return WebDriver instance for current thread
     * @throws IllegalStateException if no WebDriver instance is initialized for current thread
     */
    public WebDriver getDriver() {
        final WebDriver driver = driverThreadLocal.get();
        if (driver == null) {
            throw new IllegalStateException("No WebDriver instance found for current thread. " +
                "Please initialize driver first using initializeDriver() method.");
        }
        return driver;
    }

    /**
     * Quits the WebDriver instance for the current thread and removes it from ThreadLocal.
     * This method should be called in test cleanup to prevent memory leaks.
     */
    public void quitDriver() {
        final WebDriver driver = driverThreadLocal.get();
        if (driver != null) {
            try {
                driver.quit();
            } catch (Exception e) {
                // Log the exception but don't throw it to avoid masking test failures
                System.err.println("Error while quitting WebDriver: " + e.getMessage());
            } finally {
                driverThreadLocal.remove();
            }
        }
    }

    /**
     * Checks if WebDriver is initialized for the current thread.
     *
     * @return true if WebDriver is initialized, false otherwise
     */
    public boolean isDriverInitialized() {
        return driverThreadLocal.get() != null;
    }

    /**
     * Navigates to the base URL configured in properties file.
     */
    public void navigateToBaseUrl() {
        final WebDriver driver = getDriver();
        final String baseUrl = configReader.getBaseUrl();
        driver.get(baseUrl);
    }
}