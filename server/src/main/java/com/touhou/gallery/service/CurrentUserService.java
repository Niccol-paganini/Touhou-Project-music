package com.touhou.gallery.service;

import com.touhou.gallery.common.BusinessException;
import com.touhou.gallery.mapper.UserMapper;
import com.touhou.gallery.model.User;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

@Service
public class CurrentUserService {
    private final UserMapper userMapper;

    public CurrentUserService(UserMapper userMapper) {
        this.userMapper = userMapper;
    }

    public User require(Authentication authentication) {
        if (authentication == null) {
            throw new BusinessException(HttpStatus.UNAUTHORIZED, "请先登录");
        }
        User user = userMapper.findByUsername(authentication.getName());
        if (user == null) {
            throw new BusinessException(HttpStatus.UNAUTHORIZED, "登录状态已失效");
        }
        return user;
    }
}

