package com.example.pojo;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * POJO class for Post object in JSONPlaceholder API responses
 * Represents a blog post or user post
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class Post {
    
    @JsonProperty("id")
    private Integer id;
    
    @JsonProperty("userId")
    private Integer userId;
    
    @JsonProperty("title")
    private String title;
    
    @JsonProperty("body")
    private String body;
    
    /**
     * Check if post belongs to a specific user
     * @param userId User ID to check
     * @return true if post belongs to user
     */
    public boolean belongsToUser(Integer userId) {
        return this.userId != null && this.userId.equals(userId);
    }
    
    /**
     * Get post summary
     * @return First 50 characters of title
     */
    public String getSummary() {
        if (title == null || title.length() <= 50) {
            return title;
        }
        return title.substring(0, 47) + "...";
    }
}
