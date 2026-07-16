package com.touhou.gallery;

import com.touhou.gallery.mapper.CharacterMapper;
import com.touhou.gallery.mapper.UserMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
class ApplicationContextTest {
    @Autowired
    private UserMapper userMapper;

    @Autowired
    private CharacterMapper characterMapper;

    @Test
    void initializesDemoUserAndCharacterData() {
        assertThat(userMapper.findByUsername("demo")).isNotNull();
        assertThat(characterMapper.findAllForUser(
                userMapper.findByUsername("demo").getId())).hasSize(7);
    }
}

