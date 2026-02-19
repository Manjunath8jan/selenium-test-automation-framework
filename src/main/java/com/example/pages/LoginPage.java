package com.example.pages;

import com.example.utils.ElementUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import java.util.Objects;

/**
 * LoginPage class represents the login page of the application under test.
 * This class follows Page Object Model (POM) pattern by encapsulating web element locators
 * and methods that interact with those elements within the page class.
 * All WebDriver interactions are abstracted through ElementUtils for better maintainability.
 */
public final class LoginPage {
    private final WebDriver driver;
    private final ElementUtils elementUtils;

    // Page element locators
    private static final By USERNAME_FIELD = By.id("username");
    private static final By PASSWORD_FIELD = By.id("password");
    private static final By LOGIN_BUTTON = By.id("login-button");
    private static final By ERROR_MESSAGE = By.className("error-message");
    private static final By LOGOUT_BUTTON = By.id("logout");
    private static final By WELCOME_MESSAGE = By.className("welcome-message");
    private static final By FORGOT_PASSWORD_LINK = By.linkText("Forgot Password?");
    private static final By REMEMBER_ME_CHECKBOX = By.id("remember-me");

    /**
     * Constructor initializes LoginPage with WebDriver instance.
     *
     * @param driver WebDriver instance
     * @throws IllegalArgumentException if driver is null
     */
    public LoginPage(final WebDriver driver) {
        this.driver = Objects.requireNonNull(driver, "WebDriver instance cannot be null");
        this.elementUtils = new ElementUtils(driver);
    }

    /**
     * Enters username in the username field.
     *
     * @param username username to enter
     * @throws IllegalArgumentException if username is null
     */
    public void enterUsername(final String username) {
        Objects.requireNonNull(username, "Username cannot be null");
        elementUtils.enterText(USERNAME_FIELD, username);
    }

    /**
     * Enters password in the password field.
     *
     * @param password password to enter
     * @throws IllegalArgumentException if password is null
     */
    public void enterPassword(final String password) {
        Objects.requireNonNull(password, "Password cannot be null");
        elementUtils.enterText(PASSWORD_FIELD, password);
    }

    /**
     * Clicks the login button.
     */
    public void clickLoginButton() {
        elementUtils.clickWhenReady(LOGIN_BUTTON);
    }

    /**
     * Performs complete login operation with username and password.
     *
     * @param username username to login with
     * @param password password to login with
     * @throws IllegalArgumentException if username or password is null
     */
    public void login(final String username, final String password) {
        Objects.requireNonNull(username, "Username cannot be null");
        Objects.requireNonNull(password, "Password cannot be null");
        
        enterUsername(username);
        enterPassword(password);
        clickLoginButton();
    }

    /**
     * Gets the error message displayed on login failure.
     *
     * @return error message text
     */
    public String getErrorMessage() {
        return elementUtils.getText(ERROR_MESSAGE);
    }

    /**
     * Checks if error message is displayed.
     *
     * @return true if error message is displayed, false otherwise
     */
    public boolean isErrorMessageDisplayed() {
        return elementUtils.isElementDisplayed(ERROR_MESSAGE);
    }

    /**
     * Gets the welcome message displayed after successful login.
     *
     * @return welcome message text
     */
    public String getWelcomeMessage() {
        return elementUtils.getText(WELCOME_MESSAGE);
    }

    /**
     * Checks if welcome message is displayed.
     *
     * @return true if welcome message is displayed, false otherwise
     */
    public boolean isWelcomeMessageDisplayed() {
        return elementUtils.isElementDisplayed(WELCOME_MESSAGE);
    }

    /**
     * Checks if logout button is displayed (indicates successful login).
     *
     * @return true if logout button is displayed, false otherwise
     */
    public boolean isLogoutButtonDisplayed() {
        return elementUtils.isElementDisplayed(LOGOUT_BUTTON);
    }

    /**
     * Clicks the logout button.
     */
    public void clickLogoutButton() {
        elementUtils.clickWhenReady(LOGOUT_BUTTON);
    }

    /**
     * Clicks the forgot password link.
     */
    public void clickForgotPasswordLink() {
        elementUtils.clickWhenReady(FORGOT_PASSWORD_LINK);
    }

    /**
     * Checks or unchecks the remember me checkbox.
     *
     * @param check true to check, false to uncheck
     */
    public void setRememberMeCheckbox(final boolean check) {
        final boolean isChecked = elementUtils.getAttribute(REMEMBER_ME_CHECKBOX, "checked") != null;
        
        if (check && !isChecked) {
            elementUtils.clickWhenReady(REMEMBER_ME_CHECKBOX);
        } else if (!check && isChecked) {
            elementUtils.clickWhenReady(REMEMBER_ME_CHECKBOX);
        }
    }

    /**
     * Checks if remember me checkbox is selected.
     *
     * @return true if checkbox is selected, false otherwise
     */
    public boolean isRememberMeChecked() {
        return elementUtils.getAttribute(REMEMBER_ME_CHECKBOX, "checked") != null;
    }

    /**
     * Checks if login button is enabled.
     *
     * @return true if login button is enabled, false otherwise
     */
    public boolean isLoginButtonEnabled() {
        return elementUtils.isElementEnabled(LOGIN_BUTTON);
    }

    /**
     * Gets the current page title.
     *
     * @return page title
     */
    public String getPageTitle() {
        return driver.getTitle();
    }

    /**
     * Gets the current page URL.
     *
     * @return current page URL
     */
    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    /**
     * Waits for the login page to load completely.
     */
    public void waitForPageToLoad() {
        elementUtils.waitForElementVisible(USERNAME_FIELD);
        elementUtils.waitForElementVisible(PASSWORD_FIELD);
        elementUtils.waitForElementVisible(LOGIN_BUTTON);
    }

    /**
     * Clears all input fields on the login page.
     */
    public void clearAllFields() {
        elementUtils.enterText(USERNAME_FIELD, "");
        elementUtils.enterText(PASSWORD_FIELD, "");
    }
}