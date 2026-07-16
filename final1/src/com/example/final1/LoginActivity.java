package com.example.final1;

import android.app.Activity;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class LoginActivity extends Activity {

    private EditText etAccount, etPwd;
    private Button btnLogin, btnRegister;
    private SharedPreferences sp;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.login);

        etAccount = (EditText) findViewById(R.id.et_account);
        etPwd = (EditText) findViewById(R.id.et_pwd);
        btnLogin = (Button) findViewById(R.id.btn_login);
        btnRegister = (Button) findViewById(R.id.btn_register);

        sp = getSharedPreferences("user_info", MODE_PRIVATE);

        // µÇÂ¼°´Å¥Âß¼­
        btnLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String inputAccount = etAccount.getText().toString().trim();
                String inputPwd = etPwd.getText().toString().trim();

                if (inputAccount.isEmpty() || inputPwd.isEmpty()) {
                    Toast.makeText(LoginActivity.this, "ÕËºÅ»òÃÜÂë²»ÄÜÎª¿Õ", Toast.LENGTH_SHORT).show();
                    return;
                }

                String savedAccount = sp.getString("account", "");
                String savedPwd = sp.getString("password", "");

                if (savedAccount.isEmpty()) {
                    Toast.makeText(LoginActivity.this, "ÇëÏÈ×¢²áÕËºÅ", Toast.LENGTH_SHORT).show();
                    return;
                }
                if (inputAccount.equals(savedAccount) && inputPwd.equals(savedPwd)) {
                    Intent intent = new Intent(LoginActivity.this, MainActivity.class);
                    startActivity(intent);
                } else {
                    Toast.makeText(LoginActivity.this, "ÕËºÅ»òÃÜÂë´íÎó", Toast.LENGTH_SHORT).show();
                }
            }
        });

        // Ìø×ªµ½×¢²áÒ³
        btnRegister.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(LoginActivity.this, RegisterActivity.class);
                startActivity(intent);
            }
        });
    }
}