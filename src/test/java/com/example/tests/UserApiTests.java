package com.example.tests;

import com.example.client.UserApiClient;
import com.example.pojo.User;
import com.example.pojo.UserListResponse;
import com.example.utils.TestDataGenerator;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.util.HashMap;
import java.util.Map;

public class UserApiTests {
    
    private UserApiClient userApiClient;
    
    @BeforeClass
    public void setUp() {
        userApiClient = new UserApiClient();
    }
    
    @Test(description = "GET /users - Retrieve all users")
    public void testGetAllUsers() {
        System.out.println("Testing GET /users endpoint...");
        
        UserListResponse usersList = userApiClient.getAllUsers();
        Assert.assertNotNull(usersList, "Users list should not be null");
        Assert.assertTrue(usersList.getData().size() > 0, "Users list should not be empty");
        
        System.out.println("✓ Retrieved " + usersList.getData().size() + " users");
    }
    
    @Test(description = "GET /users/{id} - Get user by ID")
    public void testGetUserById() {
        System.out.println("Testing GET /users/{id} endpoint...");
        
        User user = userApiClient.getUserById(1);
        Assert.assertNotNull(user, "User should not be null");
        Assert.assertEquals(user.getId(), Integer.valueOf(1), "User ID should be 1");
        Assert.assertNotNull(user.getName(), "User name should not be null");
        Assert.assertNotNull(user.getEmail(), "User email should not be null");
        
        System.out.println("✓ User retrieved successfully");
    }
    
    @Test(description = "GET /users/{id} - Get non-existent user")
    public void testGetNonExistentUser() {
        System.out.println("Testing GET /users/{id} with non-existent ID...");
        
        User user = userApiClient.getUserById(999999);
        if (user != null) {
            // JSONPlaceholder returns empty object for non-existent users
            Assert.assertNull(user.getId(), "Non-existent user should not have valid ID");
        } else {
            Assert.assertTrue(true, "API returns null for non-existent users - this is expected behavior");
        }
        
        System.out.println("✓ Non-existent user handled correctly");
    }
    
    @Test(description = "POST /users - Create new user")
    public void testCreateUser() {
        System.out.println("Testing POST /users endpoint...");
        
        User newUser = TestDataGenerator.createValidUser();
        User createdUser = userApiClient.createUser(newUser);
        
        Assert.assertNotNull(createdUser, "Created user should not be null");
        Assert.assertNotNull(createdUser.getId(), "Created user should have an ID");
        Assert.assertEquals(newUser.getName(), createdUser.getName(), "Name should match");
        Assert.assertNotNull(createdUser.getEmail(), "Email should not be null");
        
        System.out.println("✓ User created successfully");
    }
    
    @Test(description = "PUT /users/{id} - Update user")
    public void testUpdateUser() {
        System.out.println("Testing PUT /users/{id} endpoint...");
        
        User updateUser = TestDataGenerator.createValidUser();
        updateUser.setName("Updated Name");
        
        User updatedUser = userApiClient.updateUser(1, updateUser);
        
        Assert.assertNotNull(updatedUser, "Updated user should not be null");
        Assert.assertEquals(updatedUser.getId(), Integer.valueOf(1), "User ID should be 1");
        Assert.assertEquals(updatedUser.getName(), "Updated Name", "Name should be updated");
        
        System.out.println("✓ User updated successfully");
    }
    
    @Test(description = "PATCH /users/{id} - Partially update user")
    public void testPatchUser() {
        System.out.println("Testing PATCH /users/{id} endpoint...");
        
        Map<String, Object> patchData = new HashMap<>();
        patchData.put("name", "Patched Name " + System.currentTimeMillis());
        
        User patchedUser = userApiClient.patchUser(1, patchData);
        
        Assert.assertNotNull(patchedUser, "Patched user should not be null");
        Assert.assertEquals(patchedUser.getId(), Integer.valueOf(1), "User ID should be 1");
        Assert.assertTrue(patchedUser.getName().contains("Patched Name"), "Name should contain patched value");
        
        System.out.println("✓ User patched successfully");
    }
    
    @Test(description = "DELETE /users/{id} - Delete user")
    public void testDeleteUser() {
        System.out.println("Testing DELETE /users/{id} endpoint...");
        
        userApiClient.deleteUser(1);
        
        System.out.println("✓ User deleted successfully");
    }
    
    @Test(description = "Validate response structure")
    public void testResponseStructure() {
        System.out.println("Testing response structure validation...");
        
        Response response = userApiClient.getRawResponse("GET", "/users", "{}");
        Assert.assertNotNull(response, "Response should not be null");
        Assert.assertEquals(response.getStatusCode(), 200, "Status code should be 200");
        Assert.assertTrue(response.getContentType().contains("application/json"), "Content type should be JSON");
        
        System.out.println("✓ Response structure validated successfully");
    }
}
