package com.touhou.gallery.ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.touhou.gallery.R;
import com.touhou.gallery.model.ApiResponse;
import com.touhou.gallery.model.AuthRequest;
import com.touhou.gallery.model.AuthResult;
import com.touhou.gallery.network.ApiClient;
import com.touhou.gallery.util.ApiError;
import com.touhou.gallery.util.SessionManager;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class LoginActivity extends AppCompatActivity {
    private EditText username;
    private EditText password;
    private Button login;
    private ProgressBar progress;
    private SessionManager session;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        session = new SessionManager(this);
        if (session.isLoggedIn()) {
            openCharacters();
            return;
        }
        setContentView(R.layout.activity_login);
        username = findViewById(R.id.etUsername);
        password = findViewById(R.id.etPassword);
        login = findViewById(R.id.btnLogin);
        progress = findViewById(R.id.progressLogin);
        login.setOnClickListener(view -> login());
        findViewById(R.id.btnGoRegister).setOnClickListener(view ->
                startActivity(new Intent(this, RegisterActivity.class)));
    }

    private void login() {
        String account = username.getText().toString().trim();
        String pwd = password.getText().toString();
        if (account.isEmpty() || pwd.isEmpty()) {
            Toast.makeText(this, "请输入账号和密码", Toast.LENGTH_SHORT).show();
            return;
        }
        setLoading(true);
        ApiClient.get(this).login(new AuthRequest(account, pwd))
                .enqueue(new Callback<ApiResponse<AuthResult>>() {
                    @Override
                    public void onResponse(Call<ApiResponse<AuthResult>> call,
                                           Response<ApiResponse<AuthResult>> response) {
                        setLoading(false);
                        ApiResponse<AuthResult> body = response.body();
                        if (response.isSuccessful() && body != null && body.isSuccess()
                                && body.getData() != null) {
                            session.save(body.getData());
                            openCharacters();
                        } else {
                            Toast.makeText(LoginActivity.this, ApiError.message(response),
                                    Toast.LENGTH_SHORT).show();
                        }
                    }

                    @Override
                    public void onFailure(Call<ApiResponse<AuthResult>> call, Throwable throwable) {
                        setLoading(false);
                        Toast.makeText(LoginActivity.this,
                                "无法连接服务器，请确认后端已启动", Toast.LENGTH_LONG).show();
                    }
                });
    }

    private void setLoading(boolean loading) {
        login.setEnabled(!loading);
        progress.setVisibility(loading ? View.VISIBLE : View.GONE);
    }

    private void openCharacters() {
        Intent intent = new Intent(this, CharacterListActivity.class);
        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
        finish();
    }
}

