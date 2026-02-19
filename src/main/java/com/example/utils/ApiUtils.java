package com.example.utils;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

import java.util.Map;
import java.util.Objects;

/**
 * ApiUtils class provides wrapper methods for common RestAssured operations.
 * This utility class abstracts the complexities of setting up HTTP requests and responses.
 * All methods return RestAssured Response objects for flexible validation in test scenarios.
 */
public final class ApiUtils {
    private final ConfigReader configReader;
    private final String baseUri;
    private final int timeout;

    /**
     * Constructor initializes ApiUtils with configuration settings.
     */
    public ApiUtils() {
        this.configReader = ConfigReader.getInstance();
        this.baseUri = configReader.getApiBaseUrl();
        this.timeout = configReader.getApiTimeout();
        
        // Set base URI for RestAssured
        RestAssured.baseURI = baseUri;
    }

    /**
     * Creates a basic request specification with common settings.
     *
     * @return RequestSpecification with default settings
     */
    private RequestSpecification createBaseRequest() {
        return RestAssured.given()
                .contentType(ContentType.JSON)
                .accept(ContentType.JSON)
                .timeout(timeout);
    }

    /**
     * Sends a GET request to the specified endpoint.
     *
     * @param endpoint API endpoint path
     * @return Response object
     * @throws IllegalArgumentException if endpoint is null or empty
     */
    public Response sendGetRequest(final String endpoint) {
        Objects.requireNonNull(endpoint, "Endpoint cannot be null");
        if (endpoint.trim().isEmpty()) {
            throw new IllegalArgumentException("Endpoint cannot be empty");
        }
        
        return createBaseRequest()
                .when()
                .get(endpoint)
                .then()
                .extract()
                .response();
    }

    /**
     * Sends a GET request with query parameters.
     *
     * @param endpoint API endpoint path
     * @param queryParams query parameters as key-value pairs
     * @return Response object
     */
    public Response sendGetRequest(final String endpoint, final Map<String, Object> queryParams) {
        Objects.requireNonNull(endpoint, "Endpoint cannot be null");
        Objects.requireNonNull(queryParams, "Query parameters cannot be null");
        
        RequestSpecification request = createBaseRequest();
        
        // Add query parameters
        for (Map.Entry<String, Object> param : queryParams.entrySet()) {
            request.queryParam(param.getKey(), param.getValue());
        }
        
        return request
                .when()
                .get(endpoint)
                .then()
                .extract()
                .response();
    }

    /**
     * Sends a GET request with headers.
     *
     * @param endpoint API endpoint path
     * @param headers request headers as key-value pairs
     * @return Response object
     */
    public Response sendGetRequestWithHeaders(final String endpoint, final Map<String, String> headers) {
        Objects.requireNonNull(endpoint, "Endpoint cannot be null");
        Objects.requireNonNull(headers, "Headers cannot be null");
        
        return createBaseRequest()
                .headers(headers)
                .when()
                .get(endpoint)
                .then()
                .extract()
                .response();
    }

    /**
     * Sends a POST request with JSON body.
     *
     * @param endpoint API endpoint path
     * @param requestBody request body as JSON string or object
     * @return Response object
     */
    public Response sendPostRequest(final String endpoint, final Object requestBody) {
        Objects.requireNonNull(endpoint, "Endpoint cannot be null");
        Objects.requireNonNull(requestBody, "Request body cannot be null");
        
        return createBaseRequest()
                .body(requestBody)
                .when()
                .post(endpoint)
                .then()
                .extract()
                .response();
    }

    /**
     * Sends a POST request with headers and JSON body.
     *
     * @param endpoint API endpoint path
     * @param requestBody request body as JSON string or object
     * @param headers request headers as key-value pairs
     * @return Response object
     */
    public Response sendPostRequest(final String endpoint, final Object requestBody, final Map<String, String> headers) {
        Objects.requireNonNull(endpoint, "Endpoint cannot be null");
        Objects.requireNonNull(requestBody, "Request body cannot be null");
        Objects.requireNonNull(headers, "Headers cannot be null");
        
        return createBaseRequest()
                .headers(headers)
                .body(requestBody)
                .when()
                .post(endpoint)
                .then()
                .extract()
                .response();
    }

    /**
     * Sends a PUT request with JSON body.
     *
     * @param endpoint API endpoint path
     * @param requestBody request body as JSON string or object
     * @return Response object
     */
    public Response sendPutRequest(final String endpoint, final Object requestBody) {
        Objects.requireNonNull(endpoint, "Endpoint cannot be null");
        Objects.requireNonNull(requestBody, "Request body cannot be null");
        
        return createBaseRequest()
                .body(requestBody)
                .when()
                .put(endpoint)
                .then()
                .extract()
                .response();
    }

