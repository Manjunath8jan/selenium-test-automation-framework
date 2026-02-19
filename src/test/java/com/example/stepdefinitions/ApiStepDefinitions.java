package com.example.stepdefinitions;

import com.example.utils.ApiUtils;
import com.example.utils.JsonDataReader;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.response.Response;
import org.testng.Assert;

import java.util.Map;

/**
 * ApiStepDefinitions class contains step definitions for API testing scenarios.
 * This class uses RestAssured through ApiUtils wrapper methods for API request/response validation.
 * Demonstrates API testing capabilities with proper response validation and error handling.
 */
public final class ApiStepDefinitions {
    private final ApiUtils apiUtils;
    private final JsonDataReader jsonDataReader;
    private Response apiResponse;
    private String currentEndpoint;
    private Map<String, Object> requestPayload;

    /**
     * Constructor initializes API step definitions with required dependencies.
     */
    public ApiStepDefinitions() {
        this.apiUtils = new ApiUtils();
        this.jsonDataReader = JsonDataReader.getInstance();
    }

    /**
     * Step definition: API endpoint is available.
     *
     * @param endpoint API endpoint path
     */
    @Given("the API endpoint {string} is available")
    public void theApiEndpointIsAvailable(final String endpoint) {
        currentEndpoint = endpoint;
        
        // Send a simple GET request to verify endpoint availability
        try {
            apiResponse = apiUtils.sendGetRequest(endpoint);
            System.out.println("API endpoint " + endpoint + " is available. Status: " + apiResponse.getStatusCode());
        } catch (Exception e) {
            System.err.println("Failed to connect to API endpoint: " + endpoint);
            throw new RuntimeException("API endpoint is not available: " + endpoint, e);
        }
    }

    /**
     * Step definition: Send GET request to endpoint.
     *
     * @param endpoint API endpoint path
     */
    @When("I send a GET request to {string}")
    public void iSendAGetRequestTo(final String endpoint) {
        currentEndpoint = endpoint;
        apiResponse = apiUtils.sendGetRequest(endpoint);
        
        System.out.println("Sent GET request to: " + endpoint);
        System.out.println("Response Status: " + apiResponse.getStatusCode());
    }

    /**
     * Step definition: Send POST request with JSON payload.
     *
     * @param endpoint API endpoint path
     * @param jsonPayload JSON request body
     */
    @When("I send a POST request to {string} with JSON payload:")
    public void iSendAPostRequestToWithJsonPayload(final String endpoint, final String jsonPayload) {
        currentEndpoint = endpoint;
        apiResponse = apiUtils.sendPostRequest(endpoint, jsonPayload);
        
        System.out.println("Sent POST request to: " + endpoint);
        System.out.println("Request Payload: " + jsonPayload);
        System.out.println("Response Status: " + apiResponse.getStatusCode());
    }

    /**
     * Step definition: Send POST request with test data.
     *
     * @param endpoint API endpoint path
     * @param dataKey key to fetch test data from JSON file
     */
    @When("I send a POST request to {string} with test data {string}")
    public void iSendAPostRequestToWithTestData(final String endpoint, final String dataKey) {
        currentEndpoint = endpoint;
        requestPayload = jsonDataReader.getTestDataAsMap("apiTestData.json", dataKey);
        
        apiResponse = apiUtils.sendPostRequest(endpoint, requestPayload);
        
        System.out.println("Sent POST request to: " + endpoint);
        System.out.println("Request Payload from test data: " + requestPayload);
        System.out.println("Response Status: " + apiResponse.getStatusCode());
    }

    /**
     * Step definition: Send PUT request with JSON payload.
     *
     * @param endpoint API endpoint path
     * @param jsonPayload JSON request body
     */
    @When("I send a PUT request to {string} with JSON payload:")
    public void iSendAPutRequestToWithJsonPayload(final String endpoint, final String jsonPayload) {
        currentEndpoint = endpoint;
        apiResponse = apiUtils.sendPutRequest(endpoint, jsonPayload);
        
        System.out.println("Sent PUT request to: " + endpoint);
        System.out.println("Request Payload: " + jsonPayload);
        System.out.println("Response Status: " + apiResponse.getStatusCode());
    }

    /**
     * Step definition: Send DELETE request.
     *
     * @param endpoint API endpoint path
     */
    @When("I send a DELETE request to {string}")
    public void iSendADeleteRequestTo(final String endpoint) {
        currentEndpoint = endpoint;
        apiResponse = apiUtils.sendDeleteRequest(endpoint);
        
        System.out.println("Sent DELETE request to: " + endpoint);
        System.out.println("Response Status: " + apiResponse.getStatusCode());
    }

    /**
     * Step definition: Validate response status code.
     *
     * @param expectedStatusCode expected HTTP status code
     */
    @Then("the response status code should be {int}")
    public void theResponseStatusCodeShouldBe(final int expectedStatusCode) {
        Assert.assertNotNull(apiResponse, "API response is null");
        
        final int actualStatusCode = apiResponse.getStatusCode();
        Assert.assertEquals(actualStatusCode, expectedStatusCode, 
                "Expected status code: " + expectedStatusCode + ", but got: " + actualStatusCode);
        
        System.out.println("Response status code validated: " + actualStatusCode);
    }

