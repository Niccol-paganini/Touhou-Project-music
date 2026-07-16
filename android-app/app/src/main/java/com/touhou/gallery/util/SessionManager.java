package com.touhou.gallery.util;

import android.content.Context;
import android.content.SharedPreferences;

import com.touhou.gallery.model.AuthResult;

public class SessionManager {
    private static final String FILE = "secure_session";
    private static final String TOKEN = "token";
    private static final String USERNAME = "username";
    private static final String NICKNAME = "nickname";

    private final SharedPreferences preferences;

    public SessionManager(Context context) {
        preferences = context.getSharedPreferences(FILE, Context.MODE_PRIVATE);
    }

    public void save(AuthResult result) {
        preferences.edit()
                .putString(TOKEN, result.getToken())
                .putString(USERNAME, result.getUsername())
                .putString(NICKNAME, result.getNickname())
                .apply();
    }

    public String getToken() { return preferences.getString(TOKEN, ""); }
    public boolean isLoggedIn() { return !getToken().isEmpty(); }
    public void clear() { preferences.edit().clear().apply(); }
}

