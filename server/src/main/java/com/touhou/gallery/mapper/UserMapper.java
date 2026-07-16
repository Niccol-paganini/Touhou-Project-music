package com.touhou.gallery.mapper;

import com.touhou.gallery.model.User;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Options;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

public interface UserMapper {
    @Select("SELECT id, username, password_hash, nickname, created_at FROM users WHERE username = #{username}")
    User findByUsername(String username);

    @Select("SELECT id, username, password_hash, nickname, created_at FROM users WHERE id = #{id}")
    User findById(Long id);

    @Insert("INSERT INTO users(username, password_hash, nickname) VALUES(#{username}, #{passwordHash}, #{nickname})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(User user);

    @Select("SELECT COUNT(*) FROM user_favorites WHERE user_id = #{userId}")
    long countFavorites(@Param("userId") Long userId);
}

