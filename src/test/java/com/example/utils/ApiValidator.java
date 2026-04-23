package com.example.utils;

import io.restassured.response.Response;
import org.testng.Assert;

import static org.hamcrest.Matchers.*;

public class ApiValidator {
    
    public static void validateStatusCode(Response response, int expectedStatusCode) {
        Assert.assertEquals(response.getStatusCode(), expectedStatusCode,
            String.format("Expected status code %d but got %d", expectedStatusCode, response.getStatusCode()));
    }
    
    public static void validateResponseTime(Response response, long maxTimeMs) {
        Assert.assertTrue(response.getTime() < maxTimeMs,
            String.format("Response time %d ms is greater than expected %d ms", response.getTime(), maxTimeMs));
    }
    
    public static void validateContentType(Response response, String expectedContentType) {
        String actualContentType = response.getContentType();
        Assert.assertTrue(actualContentType.contains(expectedContentType),
            String.format("Expected content type to contain %s but got %s", expectedContentType, actualContentType));
    }
    
    public static void validateResponseHeader(Response response, String headerName, String expectedValue) {
        String actualValue = response.getHeader(headerName);
        Assert.assertNotNull(actualValue, String.format("Header '%s' is missing", headerName));
        Assert.assertEquals(actualValue, expectedValue,
            String.format("Expected header '%s' value '%s' but got '%s'", headerName, expectedValue, actualValue));
    }
    
    public static void validateResponseHeaderExists(Response response, String headerName) {
        String actualValue = response.getHeader(headerName);
        Assert.assertNotNull(actualValue, String.format("Header '%s' is missing", headerName));
    }
    
    public static void validateJsonPath(Response response, String jsonPath, Object expectedValue) {
        Object actualValue = response.jsonPath().get(jsonPath);
        Assert.assertEquals(actualValue, expectedValue,
            String.format("Expected JSON path '%s' value '%s' but got '%s'", jsonPath, expectedValue, actualValue));
    }
    
    public static void validateJsonPathContains(Response response, String jsonPath, String expectedValue) {
        String actualValue = response.jsonPath().getString(jsonPath);
        Assert.assertTrue(actualValue.contains(expectedValue),
            String.format("Expected JSON path '%s' to contain '%s' but got '%s'", jsonPath, expectedValue, actualValue));
    }
    
    public static void validateJsonPathNotEmpty(Response response, String jsonPath) {
        Object actualValue = response.jsonPath().get(jsonPath);
        Assert.assertNotNull(actualValue, String.format("JSON path '%s' should not be null", jsonPath));
        Assert.assertFalse(actualValue.toString().isEmpty(), 
            String.format("JSON path '%s' should not be empty", jsonPath));
    }
    
    public static void validateJsonPathIsArray(Response response, String jsonPath) {
        Object actualValue = response.jsonPath().get(jsonPath);
        Assert.assertTrue(actualValue instanceof java.util.List,
            String.format("JSON path '%s' should be an array", jsonPath));
    }
    
    public static void validateArraySize(Response response, String jsonPath, int expectedSize) {
        java.util.List<?> actualArray = response.jsonPath().getList(jsonPath);
        Assert.assertEquals(actualArray.size(), expectedSize,
            String.format("Expected array size %d but got %d for JSON path '%s'", expectedSize, actualArray.size(), jsonPath));
    }
    
    public static void validateEmailFormat(String email) {
        Assert.assertTrue(email.matches("^[A-Za-z0-9+_.-]+@(.+)$"),
            String.format("Email '%s' is not in valid format", email));
    }
    
    public static void validateUserObject(Object user) {
        Assert.assertNotNull(user, "User object should not be null");
    }
    
    public static void validateSuccessResponse(Response response) {
        validateStatusCode(response, 200);
        validateContentType(response, "application/json");
    }
    
    public static void validateCreatedResponse(Response response) {
        validateStatusCode(response, 201);
        validateContentType(response, "application/json");
    }
    
    public static void validateNoContentResponse(Response response) {
        validateStatusCode(response, 204);
    }
    
    public static void validateNotFoundResponse(Response response) {
        validateStatusCode(response, 404);
    }
    
    public static void validateBadRequestResponse(Response response) {
        validateStatusCode(response, 400);
    }
}
