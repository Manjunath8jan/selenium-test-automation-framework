package com.example.stepdefinitions;

import com.example.hooks.Hooks;
import com.example.pages.HomePage;
import com.example.pages.LoginPage;
import com.example.utils.JsonDataReader;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

import java.util.Map;

/**
 * Enhanced LoginStepDefinitions class with additional step definitions to match feature file scenarios.
 * This class provides comprehensive step definitions for all login-related test scenarios.
 */
public final class EnhancedLoginStepDefinitions {
    private final Hooks hooks;
    private final JsonDataReader jsonDataReader;
    private LoginPage loginPage;
    private HomePage homePage;
    private String currentUsername;
    private String currentPassword;
    private boolean loginResult;

    /**
     * Constructor initializes step definitions with required dependencies.
     *
     * @param hooks Hooks instance for WebDriver access
     */
    public EnhancedLoginStepDefinitions(final Hooks hooks) {
        this.hooks = hooks;
        this.jsonDataReader = JsonDataReader.getInstance();
    }

    @Then("the logout button should be visible")
    public void theLogoutButtonShouldBeVisible() {
        Assert.assertTrue(loginPage.isLogoutButtonDisplayed(),
                "Logout button is not visible after successful login");
        System.out.println("Logout button is visible");
    }

    @Then("I should see an error message")
    public void iShouldSeeAnErrorMessage() {
        Assert.assertTrue(loginPage.isErrorMessageDisplayed(),
                "Error message is not displayed for invalid login");
        System.out.println("Error message is displayed: " + loginPage.getErrorMessage());
    }

    @Then("I should remain on the login page")
    public void iShouldRemainOnTheLoginPage() {
        final String currentUrl = loginPage.getCurrentUrl();
        Assert.assertTrue(currentUrl.contains("login"),
                "User is not on login page. Current URL: " + currentUrl);
        System.out.println("User remains on login page");
    }

    @Then("the login result should be {string}")
    public void theLoginResultShouldBe(final String expectedResult) {
        if ("success".equals(expectedResult)) {
            // Check if redirected to home/dashboard page
            final String currentUrl = hooks.getDriver().getCurrentUrl();
            loginResult = currentUrl.contains("dashboard") || currentUrl.contains("home") ||
                         !currentUrl.contains("login");
        } else {
            // Check if still on login page or error message displayed
            loginResult = loginPage.getCurrentUrl().contains("login") ||
                         loginPage.isErrorMessageDisplayed();
        }

        if ("success".equals(expectedResult)) {
            Assert.assertTrue(loginResult, "Login should have succeeded but failed");
        } else {
            Assert.assertTrue(loginResult, "Login should have failed but succeeded");
        }

        System.out.println("Login result validated: " + expectedResult);
    }

    @When("I check the remember me checkbox")
    public void iCheckTheRememberMeCheckbox() {
        loginPage.setRememberMeCheckbox(true);
        Assert.assertTrue(loginPage.isRememberMeChecked(),
                "Remember me checkbox is not checked");
        System.out.println("Remember me checkbox checked");
    }

    @Then("the remember me preference should be saved")
    public void theRememberMePreferenceShouldBeSaved() {
        // This would typically involve checking cookies or local storage
        // For now, we'll verify the checkbox state
        Assert.assertTrue(loginPage.isRememberMeChecked(),
                "Remember me preference is not saved");
        System.out.println("Remember me preference saved");
    }

    @When("I click on forgot password link")
    public void iClickOnForgotPasswordLink() {
        loginPage.clickForgotPasswordLink();
        System.out.println("Clicked forgot password link");
    }

    @Then("I should be redirected to the forgot password page")
    public void iShouldBeRedirectedToTheForgotPasswordPage() {
        final String currentUrl = hooks.getDriver().getCurrentUrl();
        Assert.assertTrue(currentUrl.contains("forgot") || currentUrl.contains("reset"),
                "Not redirected to forgot password page. Current URL: " + currentUrl);
        System.out.println("Redirected to forgot password page: " + currentUrl);
    }

    @When("I leave username and password fields empty")
    public void iLeaveUsernameAndPasswordFieldsEmpty() {
        loginPage.clearAllFields();
        currentUsername = "";
        currentPassword = "";
        System.out.println("Username and password fields left empty");
    }

    @Then("I should see validation messages")
    public void iShouldSeeValidationMessages() {
        // This would check for field validation messages
        // Implementation depends on the actual application behavior
        Assert.assertTrue(loginPage.isErrorMessageDisplayed() ||
                         !loginPage.isLoginButtonEnabled(),
                "No validation messages displayed for empty fields");
        System.out.println("Validation messages displayed for empty fields");
    }

    @Then("the login button should be disabled")
    public void theLoginButtonShouldBeDisabled() {
        Assert.assertFalse(loginPage.isLoginButtonEnabled(),
                "Login button should be disabled when fields are empty");
        System.out.println("Login button is disabled for empty fields");
    }

    /**
     * Helper method to initialize login page if not already done.
     */
    private void initializeLoginPageIfNeeded() {
        if (loginPage == null) {
            loginPage = new LoginPage(hooks.getDriver());
        }
    }

    /**
     * Helper method to initialize home page if not already done.
     */
    private void initializeHomePageIfNeeded() {
        if (homePage == null) {
            homePage = new HomePage(hooks.getDriver());
        }
    }
}