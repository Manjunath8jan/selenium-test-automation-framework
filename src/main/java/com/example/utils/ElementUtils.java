package com.example.utils;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;
import java.util.Objects;

/**
 * ElementUtils class provides reusable Selenium wrapper methods for common web element interactions.
 * This utility class implements explicit waits and safe element operations to improve test stability.
 * All methods include proper error handling and null checks for robust test execution.
 */
public final class ElementUtils {
    private final WebDriver driver;
    private final WebDriverWait wait;
    private final ConfigReader configReader;

    /**
     * Constructor initializes ElementUtils with WebDriver instance.
     *
     * @param driver WebDriver instance
     * @throws IllegalArgumentException if driver is null
     */
    public ElementUtils(final WebDriver driver) {
        this.driver = Objects.requireNonNull(driver, "WebDriver instance cannot be null");
        this.configReader = ConfigReader.getInstance();
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(configReader.getExplicitWait()));
    }

    /**
     * Waits for element to be visible and returns the element.
     *
     * @param locator element locator
     * @return visible WebElement
     * @throws TimeoutException if element is not visible within timeout
     */
    public WebElement waitForElementVisible(final By locator) {
        Objects.requireNonNull(locator, "Element locator cannot be null");
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    /**
     * Waits for element to be clickable and returns the element.
     *
     * @param locator element locator
     * @return clickable WebElement
     * @throws TimeoutException if element is not clickable within timeout
     */
    public WebElement waitForElementClickable(final By locator) {
        Objects.requireNonNull(locator, "Element locator cannot be null");
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    /**
     * Waits for element to be present in DOM and returns the element.
     *
     * @param locator element locator
     * @return present WebElement
     * @throws TimeoutException if element is not present within timeout
     */
    public WebElement waitForElementPresent(final By locator) {
        Objects.requireNonNull(locator, "Element locator cannot be null");
        return wait.until(ExpectedConditions.presenceOfElementLocated(locator));
    }

    /**
     * Waits for all elements to be visible and returns the list.
     *
     * @param locator elements locator
     * @return list of visible WebElements
     * @throws TimeoutException if elements are not visible within timeout
     */
    public List<WebElement> waitForElementsVisible(final By locator) {
        Objects.requireNonNull(locator, "Element locator cannot be null");
        return wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(locator));
    }

    /**
     * Safely clicks on an element after waiting for it to be clickable.
     *
     * @param locator element locator
     * @throws TimeoutException if element is not clickable within timeout
     */
    public void clickWhenReady(final By locator) {
        final WebElement element = waitForElementClickable(locator);
        element.click();
    }

    /**
     * Safely clicks on a WebElement after waiting for it to be clickable.
     *
     * @param element WebElement to click
     * @throws TimeoutException if element is not clickable within timeout
     */
    public void clickWhenReady(final WebElement element) {
        Objects.requireNonNull(element, "WebElement cannot be null");
        wait.until(ExpectedConditions.elementToBeClickable(element));
        element.click();
    }

    /**
     * Clicks element using JavaScript executor.
     * Useful when normal click doesn't work due to overlapping elements.
     *
     * @param locator element locator
     */
    public void clickUsingJavaScript(final By locator) {
        final WebElement element = waitForElementPresent(locator);
        final JavascriptExecutor jsExecutor = (JavascriptExecutor) driver;
        jsExecutor.executeScript("arguments[0].click();", element);
    }

    /**
     * Safely enters text in an input field after clearing existing content.
     *
     * @param locator element locator
     * @param text text to enter
     * @throws TimeoutException if element is not visible within timeout
     */
    public void enterText(final By locator, final String text) {
        Objects.requireNonNull(text, "Text to enter cannot be null");
        final WebElement element = waitForElementVisible(locator);
        element.clear();
        element.sendKeys(text);
    }

    /**
     * Safely enters text in a WebElement after clearing existing content.
     *
     * @param element WebElement to enter text
     * @param text text to enter
     */
    public void enterText(final WebElement element, final String text) {
        Objects.requireNonNull(element, "WebElement cannot be null");
        Objects.requireNonNull(text, "Text to enter cannot be null");
        wait.until(ExpectedConditions.visibilityOf(element));
        element.clear();
        element.sendKeys(text);
    }

    /**
     * Gets text from an element after waiting for it to be visible.
     *
     * @param locator element locator
     * @return element text
     * @throws TimeoutException if element is not visible within timeout
     */
    public String getText(final By locator) {
        final WebElement element = waitForElementVisible(locator);
        return element.getText().trim();
    }

    /**
     * Gets attribute value from an element after waiting for it to be present.
     *
     * @param locator element locator
     * @param attributeName attribute name
     * @return attribute value
     * @throws TimeoutException if element is not present within timeout
     */
    public String getAttribute(final By locator, final String attributeName) {
        Objects.requireNonNull(attributeName, "Attribute name cannot be null");
        final WebElement element = waitForElementPresent(locator);
        return element.getAttribute(attributeName);
    }

    /**
     * Selects dropdown option by visible text.
     *
     * @param locator dropdown element locator
     * @param visibleText text to select
     * @throws TimeoutException if dropdown is not visible within timeout
     */
    public void selectByVisibleText(final By locator, final String visibleText) {
        Objects.requireNonNull(visibleText, "Visible text cannot be null");
        final WebElement dropdown = waitForElementVisible(locator);
        final Select select = new Select(dropdown);
        select.selectByVisibleText(visibleText);
    }

    /**
     * Selects dropdown option by value.
     *
     * @param locator dropdown element locator
     * @param value value to select
     * @throws TimeoutException if dropdown is not visible within timeout
     */
    public void selectByValue(final By locator, final String value) {
        Objects.requireNonNull(value, "Value cannot be null");
        final WebElement dropdown = waitForElementVisible(locator);
        final Select select = new Select(dropdown);
        select.selectByValue(value);
    }

    /**
     * Selects dropdown option by index.
     *
     * @param locator dropdown element locator
     * @param index index to select (0-based)
     * @throws TimeoutException if dropdown is not visible within timeout
     */
    public void selectByIndex(final By locator, final int index) {
        final WebElement dropdown = waitForElementVisible(locator);
        final Select select = new Select(dropdown);
        select.selectByIndex(index);
    }

    /**
     * Gets selected option text from dropdown.
     *
     * @param locator dropdown element locator
     * @return selected option text
     * @throws TimeoutException if dropdown is not visible within timeout
     */
    public String getSelectedOptionText(final By locator) {
        final WebElement dropdown = waitForElementVisible(locator);
        final Select select = new Select(dropdown);
        return select.getFirstSelectedOption().getText();
    }

    /**
     * Checks if element is displayed.
     *
     * @param locator element locator
     * @return true if element is displayed, false otherwise
     */
    public boolean isElementDisplayed(final By locator) {
        try {
            final WebElement element = driver.findElement(locator);
            return element.isDisplayed();
        } catch (NoSuchElementException | StaleElementReferenceException e) {
            return false;
        }
    }

    /**
     * Checks if element is enabled.
     *
     * @param locator element locator
     * @return true if element is enabled, false otherwise
     */
    public boolean isElementEnabled(final By locator) {
        try {
            final WebElement element = waitForElementPresent(locator);
            return element.isEnabled();
        } catch (TimeoutException e) {
            return false;
        }
    }

    /**
     * Waits for element to disappear from the page.
     *
     * @param locator element locator
     * @return true if element disappears within timeout, false otherwise
     */
    public boolean waitForElementToDisappear(final By locator) {
        try {
            return wait.until(ExpectedConditions.invisibilityOfElementLocated(locator));
        } catch (TimeoutException e) {
            return false;
        }
    }

    /**
     * Scrolls to element using JavaScript.
     *
     * @param locator element locator
     */
    public void scrollToElement(final By locator) {
        final WebElement element = waitForElementPresent(locator);
        final JavascriptExecutor jsExecutor = (JavascriptExecutor) driver;
        jsExecutor.executeScript("arguments[0].scrollIntoView(true);", element);
    }

    /**
     * Hovers over an element.
     *
     * @param locator element locator
     */
    public void hoverOverElement(final By locator) {
        final WebElement element = waitForElementVisible(locator);
        final org.openqa.selenium.interactions.Actions actions = new org.openqa.selenium.interactions.Actions(driver);
        actions.moveToElement(element).perform();
    }

    /**
     * Double clicks on an element.
     *
     * @param locator element locator
     */
    public void doubleClick(final By locator) {
        final WebElement element = waitForElementClickable(locator);
        final org.openqa.selenium.interactions.Actions actions = new org.openqa.selenium.interactions.Actions(driver);
        actions.doubleClick(element).perform();
    }

    /**
     * Right clicks on an element.
     *
     * @param locator element locator
     */
    public void rightClick(final By locator) {
        final WebElement element = waitForElementClickable(locator);
        final org.openqa.selenium.interactions.Actions actions = new org.openqa.selenium.interactions.Actions(driver);
        actions.contextClick(element).perform();
    }
}