package com.example.pojo;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Generic POJO class for API responses
 * Used for standard API response structure
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class ApiResponse<T> {
    
    @JsonProperty("data")
    private T data;
    
    @JsonProperty("message")
    private String message;
    
    @JsonProperty("status")
    private String status;
    
    @JsonProperty("code")
    private Integer code;
    
    /**
     * Generic method to get response data
     * @return Response data of type T
     */
    public T getData() {
        return data;
    }
    
    /**
     * Check if response is successful
     * @return true if status indicates success
     */
    public boolean isSuccess() {
        return "success".equalsIgnoreCase(status) || 
               "ok".equalsIgnoreCase(status) ||
               "created".equalsIgnoreCase(status);
    }
}
