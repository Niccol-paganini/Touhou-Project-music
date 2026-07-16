package com.touhou.gallery.ui;

import android.media.AudioAttributes;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.bumptech.glide.Glide;
import com.touhou.gallery.R;
import com.touhou.gallery.model.ApiResponse;
import com.touhou.gallery.model.CharacterItem;
import com.touhou.gallery.network.ApiClient;
import com.touhou.gallery.util.ApiError;
import com.touhou.gallery.util.MediaUrl;

import java.io.IOException;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class CharacterDetailActivity extends AppCompatActivity {
    public static final String EXTRA_ID = "character_id";

    private long characterId;
    private CharacterItem item;
    private ImageView image;
    private TextView name;
    private TextView title;
    private TextView description;
    private Button play;
    private Button favorite;
    private ProgressBar progress;
    private MediaPlayer mediaPlayer;
    private boolean audioPrepared;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_character_detail);
        characterId = getIntent().getLongExtra(EXTRA_ID, -1);
        if (characterId < 0) {
            finish();
            return;
        }
        image = findViewById(R.id.ivDetail);
        name = findViewById(R.id.tvDetailName);
        title = findViewById(R.id.tvDetailTitle);
        description = findViewById(R.id.tvDescription);
        play = findViewById(R.id.btnPlay);
        favorite = findViewById(R.id.btnFavorite);
        progress = findViewById(R.id.progressDetail);
        play.setEnabled(false);
        favorite.setEnabled(false);
        play.setOnClickListener(view -> toggleAudio());
        favorite.setOnClickListener(view -> toggleFavorite());
        load();
    }

    private void load() {
        progress.setVisibility(View.VISIBLE);
        ApiClient.get(this).character(characterId).enqueue(new Callback<ApiResponse<CharacterItem>>() {
            @Override
            public void onResponse(Call<ApiResponse<CharacterItem>> call,
                                   Response<ApiResponse<CharacterItem>> response) {
                progress.setVisibility(View.GONE);
                ApiResponse<CharacterItem> body = response.body();
                if (response.isSuccessful() && body != null && body.isSuccess()
                        && body.getData() != null) {
                    item = body.getData();
                    bind();
                    prepareAudio();
                } else {
                    Toast.makeText(CharacterDetailActivity.this,
                            ApiError.message(response), Toast.LENGTH_LONG).show();
                }
            }

            @Override
            public void onFailure(Call<ApiResponse<CharacterItem>> call, Throwable throwable) {
                progress.setVisibility(View.GONE);
                Toast.makeText(CharacterDetailActivity.this,
                        "人物详情加载失败", Toast.LENGTH_LONG).show();
            }
        });
    }

    private void bind() {
        name.setText(item.getName());
        title.setText(item.getTitle());
        description.setText(item.getDescription());
        image.setContentDescription(item.getName() + "立绘");
        Glide.with(this).load(MediaUrl.resolve(item.getImageUrl()))
                .placeholder(R.drawable.ic_app).error(R.drawable.ic_app).into(image);
        updateFavoriteButton();
        favorite.setEnabled(true);
    }

    private void prepareAudio() {
        releasePlayer();
        mediaPlayer = new MediaPlayer();
        mediaPlayer.setAudioAttributes(new AudioAttributes.Builder()
                .setContentType(AudioAttributes.CONTENT_TYPE_MUSIC)
                .setUsage(AudioAttributes.USAGE_MEDIA)
                .build());
        try {
            mediaPlayer.setDataSource(MediaUrl.resolve(item.getAudioUrl()));
            mediaPlayer.setOnPreparedListener(player -> {
                audioPrepared = true;
                play.setEnabled(true);
            });
            mediaPlayer.setOnCompletionListener(player -> play.setText(R.string.play_music));
            mediaPlayer.setOnErrorListener((player, what, extra) -> {
                Toast.makeText(this, "音乐加载失败", Toast.LENGTH_SHORT).show();
                return true;
            });
            mediaPlayer.prepareAsync();
        } catch (IOException ex) {
            Toast.makeText(this, "音乐地址不可用", Toast.LENGTH_SHORT).show();
        }
    }

    private void toggleAudio() {
        if (!audioPrepared || mediaPlayer == null) return;
        if (mediaPlayer.isPlaying()) {
            mediaPlayer.pause();
            play.setText(R.string.play_music);
        } else {
            mediaPlayer.start();
            play.setText(R.string.pause_music);
        }
    }

    private void toggleFavorite() {
        favorite.setEnabled(false);
        Call<ApiResponse<Void>> call = item.isFavorite()
                ? ApiClient.get(this).unfavorite(item.getId())
                : ApiClient.get(this).favorite(item.getId());
        call.enqueue(new Callback<ApiResponse<Void>>() {
            @Override
            public void onResponse(Call<ApiResponse<Void>> call, Response<ApiResponse<Void>> response) {
                favorite.setEnabled(true);
                if (response.isSuccessful()) {
                    item.setFavorite(!item.isFavorite());
                    updateFavoriteButton();
                } else {
                    Toast.makeText(CharacterDetailActivity.this,
                            ApiError.message(response), Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<ApiResponse<Void>> call, Throwable throwable) {
                favorite.setEnabled(true);
                Toast.makeText(CharacterDetailActivity.this,
                        "收藏操作失败", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void updateFavoriteButton() {
        favorite.setText(item.isFavorite() ? R.string.unfavorite : R.string.favorite);
    }

    private void releasePlayer() {
        audioPrepared = false;
        if (mediaPlayer != null) {
            mediaPlayer.release();
            mediaPlayer = null;
        }
    }

    @Override
    protected void onDestroy() {
        releasePlayer();
        super.onDestroy();
    }
}

