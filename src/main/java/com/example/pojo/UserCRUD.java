package com.example.pojo;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.HashMap;
import java.util.Map;

/**
 * User CRUD Operations POJO
 * Provides standard CRUD (Create, Read, Update, Delete) operations for User entity
 * Works with JSONPlaceholder API structure
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class UserCRUD {
    
    @JsonProperty("id")
    private Integer id;
    
    @JsonProperty("name")
    private String name;
    
    @JsonProperty("email")
    private String email;
    
    @JsonProperty("username")
    private String username;
    
    @JsonProperty("phone")
    private String phone;
    
    @JsonProperty("website")
    private String website;
    
    @JsonProperty("address")
    private Address address;
    
    @JsonProperty("company")
    private Company company;
    
    /**
     * Create User operation
     * @return User object ready for POST request
     */
    public static UserCRUD create(String name, String email, String job) {
        return UserCRUD.builder()
            .name(name)
            .email(email)
            .username(name.toLowerCase().replace(" ", "."))
            .phone(generateRandomPhone())
            .website(generateWebsite(name))
            .address(createSampleAddress())
            .company(createSampleCompany())
            .build();
    }
    
    /**
     * Read User operation
     * @return User object ready for GET response
     */
    public static UserCRUD read(Integer id, String name, String email, String username, 
                              String phone, String website, Address address, Company company) {
        return UserCRUD.builder()
                .id(id)
                .name(name)
                .email(email)
                .username(username)
                .phone(phone)
                .website(website)
                .address(address)
                .company(company)
                .build();
    }
    
    /**
     * Update User operation
     * @return User object ready for PUT/PATCH request
     */
    public static UserCRUD update(Integer id, String name, String email, String job) {
        return UserCRUD.builder()
                .id(id)
                .name(name)
                .email(email)
                .username(name.toLowerCase().replace(" ", "."))
                .phone(generateRandomPhone())
                .website(generateWebsite(name))
                .address(createSampleAddress())
                .company(createSampleCompany())
                .build();
    }
    
    /**
     * Delete User operation
     * @return User object ready for DELETE request
     */
    public static UserCRUD delete(Integer id) {
        return UserCRUD.builder()
                .id(id)
                .name("User to be deleted")
                .email("deleted@example.com")
                .username("deleted.user")
                .build();
    }
    
    /**
     * Get User for POST request (Create)
     * @return Map suitable for JSONPlaceholder POST
     */
    public Map<String, Object> getPostData() {
        Map<String, Object> data = new HashMap<>();
        data.put("name", this.name);
        data.put("email", this.email);
        data.put("username", this.username);
        return data;
    }
    
    /**
     * Get User for PUT/PATCH request (Update)
     * @return Map suitable for JSONPlaceholder PUT/PATCH
     */
    public Map<String, Object> getPutData() {
        Map<String, Object> data = new HashMap<>();
        data.put("name", this.name);
        data.put("email", this.email);
        return data;
    }
    
    /**
     * Get User for GET request (Read)
     * @return Map suitable for query parameters
     */
    public Map<String, Object> getQueryParams() {
        Map<String, Object> params = new HashMap<>();
        if (this.id != null) {
            params.put("id", this.id.toString());
        }
        if (this.name != null) {
            params.put("name", this.name);
        }
        if (this.email != null) {
            params.put("email", this.email);
        }
        return params;
    }
    
    /**
     * Check if user is valid for operations
     * @return true if user has required fields
     */
    public boolean isValid() {
        return this.name != null && !this.name.trim().isEmpty() &&
               this.email != null && this.email.contains("@");
    }
    
    /**
     * Get display name for user
     * @return Formatted display name
     */
    public String getDisplayName() {
        return this.username != null ? this.username : this.name;
    }
    
    /**
     * Get user summary
     * @return Brief user summary
     */
    public String getSummary() {
        return String.format("User: %s (%s)", 
                         this.name, 
                         this.email);
    }
    
    // Helper methods
    private static String generateRandomPhone() {
        return String.format("010-%03d-%04d", 
                          (int)(Math.random() * 900) + 100, 
                          (int)(Math.random() * 9000) + 1000);
    }
    
    private static String generateWebsite(String name) {
        return String.format("https://%s.com", 
                         name.toLowerCase().replace(" ", "").replace(".", ""));
    }
    
    private static Address createSampleAddress() {
        return Address.builder()
                .street("123 Main St")
                .city("New York")
                .zipcode("10001")
                .geo(Geo.builder()
                        .lat("40.7128")
                        .lng("-74.0060")
                        .build())
                .build();
    }
    
    private static Company createSampleCompany() {
        return Company.builder()
                .name("Tech Corp")
                .catchPhrase("Innovating tomorrow")
                .bs("synergize scalable solutions")
                .build();
    }
}
