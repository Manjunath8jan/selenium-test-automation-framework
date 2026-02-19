@UI @Smoke @Regression
Feature: User Login Functionality
  As a user of the application
  I want to be able to login with valid credentials
  So that I can access the application features

  Background:
    Given I am on the login page

  @ValidLogin
  Scenario: Successful login with valid credentials
    When I enter username "tomsmith" and password "SuperSecretPassword!"
    And I click the login button
    Then I should be successfully logged in
    And I should see the welcome message
    And the logout button should be visible

  @InvalidLogin
  Scenario: Failed login with invalid credentials
    When I enter username "invaliduser" and password "wrongpassword"
    And I click the login button
    Then I should see an error message
    And I should remain on the login page

  @DataDriven
  Scenario Outline: Login with different credentials
    When I enter username "<username>" and password "<password>"
    And I click the login button
    Then the login result should be "<expectedResult>"

    Examples:
      | username    | password              | expectedResult |
      | tomsmith    | SuperSecretPassword!  | success        |
      | invaliduser | wrongpassword         | failure        |
      |             | SuperSecretPassword!  | failure        |
      | tomsmith    |                       | failure        |

  @RememberMe
  Scenario: Login with remember me option
    When I check the remember me checkbox
    And I enter username "tomsmith" and password "SuperSecretPassword!"
    And I click the login button
    Then I should be successfully logged in
    And the remember me preference should be saved

  @ForgotPassword
  Scenario: Navigate to forgot password page
    When I click on forgot password link
    Then I should be redirected to the forgot password page

  @EmptyFields
  Scenario: Login with empty fields
    When I leave username and password fields empty
    And I click the login button
    Then I should see validation messages
    And the login button should be disabled