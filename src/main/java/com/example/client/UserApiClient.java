package com.example.client;

import com.example.config.ApiConfig;
import com.example.pojo.User;
import com.example.pojo.UserListResponse;
import io.restassured.response.Response;

import java.util.List;
import java.util.Map;

import static io.restassured.RestAssured.given;

public class UserApiClient extends BaseApiClient {
    
    public UserListResponse getAllUsers() {
        logRequestDetails("GET", ApiConfig.USERS_ENDPOINT, null);
        
        Response response = getRequestSpecification()
                .when()
                .get(ApiConfig.USERS_ENDPOINT)
                .then()
                .spec(getResponseSpecification())
                .extract()
                .response();
        
        logResponseDetails(response.getStatusCode(), response.asString());
        
        // JSONPlaceholder returns array, so we need to convert it
        User[] users = response.as(User[].class);
        UserListResponse userListResponse = new UserListResponse();
        userListResponse.setData(List.of(users));
        return userListResponse;
    }
    
    public User getUserById(int userId) {
        logRequestDetails("GET", ApiConfig.USERS_ENDPOINT + "/" + userId, null);
        
        Response response = getRequestSpecification()
                .pathParam("userId", userId)
                .when()
                .get(ApiConfig.USERS_ENDPOINT + "/{userId}")
                .then()
                .spec(getResponseSpecification())
                .extract()
                .response();
        
        logResponseDetails(response.getStatusCode(), response.asString());
        return response.as(User.class);
    }
    
    public User createUser(User user) {
        logRequestDetails("POST", ApiConfig.USERS_ENDPOINT, user);
        
        Response response = getRequestSpecification()
                .body(user)
                .when()
                .post(ApiConfig.USERS_ENDPOINT)
                .then()
                .spec(getResponseSpecification())
                .extract()
                .response();
        
        logResponseDetails(response.getStatusCode(), response.asString());
        return response.as(User.class);
    }
    
    public User updateUser(int userId, User user) {
        logRequestDetails("PUT", ApiConfig.USERS_ENDPOINT + "/" + userId, user);
        
        Response response = getRequestSpecification()
                .pathParam("userId", userId)
                .body(user)
                .when()
                .put(ApiConfig.USERS_ENDPOINT + "/{userId}")
                .then()
                .spec(getFlexibleResponseSpecification())
                .extract()
                .response();
        
        logResponseDetails(response.getStatusCode(), response.asString());
        return response.as(User.class);
    }
    
    public User patchUser(int userId, Map<String, Object> updates) {
        logRequestDetails("PATCH", ApiConfig.USERS_ENDPOINT + "/" + userId, updates);
        
        Response response = getRequestSpecification()
                .pathParam("userId", userId)
                .body(updates)
                .when()
                .patch(ApiConfig.USERS_ENDPOINT + "/{userId}")
                .then()
                .spec(getResponseSpecification())
                .extract()
                .response();
        
        logResponseDetails(response.getStatusCode(), response.asString());
        return response.as(User.class);
    }
    
    public void deleteUser(int userId) {
        logRequestDetails("DELETE", ApiConfig.USERS_ENDPOINT + "/" + userId, null);
        
        Response response = getRequestSpecification()
                .pathParam("userId", userId)
                .when()
                .delete(ApiConfig.USERS_ENDPOINT + "/{userId}")
                .then()
                .spec(getResponseSpecification())
                .extract()
                .response();
        
        logResponseDetails(response.getStatusCode(), response.asString());
    }
    
    // Helper method to get raw response for testing
    public Response getRawResponse(String method, String endpoint, Object body) {
        logRequestDetails(method, endpoint, body);
        
        Response response = given()
                .spec(getRequestSpecification())
                .body(body)
                .when()
                .request(method, endpoint)
                .then()
                .spec(getResponseSpecification())
                .extract()
                .response();
        
        logResponseDetails(response.getStatusCode(), response.asString());
        return response;
    }
}
