package com.example.stepdefinitions;

import com.example.utils.ApiUtils;
import com.example.utils.JsonDataReader;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.response.Response;
import org.testng.Assert;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Enhanced ApiStepDefinitions class with additional step definitions to match API feature file scenarios.
 * This class provides comprehensive step definitions for all API testing scenarios.
 */
public final class EnhancedApiStepDefinitions {
    private final ApiUtils apiUtils;
    private final JsonDataReader jsonDataReader;
    private Response apiResponse;
    private String currentEndpoint;
    private Map<String, Object> requestPayload;
    private Map<String, Object> userData;
    private Map<String, Object> loginCredentials;
    private Map<String, Object> registrationData;

    /**
     * Constructor initializes API step definitions with required dependencies.
     */
    public EnhancedApiStepDefinitions() {
        this.apiUtils = new ApiUtils();
        this.jsonDataReader = JsonDataReader.getInstance();
        this.userData = new HashMap<>();
        this.loginCredentials = new HashMap<>();
        this.registrationData = new HashMap<>();
    }

    @When("I send a GET request to {string} endpoint")
    public void iSendAGetRequestToEndpoint(final String endpoint) {
        currentEndpoint = endpoint;
        apiResponse = apiUtils.sendGetRequest(endpoint);
        System.out.println("Sent GET request to: " + endpoint);
        System.out.println("Response Status: " + apiResponse.getStatusCode());
    }

    @Then("the response should contain user data")
    public void theResponseShouldContainUserData() {
        Assert.assertNotNull(apiResponse, "API response is null");
        
        final String responseBody = apiResponse.getBody().asString();
        Assert.assertTrue(responseBody.contains("data") || responseBody.contains("users"),
                "Response does not contain user data. Response: " + responseBody);
        
        System.out.println("Response contains user data");
    }

    @Then("the response time should be less than {int} milliseconds")
    public void theResponseTimeShouldBeLessThanMilliseconds(final int maxResponseTime) {
        Assert.assertNotNull(apiResponse, "API response is null");
        
        final long actualResponseTime = apiResponse.getTime();
        Assert.assertTrue(actualResponseTime < maxResponseTime,
                "Response time " + actualResponseTime + "ms exceeds maximum allowed time " +
                maxResponseTime + "ms");
        
        System.out.println("Response time validated: " + actualResponseTime + "ms");
    }

    @Then("the response should contain user with id {string}")
    public void theResponseShouldContainUserWithId(final String expectedId) {
        Assert.assertNotNull(apiResponse, "API response is null");
        
        final String actualId = apiResponse.jsonPath().getString("data.id");
        Assert.assertEquals(actualId, expectedId,
                "Expected user id: " + expectedId + ", but got: " + actualId);
        
        System.out.println("Response contains user with id: " + actualId);
    }

    @Then("the user should have {string} field")
    public void theUserShouldHaveField(final String fieldName) {
        Assert.assertNotNull(apiResponse, "API response is null");
        
        final Object fieldValue = apiResponse.jsonPath().get("data." + fieldName);
        Assert.assertNotNull(fieldValue,
                "User does not have " + fieldName + " field");
        
        System.out.println("User has " + fieldName + " field: " + fieldValue);
    }

    @Given("I have user data:")
    public void iHaveUserData(final DataTable dataTable) {
        final List<List<String>> rows = dataTable.asLists(String.class);
        userData.clear();
        
        for (List<String> row : rows) {
            userData.put(row.get(0), row.get(1));
        }
        
        System.out.println("User data prepared: " + userData);
    }

    @When("I send a POST request to {string} endpoint with the user data")
    public void iSendAPostRequestToEndpointWithTheUserData(final String endpoint) {
        currentEndpoint = endpoint;
        apiResponse = apiUtils.sendPostRequest(endpoint, userData);
        
        System.out.println("Sent POST request to: " + endpoint);
        System.out.println("Request Payload: " + userData);
        System.out.println("Response Status: " + apiResponse.getStatusCode());
    }

    @Then("the response should contain the created user data")
    public void theResponseShouldContainTheCreatedUserData() {
        Assert.assertNotNull(apiResponse, "API response is null");
        
        for (Map.Entry<String, Object> entry : userData.entrySet()) {
            final String expectedValue = entry.getValue().toString();
            final String actualValue = apiResponse.jsonPath().getString(entry.getKey());
            
            Assert.assertEquals(actualValue, expectedValue,
                    "Created user data mismatch for " + entry.getKey() +
                    ". Expected: " + expectedValue + ", Actual: " + actualValue);
        }
        
        System.out.println("Response contains created user data");
    }

    @Then("the response should have {string} field")
    public void theResponseShouldHaveField(final String fieldName) {
        Assert.assertNotNull(apiResponse, "API response is null");
        
        final Object fieldValue = apiResponse.jsonPath().get(fieldName);
        Assert.assertNotNull(fieldValue,
                "Response does not have " + fieldName + " field");
        
        System.out.println("Response has " + fieldName + " field: " + fieldValue);
    }

