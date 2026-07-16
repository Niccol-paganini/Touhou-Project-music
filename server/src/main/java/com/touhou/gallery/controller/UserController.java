package com.touhou.gallery.controller;

import com.touhou.gallery.common.ApiResponse;
import com.touhou.gallery.dto.UserProfileResponse;
import com.touhou.gallery.mapper.UserMapper;
import com.touhou.gallery.model.User;
import com.touhou.gallery.service.CurrentUserService;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/users")
public class UserController {
    private final CurrentUserService currentUserService;
    private final UserMapper userMapper;

    public UserController(CurrentUserService currentUserService, UserMapper userMapper) {
        this.currentUserService = currentUserService;
        this.userMapper = userMapper;
    }

    @GetMapping("/me")
    public ApiResponse<UserProfileResponse> me(Authentication authentication) {
        User user = currentUserService.require(authentication);
        return ApiResponse.ok(new UserProfileResponse(
                user.getId(), user.getUsername(), user.getNickname(), user.getCreatedAt(),
                userMapper.countFavorites(user.getId())));
    }
}

