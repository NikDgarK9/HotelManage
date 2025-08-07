package com.example.hotelmanagement.model;

import jakarta.persistence.Embeddable;

@Embeddable
public class ArrivalTime {
    private String checkIn;
    private String checkOut;

    // Constructors, getters, and setters
    public ArrivalTime() {}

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