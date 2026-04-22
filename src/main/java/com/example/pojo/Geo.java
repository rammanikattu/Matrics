package com.example.pojo;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * POJO class for Geo object in JSONPlaceholder API responses
 * Represents geographical coordinates for user's address
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class Geo {
    
    @JsonProperty("lat")
    private String lat;
    
    @JsonProperty("lng")
    private String lng;
}
