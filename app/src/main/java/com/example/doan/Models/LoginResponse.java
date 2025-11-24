package com.example.doan.Models;

import com.google.gson.annotations.SerializedName;

public class LoginResponse {

    @SerializedName("userId")
    private int userId;

    @SerializedName("username")
    private String username;

    @SerializedName("isAdmin")
    private boolean isAdmin;

    @SerializedName("token")
    private String token;

    public LoginResponse(int userId, String username, boolean isAdmin, String token) {
        this.userId = userId;
        this.username = username;
        this.isAdmin = isAdmin;
        this.token = token;
    }

    public int getUserId() {
        return userId;
    }

    public String getUsername() {
        return username;
    }

    public boolean isAdmin() {
        return isAdmin;
    }

    public String getToken() {
        return token;
    }
}