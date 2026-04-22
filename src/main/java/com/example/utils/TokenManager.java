package com.example.utils;

import java.util.HashMap;
import java.util.Map;

public class TokenManager {
    
    private static final Map<String, String> tokenStore = new HashMap<>();
    
    public static void storeToken(String userIdentifier, String token) {
        tokenStore.put(userIdentifier, token);
    }
    
    public static String getToken(String userIdentifier) {
        return tokenStore.get(userIdentifier);
    }
    
    public static boolean hasToken(String userIdentifier) {
        return tokenStore.containsKey(userIdentifier) && tokenStore.get(userIdentifier) != null;
    }
    
    public static void removeToken(String userIdentifier) {
        tokenStore.remove(userIdentifier);
    }
    
    public static void clearAllTokens() {
        tokenStore.clear();
    }
    
    public static Map<String, String> getAllTokens() {
        return new HashMap<>(tokenStore);
    }
}
