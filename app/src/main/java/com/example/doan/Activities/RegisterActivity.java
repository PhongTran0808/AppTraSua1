package com.example.doan.Activities;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull; // Sửa lỗi: Import cho @NonNull
import androidx.appcompat.app.AppCompatActivity;

// --- IMPORTS BỔ SUNG ĐỂ KHẮC PHỤC LỖI ---
import com.example.doan.Models.RegisterRequest;
import com.example.doan.Models.RegisterResponse;
import com.example.doan.Network.RetrofitClient; // Sửa lỗi: RetrofitClient
import com.example.doan.R; // Sửa lỗi: R.layout và R.id

import retrofit2.Call; // Sửa lỗi: Call
import retrofit2.Callback; // Sửa lỗi: Callback
import retrofit2.Response; // Sửa lỗi: Response

public class RegisterActivity extends AppCompatActivity {

    private static final String TAG = "RegisterActivity";

    private EditText usernameInput, passwordInput, confirmPasswordInput, emailInput;
    private Button registerButton;
    private TextView loginLink;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        // 1. Ánh xạ Views (ĐỒNG BỘ 100% VỚI XML)
        usernameInput = findViewById(R.id.input_reg_username);
        passwordInput = findViewById(R.id.input_reg_password);
        confirmPasswordInput = findViewById(R.id.input_reg_confirm_password);
        emailInput = findViewById(R.id.input_reg_email);
        registerButton = findViewById(R.id.btn_register_submit);
        loginLink = findViewById(R.id.text_login_link);


        registerButton.setOnClickListener(v -> attemptRegister());
        loginLink.setOnClickListener(v -> finish());
    }

    private void attemptRegister() {
        String username = usernameInput.getText().toString().trim();
        String password = passwordInput.getText().toString().trim();
        String confirmPassword = confirmPasswordInput.getText().toString().trim();
        String email = emailInput.getText().toString().trim();

        if (!password.equals(confirmPassword)) {
            Toast.makeText(this, "Mật khẩu xác nhận không khớp.", Toast.LENGTH_SHORT).show();
            return;
        }


        RegisterRequest registerRequest = new RegisterRequest(username, email, password);

        // Lỗi RetrofitClient, RegisterRequest, RegisterResponse đã được sửa
        RetrofitClient.getInstance().getApiService().register(registerRequest).enqueue(new Callback<RegisterResponse>() {
            @Override
            public void onResponse(@NonNull Call<RegisterResponse> call, @NonNull Response<RegisterResponse> response) {
                if (response.isSuccessful()) {
                    Toast.makeText(RegisterActivity.this, "Đăng ký thành công! Vui lòng đăng nhập.", Toast.LENGTH_LONG).show();
                    finish();
                } else {
                    Toast.makeText(RegisterActivity.this, "Đăng ký thất bại. Lỗi Server.", Toast.LENGTH_LONG).show();
                    Log.e(TAG, "Register failed, Code: " + response.code());
                }
            }

            @Override
            public void onFailure(@NonNull Call<RegisterResponse> call, @NonNull Throwable t) {
                Toast.makeText(RegisterActivity.this, "Không thể kết nối Server để đăng ký.", Toast.LENGTH_LONG).show();
                Log.e(TAG, "Lỗi kết nối: " + t.getMessage());
            }
        });
    }
}