package com.touhou.gallery.dto;

import java.time.LocalDateTime;

public record UserProfileResponse(
        Long id, String username, String nickname, LocalDateTime createdAt, long favoriteCount) {
}

