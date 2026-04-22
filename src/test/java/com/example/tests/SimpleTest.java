package com.example.tests;

import com.example.client.UserApiClient;
import com.example.pojo.User;
import org.testng.Assert;
import org.testng.annotations.Test;

public class SimpleTest {
    
    private UserApiClient userApiClient;
    
    public SimpleTest() {
        userApiClient = new UserApiClient();
    }
    
    @Test
    public void testSimpleGet() {
        User user = userApiClient.getUserById(2);
        Assert.assertNotNull(user, "User should not be null");
        System.out.println("User retrieved: " + user.getName());
    }
}