    /**
     * Step definition: Validate response contains text.
     *
     * @param expectedText expected text in response body
     */
    @Then("the response should contain {string}")
    public void theResponseShouldContain(final String expectedText) {
        Assert.assertNotNull(apiResponse, "API response is null");
        
        final String responseBody = apiResponse.getBody().asString();
        Assert.assertTrue(responseBody.contains(expectedText), 
                "Response does not contain expected text: '" + expectedText + "'. " +
                "Actual response: " + responseBody);
        
        System.out.println("Response contains expected text: " + expectedText);
    }

    /**
     * Step definition: Validate response header value.
     *
     * @param headerName header name
     * @param expectedValue expected header value
     */
    @Then("the response header {string} should be {string}")
    public void theResponseHeaderShouldBe(final String headerName, final String expectedValue) {
        Assert.assertNotNull(apiResponse, "API response is null");
        
        final String actualValue = apiResponse.getHeader(headerName);
        Assert.assertEquals(actualValue, expectedValue, 
                "Expected header '" + headerName + "' value: '" + expectedValue + "', " +
                "but got: '" + actualValue + "'");
        
        System.out.println("Response header validated - " + headerName + ": " + actualValue);
    }

    /**
     * Step definition: Validate response time is within limit.
     *
     * @param maxResponseTime maximum allowed response time in milliseconds
     */
    @Then("the response time should be less than {long} milliseconds")
    public void theResponseTimeShouldBeLessThanMilliseconds(final long maxResponseTime) {
        Assert.assertNotNull(apiResponse, "API response is null");
        
        final long actualResponseTime = apiResponse.getTime();
        Assert.assertTrue(actualResponseTime < maxResponseTime, 
                "Response time " + actualResponseTime + "ms exceeds maximum allowed time " + 
                maxResponseTime + "ms");
        
        System.out.println("Response time validated: " + actualResponseTime + "ms");
    }

    /**
     * Step definition: Validate JSON response field value.
     *
     * @param jsonPath JSON path to the field
     * @param expectedValue expected field value
     */
    @Then("the JSON response field {string} should be {string}")
    public void theJsonResponseFieldShouldBe(final String jsonPath, final String expectedValue) {
        Assert.assertNotNull(apiResponse, "API response is null");
        
        final String actualValue = apiResponse.jsonPath().getString(jsonPath);
        Assert.assertEquals(actualValue, expectedValue, 
                "Expected JSON field '" + jsonPath + "' value: '" + expectedValue + "', " +
                "but got: '" + actualValue + "'");
        
        System.out.println("JSON field validated - " + jsonPath + ": " + actualValue);
    }

    /**
     * Step definition: Validate JSON response field is not null.
     *
     * @param jsonPath JSON path to the field
     */
    @Then("the JSON response field {string} should not be null")
    public void theJsonResponseFieldShouldNotBeNull(final String jsonPath) {
        Assert.assertNotNull(apiResponse, "API response is null");
        
        final Object fieldValue = apiResponse.jsonPath().get(jsonPath);
        Assert.assertNotNull(fieldValue, 
                "JSON field '" + jsonPath + "' is null");
        
        System.out.println("JSON field validated as not null - " + jsonPath + ": " + fieldValue);
    }

    /**
     * Step definition: Validate JSON array size.
     *
     * @param jsonPath JSON path to the array
     * @param expectedSize expected array size
     */
    @Then("the JSON response array {string} should have {int} elements")
    public void theJsonResponseArrayShouldHaveElements(final String jsonPath, final int expectedSize) {
        Assert.assertNotNull(apiResponse, "API response is null");
        
        final int actualSize = apiResponse.jsonPath().getList(jsonPath).size();
        Assert.assertEquals(actualSize, expectedSize, 
                "Expected array '" + jsonPath + "' size: " + expectedSize + ", " +
                "but got: " + actualSize);
        
        System.out.println("JSON array size validated - " + jsonPath + ": " + actualSize + " elements");
    }

    /**
     * Step definition: Print API response for debugging.
     */
    @Then("I print the API response")
    public void iPrintTheApiResponse() {
        Assert.assertNotNull(apiResponse, "API response is null");
        apiUtils.printResponse(apiResponse);
    }

    /**
     * Step definition: Validate response is successful (2xx status codes).
     */
    @Then("the response should be successful")
    public void theResponseShouldBeSuccessful() {
        Assert.assertNotNull(apiResponse, "API response is null");
        
        final int statusCode = apiResponse.getStatusCode();
        Assert.assertTrue(statusCode >= 200 && statusCode < 300, 
                "Response is not successful. Status code: " + statusCode);
        
        System.out.println("Response is successful with status code: " + statusCode);
    }

    /**
     * Step definition: Validate response content type.
     *
     * @param expectedContentType expected content type
     */
    @Then("the response content type should be {string}")
    public void theResponseContentTypeShouldBe(final String expectedContentType) {
        Assert.assertNotNull(apiResponse, "API response is null");
        
        final String actualContentType = apiResponse.getContentType();
        Assert.assertTrue(actualContentType.contains(expectedContentType), 
                "Expected content type to contain: '" + expectedContentType + "', " +
                "but got: '" + actualContentType + "'");
        
        System.out.println("Response content type validated: " + actualContentType);
    }
}