    @Given("I have updated user data:")
    public void iHaveUpdatedUserData(final DataTable dataTable) {
        final List<List<String>> rows = dataTable.asLists(String.class);
        userData.clear();
        
        for (List<String> row : rows) {
            userData.put(row.get(0), row.get(1));
        }
        
        System.out.println("Updated user data prepared: " + userData);
    }

    @When("I send a PUT request to {string} endpoint with the updated data")
    public void iSendAPutRequestToEndpointWithTheUpdatedData(final String endpoint) {
        currentEndpoint = endpoint;
        apiResponse = apiUtils.sendPutRequest(endpoint, userData);
        
        System.out.println("Sent PUT request to: " + endpoint);
        System.out.println("Request Payload: " + userData);
        System.out.println("Response Status: " + apiResponse.getStatusCode());
    }

    @Then("the response should contain the updated user data")
    public void theResponseShouldContainTheUpdatedUserData() {
        Assert.assertNotNull(apiResponse, "API response is null");
        
        for (Map.Entry<String, Object> entry : userData.entrySet()) {
            final String expectedValue = entry.getValue().toString();
            final String actualValue = apiResponse.jsonPath().getString(entry.getKey());
            
            Assert.assertEquals(actualValue, expectedValue,
                    "Updated user data mismatch for " + entry.getKey() +
                    ". Expected: " + expectedValue + ", Actual: " + actualValue);
        }
        
        System.out.println("Response contains updated user data");
    }

    @When("I send a DELETE request to {string} endpoint")
    public void iSendADeleteRequestToEndpoint(final String endpoint) {
        currentEndpoint = endpoint;
        apiResponse = apiUtils.sendDeleteRequest(endpoint);
        
        System.out.println("Sent DELETE request to: " + endpoint);
        System.out.println("Response Status: " + apiResponse.getStatusCode());
    }

    @Then("the response body should be empty")
    public void theResponseBodyShouldBeEmpty() {
        Assert.assertNotNull(apiResponse, "API response is null");
        
        final String responseBody = apiResponse.getBody().asString();
        Assert.assertTrue(responseBody == null || responseBody.trim().isEmpty(),
                "Response body should be empty but contains: " + responseBody);
        
        System.out.println("Response body is empty as expected");
    }

    @Given("I have login credentials:")
    public void iHaveLoginCredentials(final DataTable dataTable) {
        final List<List<String>> rows = dataTable.asLists(String.class);
        loginCredentials.clear();
        
        for (List<String> row : rows) {
            loginCredentials.put(row.get(0), row.get(1));
        }
        
        System.out.println("Login credentials prepared");
    }

    @When("I send a POST request to {string} endpoint with credentials")
    public void iSendAPostRequestToEndpointWithCredentials(final String endpoint) {
        currentEndpoint = endpoint;
        apiResponse = apiUtils.sendPostRequest(endpoint, loginCredentials);
        
        System.out.println("Sent POST request to: " + endpoint);
        System.out.println("Response Status: " + apiResponse.getStatusCode());
    }

    @Then("the response should contain {string} field")
    public void theResponseShouldContainField(final String fieldName) {
        Assert.assertNotNull(apiResponse, "API response is null");
        
        final Object fieldValue = apiResponse.jsonPath().get(fieldName);
        Assert.assertNotNull(fieldValue,
                "Response does not contain " + fieldName + " field");
        
        System.out.println("Response contains " + fieldName + " field: " + fieldValue);
    }

    @Then("the token should not be empty")
    public void theTokenShouldNotBeEmpty() {
        Assert.assertNotNull(apiResponse, "API response is null");
        
        final String token = apiResponse.jsonPath().getString("token");
        Assert.assertNotNull(token, "Token is null");
        Assert.assertFalse(token.trim().isEmpty(), "Token is empty");
        
        System.out.println("Token is not empty: " + token.substring(0, Math.min(10, token.length())) + "...");
    }

    @Given("I have registration data:")
    public void iHaveRegistrationData(final DataTable dataTable) {
        final List<List<String>> rows = dataTable.asLists(String.class);
        registrationData.clear();
        
        for (List<String> row : rows) {
            registrationData.put(row.get(0), row.get(1));
        }
        
        System.out.println("Registration data prepared");
    }

    @When("I send a POST request to {string} endpoint with registration data")
    public void iSendAPostRequestToEndpointWithRegistrationData(final String endpoint) {
        currentEndpoint = endpoint;
        apiResponse = apiUtils.sendPostRequest(endpoint, registrationData);
        
        System.out.println("Sent POST request to: " + endpoint);
        System.out.println("Response Status: " + apiResponse.getStatusCode());
    }

    @Then("the response should contain error message")
    public void theResponseShouldContainErrorMessage() {
        Assert.assertNotNull(apiResponse, "API response is null");
        
        final String responseBody = apiResponse.getBody().asString();
        Assert.assertTrue(responseBody.contains("error") || responseBody.contains("message"),
                "Response does not contain error message. Response: " + responseBody);
        
        System.out.println("Response contains error message");
    }
}