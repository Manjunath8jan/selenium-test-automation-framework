@API @Smoke @Regression
Feature: API Testing for User Management
  As an API consumer
  I want to interact with user management endpoints
  So that I can perform CRUD operations on user data

  @GetUsers
  Scenario: Get list of users
    When I send a GET request to "/users" endpoint
    Then the response status code should be 200
    And the response should contain user data
    And the response time should be less than 3000 milliseconds

  @GetUserById
  Scenario: Get user by ID
    When I send a GET request to "/users/2" endpoint
    Then the response status code should be 200
    And the response should contain user with id "2"
    And the user should have "email" field
    And the user should have "first_name" field

  @CreateUser
  Scenario: Create a new user
    Given I have user data:
      | name | John Doe      |
      | job  | Test Engineer |
    When I send a POST request to "/users" endpoint with the user data
    Then the response status code should be 201
    And the response should contain the created user data
    And the response should have "id" field
    And the response should have "createdAt" field

  @UpdateUser
  Scenario: Update existing user
    Given I have updated user data:
      | name | John Smith    |
      | job  | Senior Tester |
    When I send a PUT request to "/users/2" endpoint with the updated data
    Then the response status code should be 200
    And the response should contain the updated user data
    And the response should have "updatedAt" field

  @DeleteUser
  Scenario: Delete a user
    When I send a DELETE request to "/users/2" endpoint
    Then the response status code should be 204
    And the response body should be empty

  @LoginAPI
  Scenario: User login via API
    Given I have login credentials:
      | email    | eve.holt@reqres.in |
      | password | cityslicka         |
    When I send a POST request to "/login" endpoint with credentials
    Then the response status code should be 200
    And the response should contain "token" field
    And the token should not be empty

  @RegisterAPI
  Scenario: User registration via API
    Given I have registration data:
      | email    | eve.holt@reqres.in |
      | password | pistol             |
    When I send a POST request to "/register" endpoint with registration data
    Then the response status code should be 200
    And the response should contain "id" field
    And the response should contain "token" field

  @InvalidEndpoint
  Scenario: Request to invalid endpoint
    When I send a GET request to "/invalid-endpoint" endpoint
    Then the response status code should be 404
    And the response should contain error message

  @DataValidation
  Scenario Outline: API data validation
    When I send a GET request to "<endpoint>" endpoint
    Then the response status code should be <statusCode>
    And the response time should be less than <maxResponseTime> milliseconds

    Examples:
      | endpoint        | statusCode | maxResponseTime |
      | /users          | 200        | 3000            |
      | /users/1        | 200        | 2000            |
      | /users/999      | 404        | 2000            |
      | /unknown        | 404        | 2000            |