    /**
     * Sends a PUT request with headers and JSON body.
     *
     * @param endpoint API endpoint path
     * @param requestBody request body as JSON string or object
     * @param headers request headers as key-value pairs
     * @return Response object
     */
    public Response sendPutRequest(final String endpoint, final Object requestBody, final Map<String, String> headers) {
        Objects.requireNonNull(endpoint, "Endpoint cannot be null");
        Objects.requireNonNull(requestBody, "Request body cannot be null");
        Objects.requireNonNull(headers, "Headers cannot be null");
        
        return createBaseRequest()
                .headers(headers)
                .body(requestBody)
                .when()
                .put(endpoint)
                .then()
                .extract()
                .response();
    }

    /**
     * Sends a PATCH request with JSON body.
     *
     * @param endpoint API endpoint path
     * @param requestBody request body as JSON string or object
     * @return Response object
     */
    public Response sendPatchRequest(final String endpoint, final Object requestBody) {
        Objects.requireNonNull(endpoint, "Endpoint cannot be null");
        Objects.requireNonNull(requestBody, "Request body cannot be null");
        
        return createBaseRequest()
                .body(requestBody)
                .when()
                .patch(endpoint)
                .then()
                .extract()
                .response();
    }

    /**
     * Sends a DELETE request.
     *
     * @param endpoint API endpoint path
     * @return Response object
     */
    public Response sendDeleteRequest(final String endpoint) {
        Objects.requireNonNull(endpoint, "Endpoint cannot be null");
        
        return createBaseRequest()
                .when()
                .delete(endpoint)
                .then()
                .extract()
                .response();
    }

    /**
     * Sends a DELETE request with headers.
     *
     * @param endpoint API endpoint path
     * @param headers request headers as key-value pairs
     * @return Response object
     */
    public Response sendDeleteRequest(final String endpoint, final Map<String, String> headers) {
        Objects.requireNonNull(endpoint, "Endpoint cannot be null");
        Objects.requireNonNull(headers, "Headers cannot be null");
        
        return createBaseRequest()
                .headers(headers)
                .when()
                .delete(endpoint)
                .then()
                .extract()
                .response();
    }

    /**
     * Validates response status code.
     *
     * @param response Response object
     * @param expectedStatusCode expected HTTP status code
     * @throws AssertionError if status code doesn't match
     */
    public void validateStatusCode(final Response response, final int expectedStatusCode) {
        Objects.requireNonNull(response, "Response cannot be null");
        
        final int actualStatusCode = response.getStatusCode();
        if (actualStatusCode != expectedStatusCode) {
            throw new AssertionError("Expected status code: " + expectedStatusCode + 
                    ", but got: " + actualStatusCode + 
                    ". Response body: " + response.getBody().asString());
        }
    }

    /**
     * Validates response contains specific text.
     *
     * @param response Response object
     * @param expectedText expected text in response body
     * @throws AssertionError if text is not found
     */
    public void validateResponseContains(final Response response, final String expectedText) {
        Objects.requireNonNull(response, "Response cannot be null");
        Objects.requireNonNull(expectedText, "Expected text cannot be null");
        
        final String responseBody = response.getBody().asString();
        if (!responseBody.contains(expectedText)) {
            throw new AssertionError("Response does not contain expected text: '" + expectedText + "'. " +
                    "Actual response: " + responseBody);
        }
    }

    /**
     * Validates response header value.
     *
     * @param response Response object
     * @param headerName header name
     * @param expectedValue expected header value
     * @throws AssertionError if header value doesn't match
     */
    public void validateHeader(final Response response, final String headerName, final String expectedValue) {
        Objects.requireNonNull(response, "Response cannot be null");
        Objects.requireNonNull(headerName, "Header name cannot be null");
        Objects.requireNonNull(expectedValue, "Expected value cannot be null");
        
        final String actualValue = response.getHeader(headerName);
        if (!expectedValue.equals(actualValue)) {
            throw new AssertionError("Expected header '" + headerName + "' value: '" + expectedValue + "', " +
                    "but got: '" + actualValue + "'");
        }
    }

    /**
     * Prints response details for debugging.
     *
     * @param response Response object
     */
    public void printResponse(final Response response) {
        Objects.requireNonNull(response, "Response cannot be null");
        
        System.out.println("=== API Response Details ===");
        System.out.println("Status Code: " + response.getStatusCode());
        System.out.println("Status Line: " + response.getStatusLine());
        System.out.println("Headers: " + response.getHeaders());
        System.out.println("Response Time: " + response.getTime() + " ms");
        System.out.println("Response Body: " + response.getBody().asPrettyString());
        System.out.println("============================");
    }
}