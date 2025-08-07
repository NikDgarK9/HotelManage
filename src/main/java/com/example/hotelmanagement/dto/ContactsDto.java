package com.example.hotelmanagement.dto;

public class ContactsDto {
    private String phone;
    private String email;

    // Constructors, getters, and setters
    public ContactsDto() {}

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}