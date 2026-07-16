package com.touhou.gallery.mapper;

import com.touhou.gallery.model.CharacterItem;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

public interface CharacterMapper {
    @Select("""
            SELECT c.id, c.name, c.title, c.description, c.image_url, c.audio_url,
                   CASE WHEN f.user_id IS NULL THEN FALSE ELSE TRUE END AS favorite
            FROM characters c
            LEFT JOIN user_favorites f ON f.character_id = c.id AND f.user_id = #{userId}
            ORDER BY c.id
            """)
    List<CharacterItem> findAllForUser(@Param("userId") Long userId);

    @Select("""
            SELECT c.id, c.name, c.title, c.description, c.image_url, c.audio_url,
                   CASE WHEN f.user_id IS NULL THEN FALSE ELSE TRUE END AS favorite
            FROM characters c
            LEFT JOIN user_favorites f ON f.character_id = c.id AND f.user_id = #{userId}
            WHERE c.id = #{characterId}
            """)
    CharacterItem findByIdForUser(@Param("characterId") Long characterId,
                                  @Param("userId") Long userId);

    @Select("""
            SELECT c.id, c.name, c.title, c.description, c.image_url, c.audio_url, TRUE AS favorite
            FROM characters c
            JOIN user_favorites f ON f.character_id = c.id
            WHERE f.user_id = #{userId}
            ORDER BY f.created_at DESC
            """)
    List<CharacterItem> findFavorites(@Param("userId") Long userId);

    @Insert("""
            INSERT INTO user_favorites(user_id, character_id)
            VALUES(#{userId}, #{characterId})
            ON DUPLICATE KEY UPDATE created_at = created_at
            """)
    int addFavorite(@Param("userId") Long userId, @Param("characterId") Long characterId);

    @Delete("DELETE FROM user_favorites WHERE user_id = #{userId} AND character_id = #{characterId}")
    int removeFavorite(@Param("userId") Long userId, @Param("characterId") Long characterId);
}

