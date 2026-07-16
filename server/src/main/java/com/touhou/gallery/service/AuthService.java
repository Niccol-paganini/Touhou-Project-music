package com.touhou.gallery.service;

import com.touhou.gallery.common.BusinessException;
import com.touhou.gallery.dto.AuthResponse;
import com.touhou.gallery.dto.LoginRequest;
import com.touhou.gallery.dto.RegisterRequest;
import com.touhou.gallery.mapper.UserMapper;
import com.touhou.gallery.model.User;
import com.touhou.gallery.security.JwtService;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AuthService {
    private final UserMapper userMapper;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    public AuthService(UserMapper userMapper, PasswordEncoder passwordEncoder,
                       AuthenticationManager authenticationManager, JwtService jwtService) {
        this.userMapper = userMapper;
        this.passwordEncoder = passwordEncoder;
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
    }

    @Transactional
    public AuthResponse register(RegisterRequest request) {
        String username = request.username().trim();
        if (userMapper.findByUsername(username) != null) {
            throw new BusinessException(HttpStatus.CONFLICT, "该账号已存在");
        }
        User user = new User();
        user.setUsername(username);
        user.setNickname(request.nickname().trim());
        user.setPasswordHash(passwordEncoder.encode(request.password()));
        userMapper.insert(user);
        return new AuthResponse(user.getId(), user.getUsername(), user.getNickname(),
                jwtService.createToken(user.getId(), user.getUsername()));
    }

    public AuthResponse login(LoginRequest request) {
        try {
            authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(
                    request.username().trim(), request.password()));
        } catch (AuthenticationException ex) {
            throw new BusinessException(HttpStatus.UNAUTHORIZED, "账号或密码错误");
        }
        User user = userMapper.findByUsername(request.username().trim());
        return new AuthResponse(user.getId(), user.getUsername(), user.getNickname(),
                jwtService.createToken(user.getId(), user.getUsername()));
    }
}

