package com.touhou.gallery.network;

import com.touhou.gallery.model.ApiResponse;
import com.touhou.gallery.model.AuthRequest;
import com.touhou.gallery.model.AuthResult;
import com.touhou.gallery.model.CharacterItem;
import com.touhou.gallery.model.RegisterRequest;
import com.touhou.gallery.model.UserProfile;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.DELETE;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Path;

public interface ApiService {
    @POST("api/auth/login")
    Call<ApiResponse<AuthResult>> login(@Body AuthRequest request);

    @POST("api/auth/register")
    Call<ApiResponse<AuthResult>> register(@Body RegisterRequest request);

    @GET("api/characters")
    Call<ApiResponse<List<CharacterItem>>> characters();

    @GET("api/characters/{id}")
    Call<ApiResponse<CharacterItem>> character(@Path("id") long id);

    @GET("api/characters/favorites")
    Call<ApiResponse<List<CharacterItem>>> favorites();

    @POST("api/characters/{id}/favorite")
    Call<ApiResponse<Void>> favorite(@Path("id") long id);

    @DELETE("api/characters/{id}/favorite")
    Call<ApiResponse<Void>> unfavorite(@Path("id") long id);

    @GET("api/users/me")
    Call<ApiResponse<UserProfile>> me();
}

