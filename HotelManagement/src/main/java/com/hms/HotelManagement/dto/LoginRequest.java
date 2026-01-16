package com.hms.HotelManagement.dto;

public class LoginRequest {

    private String username;
    private String password;

    // ✅ GETTERS & SETTERS MUST RETURN STRING

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
