package com.touhou.gallery.ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.touhou.gallery.R;
import com.touhou.gallery.model.ApiResponse;
import com.touhou.gallery.model.CharacterItem;
import com.touhou.gallery.model.UserProfile;
import com.touhou.gallery.network.ApiClient;
import com.touhou.gallery.util.ApiError;
import com.touhou.gallery.util.SessionManager;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class ProfileActivity extends AppCompatActivity {
    private TextView nickname;
    private TextView username;
    private TextView favoriteCount;
    private ProgressBar progress;
    private CharacterAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);
        nickname = findViewById(R.id.tvNickname);
        username = findViewById(R.id.tvUsername);
        favoriteCount = findViewById(R.id.tvFavoriteCount);
        progress = findViewById(R.id.progressProfile);
        RecyclerView favorites = findViewById(R.id.rvFavorites);
        adapter = new CharacterAdapter(item -> {
            Intent intent = new Intent(this, CharacterDetailActivity.class);
            intent.putExtra(CharacterDetailActivity.EXTRA_ID, item.getId());
            startActivity(intent);
        });
        favorites.setLayoutManager(new LinearLayoutManager(this));
        favorites.setAdapter(adapter);
        findViewById(R.id.btnLogout).setOnClickListener(view -> logout());
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadProfile();
        loadFavorites();
    }

    private void loadProfile() {
        progress.setVisibility(View.VISIBLE);
        ApiClient.get(this).me().enqueue(new Callback<ApiResponse<UserProfile>>() {
            @Override
            public void onResponse(Call<ApiResponse<UserProfile>> call,
                                   Response<ApiResponse<UserProfile>> response) {
                progress.setVisibility(View.GONE);
                ApiResponse<UserProfile> body = response.body();
                if (response.isSuccessful() && body != null && body.getData() != null) {
                    UserProfile profile = body.getData();
                    nickname.setText(profile.getNickname());
                    username.setText("账号：" + profile.getUsername());
                    favoriteCount.setText("已收藏 " + profile.getFavoriteCount() + " 位人物");
                } else if (response.code() == 401) {
                    logout();
                } else {
                    Toast.makeText(ProfileActivity.this,
                            ApiError.message(response), Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<ApiResponse<UserProfile>> call, Throwable throwable) {
                progress.setVisibility(View.GONE);
                Toast.makeText(ProfileActivity.this,
                        "个人信息加载失败", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void loadFavorites() {
        ApiClient.get(this).favorites().enqueue(new Callback<ApiResponse<List<CharacterItem>>>() {
            @Override
            public void onResponse(Call<ApiResponse<List<CharacterItem>>> call,
                                   Response<ApiResponse<List<CharacterItem>>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    adapter.submit(response.body().getData());
                }
            }

            @Override
            public void onFailure(Call<ApiResponse<List<CharacterItem>>> call, Throwable throwable) {
                // The profile remains useful even if the secondary favorites request fails.
            }
        });
    }

    private void logout() {
        new SessionManager(this).clear();
        Intent intent = new Intent(this, LoginActivity.class);
        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
        finish();
    }
}

