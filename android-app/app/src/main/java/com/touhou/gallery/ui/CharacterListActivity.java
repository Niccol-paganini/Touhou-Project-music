package com.touhou.gallery.ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.touhou.gallery.R;
import com.touhou.gallery.model.ApiResponse;
import com.touhou.gallery.model.CharacterItem;
import com.touhou.gallery.network.ApiClient;
import com.touhou.gallery.util.ApiError;
import com.touhou.gallery.util.SessionManager;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class CharacterListActivity extends AppCompatActivity {
    private CharacterAdapter adapter;
    private RecyclerView list;
    private ProgressBar progress;
    private View errorPanel;
    private TextView errorText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (!new SessionManager(this).isLoggedIn()) {
            openLogin();
            return;
        }
        setContentView(R.layout.activity_character_list);
        list = findViewById(R.id.rvCharacters);
        progress = findViewById(R.id.progressList);
        errorPanel = findViewById(R.id.errorPanel);
        errorText = findViewById(R.id.tvListError);
        adapter = new CharacterAdapter(item -> {
            Intent intent = new Intent(this, CharacterDetailActivity.class);
            intent.putExtra(CharacterDetailActivity.EXTRA_ID, item.getId());
            startActivity(intent);
        });
        list.setLayoutManager(new LinearLayoutManager(this));
        list.setAdapter(adapter);
        findViewById(R.id.btnProfile).setOnClickListener(view ->
                startActivity(new Intent(this, ProfileActivity.class)));
        findViewById(R.id.btnRetry).setOnClickListener(view -> load());
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (list != null) load();
    }

    private void load() {
        progress.setVisibility(View.VISIBLE);
        errorPanel.setVisibility(View.GONE);
        ApiClient.get(this).characters().enqueue(new Callback<ApiResponse<List<CharacterItem>>>() {
            @Override
            public void onResponse(Call<ApiResponse<List<CharacterItem>>> call,
                                   Response<ApiResponse<List<CharacterItem>>> response) {
                progress.setVisibility(View.GONE);
                if (response.code() == 401) {
                    new SessionManager(CharacterListActivity.this).clear();
                    openLogin();
                    return;
                }
                ApiResponse<List<CharacterItem>> body = response.body();
                if (response.isSuccessful() && body != null && body.isSuccess()) {
                    adapter.submit(body.getData());
                    list.setVisibility(View.VISIBLE);
                } else {
                    showError(ApiError.message(response));
                }
            }

            @Override
            public void onFailure(Call<ApiResponse<List<CharacterItem>>> call, Throwable throwable) {
                progress.setVisibility(View.GONE);
                showError("加载失败，请检查网络与后端服务");
            }
        });
    }

    private void showError(String message) {
        list.setVisibility(View.GONE);
        errorPanel.setVisibility(View.VISIBLE);
        errorText.setText(message);
    }

    private void openLogin() {
        Intent intent = new Intent(this, LoginActivity.class);
        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
        finish();
    }
}

