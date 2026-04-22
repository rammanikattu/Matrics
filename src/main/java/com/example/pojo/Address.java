package com.example.pojo;

import com.example.pojo.Geo;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * POJO class for Address object in JSONPlaceholder API responses
 * Represents user's address information
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class Address {
    
    @JsonProperty("street")
    private String street;
    
    @JsonProperty("suite")
    private String suite;
    
    @JsonProperty("city")
    private String city;
    
    @JsonProperty("zipcode")
    private String zipcode;
    
    @JsonProperty("geo")
    private Geo geo;
}
