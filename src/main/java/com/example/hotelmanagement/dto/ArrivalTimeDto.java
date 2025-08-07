package com.example.hotelmanagement.dto;

public class ArrivalTimeDto {
    private String checkIn;
    private String checkOut;

    // Constructors, getters, and setters
    public ArrivalTimeDto() {}

    public String getCheckIn() {
        return checkIn;
    }

    public void setCheckIn(String checkIn) {
        this.checkIn = checkIn;
    }

    public String getCheckOut() {
        return checkOut;
    }

    public void setCheckOut(String checkOut) {
        this.checkOut = checkOut;
    }
}