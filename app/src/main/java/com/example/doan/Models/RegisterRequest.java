package com.example.doan.Models;

import com.google.gson.annotations.SerializedName;

public class RegisterRequest {
    // Các trường cần gửi lên Server khi đăng ký

    @SerializedName("username")
    private String username;

    @SerializedName("email")
    private String email;

    @SerializedName("password")
    private String password;

    public RegisterRequest(String username, String email, String password) {
        this.username = username;
        this.email = email;
        this.password = password;
    }

    // Cần có hàm tạo không tham số cho Gson
    public RegisterRequest() {}
}