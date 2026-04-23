package com.example.config;

public class ApiConfig {
    
    // JSONPlaceholder API - Free dummy API without authentication
    public static final String BASE_URL = "https://jsonplaceholder.typicode.com";
    public static final String USERS_ENDPOINT = "/users";
    public static final String POSTS_ENDPOINT = "/posts";
    public static final String COMMENTS_ENDPOINT = "/comments";
    public static final String ALBUMS_ENDPOINT = "/albums";
    public static final String PHOTOS_ENDPOINT = "/photos";
    public static final String TODOS_ENDPOINT = "/todos";
    
    // No API key required for JSONPlaceholder
    public static final String API_KEY_HEADER = "";
    public static final String API_KEY = "";
    
    public static final int DEFAULT_TIMEOUT = 10000;
    public static final String CONTENT_TYPE = "application/json";
    public static final String ACCEPT_HEADER = "application/json";
    
    public static final String SUCCESS_STATUS_CODE = "200";
    public static final String CREATED_STATUS_CODE = "201";
    public static final String NO_CONTENT_STATUS_CODE = "204";
    public static final String BAD_REQUEST_STATUS_CODE = "400";
    public static final String UNAUTHORIZED_STATUS_CODE = "401";
    public static final String NOT_FOUND_STATUS_CODE = "404";
    public static final String INTERNAL_SERVER_ERROR = "500";
}
