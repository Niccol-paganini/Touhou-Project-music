package com.touhou.gallery.model;

public class UserProfile {
    private long id;
    private String username;
    private String nickname;
    private String createdAt;
    private long favoriteCount;

    public long getId() { return id; }
    public String getUsername() { return username; }
    public String getNickname() { return nickname; }
    public String getCreatedAt() { return createdAt; }
    public long getFavoriteCount() { return favoriteCount; }
}

