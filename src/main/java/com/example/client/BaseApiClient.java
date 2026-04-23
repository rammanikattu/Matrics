package com.example.client;

import com.example.config.ApiConfig;
import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.filter.log.RequestLoggingFilter;
import io.restassured.filter.log.ResponseLoggingFilter;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import static io.restassured.RestAssured.given;

public class BaseApiClient {
    
    protected static final Logger logger = LoggerFactory.getLogger(BaseApiClient.class);
    
    protected RequestSpecification requestSpec;
    protected ResponseSpecification responseSpec;
    
    public BaseApiClient() {
        setupRequestSpecification();
        setupResponseSpecification();
    }
    
    private void setupRequestSpecification() {
        RequestSpecBuilder builder = new RequestSpecBuilder()
                .setBaseUri(ApiConfig.BASE_URL)
                .setContentType(ContentType.JSON)
                .setAccept(ContentType.JSON)
                .addHeader("User-Agent", "Rest-Assured-Framework");
        
        // Only add API key if it's configured (not empty or placeholder)
        if (ApiConfig.API_KEY != null && 
            !ApiConfig.API_KEY.equals("YOUR_API_KEY_HERE") && 
            !ApiConfig.API_KEY.isEmpty()) {
            builder.addHeader(ApiConfig.API_KEY_HEADER, ApiConfig.API_KEY);
        }
        
        requestSpec = builder
                .addFilter(new RequestLoggingFilter())
                .addFilter(new ResponseLoggingFilter())
                .build();
    }
    
    private void setupResponseSpecification() {
        responseSpec = new ResponseSpecBuilder()
                .expectContentType(ContentType.JSON)
                .expectStatusCode(200)
                .expectResponseTime(org.hamcrest.Matchers.lessThan((long)ApiConfig.DEFAULT_TIMEOUT))
                .build();
    }
    
    protected ResponseSpecification getFlexibleResponseSpecification() {
        return new ResponseSpecBuilder()
                .expectStatusCode(org.hamcrest.Matchers.anyOf(
                    org.hamcrest.Matchers.is(200),
                    org.hamcrest.Matchers.is(201),
                    org.hamcrest.Matchers.is(204)
                ))
                .build();
    }
    
    protected RequestSpecification getRequestSpecification() {
        return given().spec(requestSpec);
    }
    
    protected ResponseSpecification getResponseSpecification() {
        return responseSpec;
    }
    
    protected void logRequestDetails(String method, String endpoint, Object payload) {
        logger.info("=== API Request Details ===");
        logger.info("Method: {}", method);
        logger.info("Endpoint: {}", endpoint);
        logger.info("Payload: {}", payload != null ? payload.toString() : "No payload");
        logger.info("===========================");
    }
    
    protected void logResponseDetails(int statusCode, String responseBody) {
        logger.info("=== API Response Details ===");
        logger.info("Status Code: {}", statusCode);
        logger.info("Response Body: {}", responseBody);
        logger.info("============================");
    }
}
