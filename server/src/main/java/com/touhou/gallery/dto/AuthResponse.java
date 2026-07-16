package com.touhou.gallery.dto;

public record AuthResponse(Long userId, String username, String nickname, String token) {
}

