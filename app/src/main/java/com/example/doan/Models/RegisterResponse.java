package com.example.doan.Models;

public class RegisterResponse {
    // Các trường Server trả về sau khi đăng ký thành công

    private boolean success;
    private String message;

    public RegisterResponse() {}

    public RegisterResponse(boolean success, String message) {
        this.success = success;
        this.message = message;
    }

    public boolean isSuccess() {
        return success;
    }

    public String getMessage() {
        return message;
    }
}