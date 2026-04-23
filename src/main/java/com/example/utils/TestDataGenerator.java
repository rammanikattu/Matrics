package com.example.utils;

import com.example.pojo.User;
import com.github.javafaker.Faker;

import java.util.Random;

public class TestDataGenerator {
    
    private static final Faker faker = new Faker();
    private static final Random random = new Random();
    
    public static User createValidUser() {
        User user = User.builder()
                .email(faker.internet().emailAddress())
                .job(faker.job().title())
                .build();
        user.setName(TestDataGenerator.generateRandomFirstName() + " " + TestDataGenerator.generateRandomLastName());
        return user;
    }
    
    public static User createUserWithSpecificData(String firstName, String lastName, String email, String job) {
        return User.builder()
                .name(firstName + " " + lastName)
                .email(email)
                .job(job)
                .build();
    }
    
    public static String generateRandomFirstName() {
        return faker.name().firstName();
    }
    
    public static String generateRandomLastName() {
        return faker.name().lastName();
    }
    
    public static User createUserForLogin() {
        return User.builder()
                .email("eve.holt@reqres.in")
                .password("cityslicka")
                .build();
    }
    
    public static User createUserForRegistration() {
        return User.builder()
                .email(faker.internet().emailAddress())
                .password(faker.internet().password(8, 16))
                .build();
    }
    
    public static User createInvalidUser() {
        return User.builder()
                .name("")
                .email("invalid-email")
                .job("")
                .build();
    }
    
    public static String generateRandomEmail() {
        return faker.internet().emailAddress();
    }
}
