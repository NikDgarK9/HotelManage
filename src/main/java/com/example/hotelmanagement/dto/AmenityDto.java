package com.example.hotelmanagement.dto;

import java.util.List;

public class AmenityDto {
    private List<String> amenities;

    // Constructors, getters, and setters
    public AmenityDto() {}

    public List<String> getAmenities() {
        return amenities;
    }

    public void setAmenities(List<String> amenities) {
        this.amenities = amenities;
    }
}