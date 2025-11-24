package com.example.doan.Network;

import com.example.doan.Models.LoginRequest;
import com.example.doan.Models.LoginResponse;
import com.example.doan.Models.Order;
import com.example.doan.Models.Product;
import com.example.doan.Models.Store;
// Sửa lỗi: Thêm các imports cho POJO Đăng ký
import com.example.doan.Models.RegisterRequest;
import com.example.doan.Models.RegisterResponse;

import java.util.List;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Multipart;
import retrofit2.http.Part;
import retrofit2.http.Query;

public interface ApiService {

    @GET("stores")
    Call<List<Store>> getStores();

    @GET("orders")
    Call<List<Order>> getOrders(@Query("userId") int userId);

    @Multipart
    @POST("products")
    Call<Product> addProduct(
            @Part MultipartBody.Part image,
            @Part("name") RequestBody name,
            @Part("price") RequestBody price,
            @Part("description") RequestBody description,
            @Part("category") RequestBody category
    );

    @GET("products")
    Call<List<Product>> getProducts();

    @POST("auth/login")
    Call<LoginResponse> login(@Body LoginRequest request);

    @POST("auth/logout")
    Call<Void> logout();

    @POST("auth/register")
    Call<RegisterResponse> register(@Body RegisterRequest request);
}