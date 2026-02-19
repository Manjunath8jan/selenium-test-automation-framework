package com.example.utils;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/**
 * JsonDataReader utility class for parsing JSON files and providing data-driven testing capabilities.
 * This class supports reading test data from JSON files and fetching data sets by specific keys or identifiers.
 * Implements singleton pattern to ensure efficient resource utilization.
 */
public final class JsonDataReader {
    private static final String TEST_DATA_PATH = "testdata/";
    private static JsonDataReader instance;
    private final ObjectMapper objectMapper;

    /**
     * Private constructor to prevent direct instantiation.
     * Initializes ObjectMapper for JSON processing.
     */
    private JsonDataReader() {
        this.objectMapper = new ObjectMapper();
    }

    /**
     * Returns the singleton instance of JsonDataReader.
     * Thread-safe implementation using double-checked locking pattern.
     *
     * @return JsonDataReader instance
     */
    public static JsonDataReader getInstance() {
        if (instance == null) {
            synchronized (JsonDataReader.class) {
                if (instance == null) {
                    instance = new JsonDataReader();
                }
            }
        }
        return instance;
    }

    /**
     * Reads and parses JSON file from test data directory.
     *
     * @param fileName JSON file name (without path)
     * @return JsonNode representing the parsed JSON
     * @throws RuntimeException if file cannot be read or parsed
     */
    public JsonNode readJsonFile(final String fileName) {
        Objects.requireNonNull(fileName, "File name cannot be null");
        
        final String filePath = TEST_DATA_PATH + fileName;
        
        try (InputStream inputStream = getClass().getClassLoader().getResourceAsStream(filePath)) {
            if (inputStream == null) {
                throw new RuntimeException("JSON file not found: " + filePath);
            }
            return objectMapper.readTree(inputStream);
        } catch (IOException e) {
            throw new RuntimeException("Failed to read JSON file: " + filePath, e);
        }
    }

    /**
     * Gets test data by key from JSON file.
     *
     * @param fileName JSON file name
     * @param key data key to retrieve
     * @return JsonNode containing the requested data
     * @throws IllegalArgumentException if key is not found
     */
    public JsonNode getTestData(final String fileName, final String key) {
        Objects.requireNonNull(key, "Data key cannot be null");
        
        final JsonNode rootNode = readJsonFile(fileName);
        final JsonNode dataNode = rootNode.get(key);
        
        if (dataNode == null) {
            throw new IllegalArgumentException("Key not found in JSON file: " + key);
        }
        
        return dataNode;
    }

    /**
     * Gets test data as Map from JSON file by key.
     *
     * @param fileName JSON file name
     * @param key data key to retrieve
     * @return Map containing the requested data
     */
    public Map<String, Object> getTestDataAsMap(final String fileName, final String key) {
        final JsonNode dataNode = getTestData(fileName, key);
        
        try {
            return objectMapper.convertValue(dataNode, new TypeReference<Map<String, Object>>() {});
        } catch (Exception e) {
            throw new RuntimeException("Failed to convert JSON data to Map for key: " + key, e);
        }
    }

    /**
     * Gets test data as List from JSON file by key.
     *
     * @param fileName JSON file name
     * @param key data key to retrieve
     * @return List containing the requested data
     */
    public List<Map<String, Object>> getTestDataAsList(final String fileName, final String key) {
        final JsonNode dataNode = getTestData(fileName, key);
        
        try {
            return objectMapper.convertValue(dataNode, new TypeReference<List<Map<String, Object>>>() {});
        } catch (Exception e) {
            throw new RuntimeException("Failed to convert JSON data to List for key: " + key, e);
        }
    }

    /**
     * Gets string value from JSON data.
     *
     * @param fileName JSON file name
     * @param key data key
     * @param field field name within the data
     * @return string value
     */
    public String getStringValue(final String fileName, final String key, final String field) {
        Objects.requireNonNull(field, "Field name cannot be null");
        
        final JsonNode dataNode = getTestData(fileName, key);
        final JsonNode fieldNode = dataNode.get(field);
        
        if (fieldNode == null) {
            throw new IllegalArgumentException("Field not found: " + field + " in key: " + key);
        }
        
        return fieldNode.asText();
    }

    /**
     * Gets integer value from JSON data.
     *
     * @param fileName JSON file name
     * @param key data key
     * @param field field name within the data
     * @return integer value
     */
    public int getIntValue(final String fileName, final String key, final String field) {
        Objects.requireNonNull(field, "Field name cannot be null");
        
        final JsonNode dataNode = getTestData(fileName, key);
        final JsonNode fieldNode = dataNode.get(field);
        
        if (fieldNode == null) {
            throw new IllegalArgumentException("Field not found: " + field + " in key: " + key);
        }
        
        return fieldNode.asInt();
    }

    /**
     * Gets boolean value from JSON data.
     *
     * @param fileName JSON file name
     * @param key data key
     * @param field field name within the data
     * @return boolean value
     */
    public boolean getBooleanValue(final String fileName, final String key, final String field) {
        Objects.requireNonNull(field, "Field name cannot be null");
        
        final JsonNode dataNode = getTestData(fileName, key);
        final JsonNode fieldNode = dataNode.get(field);
        
        if (fieldNode == null) {
            throw new IllegalArgumentException("Field not found: " + field + " in key: " + key);
        }
        
        return fieldNode.asBoolean();
    }

    /**
     * Gets all test data from JSON file as Map.
     *
     * @param fileName JSON file name
     * @return Map containing all data from the file
     */
    public Map<String, Object> getAllTestData(final String fileName) {
        final JsonNode rootNode = readJsonFile(fileName);
        
        try {
            return objectMapper.convertValue(rootNode, new TypeReference<Map<String, Object>>() {});
        } catch (Exception e) {
            throw new RuntimeException("Failed to convert JSON file to Map: " + fileName, e);
        }
    }

    /**
     * Checks if a key exists in the JSON file.
     *
     * @param fileName JSON file name
     * @param key key to check
     * @return true if key exists, false otherwise
     */
    public boolean hasKey(final String fileName, final String key) {
        Objects.requireNonNull(key, "Key cannot be null");
        
        try {
            final JsonNode rootNode = readJsonFile(fileName);
            return rootNode.has(key);
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Gets test data for specific test case from a data set.
     * Useful for data-driven testing with multiple test cases.
     *
     * @param fileName JSON file name
     * @param dataSetKey key for the data set
     * @param testCaseIndex index of the test case (0-based)
     * @return Map containing test case data
     */
    public Map<String, Object> getTestCaseData(final String fileName, final String dataSetKey, final int testCaseIndex) {
        final List<Map<String, Object>> dataSet = getTestDataAsList(fileName, dataSetKey);
        
        if (testCaseIndex < 0 || testCaseIndex >= dataSet.size()) {
            throw new IndexOutOfBoundsException("Test case index out of bounds: " + testCaseIndex + 
                ". Available test cases: " + dataSet.size());
        }
        
        return dataSet.get(testCaseIndex);
    }

    /**
     * Gets the number of test cases in a data set.
     *
     * @param fileName JSON file name
     * @param dataSetKey key for the data set
     * @return number of test cases
     */
    public int getTestCaseCount(final String fileName, final String dataSetKey) {
        final List<Map<String, Object>> dataSet = getTestDataAsList(fileName, dataSetKey);
        return dataSet.size();
    }
}