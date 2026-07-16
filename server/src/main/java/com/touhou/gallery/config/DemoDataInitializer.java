package com.touhou.gallery.config;

import com.touhou.gallery.mapper.UserMapper;
import com.touhou.gallery.model.User;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DemoDataInitializer implements CommandLineRunner {
    private final UserMapper userMapper;
    private final PasswordEncoder passwordEncoder;

    public DemoDataInitializer(UserMapper userMapper, PasswordEncoder passwordEncoder) {
        this.userMapper = userMapper;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) {
        if (userMapper.findByUsername("demo") == null) {
            User demo = new User();
            demo.setUsername("demo");
            demo.setNickname("幻想乡旅人");
            demo.setPasswordHash(passwordEncoder.encode("demo123"));
            userMapper.insert(demo);
        }
    }
}

