package com.touhou.gallery.ui;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.touhou.gallery.R;
import com.touhou.gallery.model.ApiResponse;
import com.touhou.gallery.model.AuthResult;
import com.touhou.gallery.model.RegisterRequest;
import com.touhou.gallery.network.ApiClient;
import com.touhou.gallery.util.ApiError;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class RegisterActivity extends AppCompatActivity {
    private EditText username;
    private EditText nickname;
    private EditText password;
    private EditText confirm;
    private Button register;
    private ProgressBar progress;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);
        username = findViewById(R.id.etRegisterUsername);
        nickname = findViewById(R.id.etNickname);
        password = findViewById(R.id.etRegisterPassword);
        confirm = findViewById(R.id.etConfirmPassword);
        register = findViewById(R.id.btnRegister);
        progress = findViewById(R.id.progressRegister);
        register.setOnClickListener(view -> register());
        findViewById(R.id.btnBackToLogin).setOnClickListener(view -> finish());
    }

    private void register() {
        String account = username.getText().toString().trim();
        String displayName = nickname.getText().toString().trim();
        String pwd = password.getText().toString();
        if (!account.matches("^[A-Za-z0-9_]{4,16}$")) {
            username.setError("请输入4-16位字母、数字或下划线");
            return;
        }
        if (displayName.isEmpty()) {
            nickname.setError("请输入昵称");
            return;
        }
        if (pwd.length() < 6 || pwd.length() > 32) {
            password.setError("密码长度须为6-32位");
            return;
        }
        if (!pwd.equals(confirm.getText().toString())) {
            confirm.setError("两次密码不一致");
            return;
        }
        setLoading(true);
        ApiClient.get(this).register(new RegisterRequest(account, displayName, pwd))
                .enqueue(new Callback<ApiResponse<AuthResult>>() {
                    @Override
                    public void onResponse(Call<ApiResponse<AuthResult>> call,
                                           Response<ApiResponse<AuthResult>> response) {
                        setLoading(false);
                        if (response.isSuccessful() && response.body() != null
                                && response.body().isSuccess()) {
                            Toast.makeText(RegisterActivity.this,
                                    "注册成功，请登录", Toast.LENGTH_SHORT).show();
                            finish();
                        } else {
                            Toast.makeText(RegisterActivity.this, ApiError.message(response),
                                    Toast.LENGTH_SHORT).show();
                        }
                    }

                    @Override
                    public void onFailure(Call<ApiResponse<AuthResult>> call, Throwable throwable) {
                        setLoading(false);
                        Toast.makeText(RegisterActivity.this,
                                "无法连接服务器", Toast.LENGTH_LONG).show();
                    }
                });
    }

    private void setLoading(boolean loading) {
        register.setEnabled(!loading);
        progress.setVisibility(loading ? View.VISIBLE : View.GONE);
    }
}

