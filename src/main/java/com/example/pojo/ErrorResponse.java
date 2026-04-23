package com.example.pojo;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * POJO class for API error responses
 * Used for standardized error handling
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class ErrorResponse {
    
    @JsonProperty("error")
    private String error;
    
    @JsonProperty("message")
    private String message;
    
    @JsonProperty("code")
    private Integer code;
    
    @JsonProperty("status")
    private String status;
    
    @JsonProperty("path")
    private String path;
    
    @JsonProperty("timestamp")
    private String timestamp;
    
    /**
     * Check if this is a client error (4xx)
     * @return true if client error
     */
    public boolean isClientError() {
        return code != null && code >= 400 && code < 500;
    }
    
    /**
     * Check if this is a server error (5xx)
     * @return true if server error
     */
    public boolean isServerError() {
        return code != null && code >= 500 && code < 600;
    }
    
    /**
     * Get formatted error message
     * @return Complete error description
     */
    public String getFullErrorMessage() {
        return String.format("Error %d: %s - %s", code, error, message);
    }
}
