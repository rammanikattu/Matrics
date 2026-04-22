package com.example.pojo;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * POJO class for Company object in JSONPlaceholder API responses
 * Represents user's company information
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class Company {
    
    @JsonProperty("name")
    private String name;
    
    @JsonProperty("catchPhrase")
    private String catchPhrase;
    
    @JsonProperty("bs")
    private String bs;
}
