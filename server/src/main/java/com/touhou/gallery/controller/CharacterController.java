package com.touhou.gallery.controller;

import com.touhou.gallery.common.ApiResponse;
import com.touhou.gallery.common.BusinessException;
import com.touhou.gallery.mapper.CharacterMapper;
import com.touhou.gallery.model.CharacterItem;
import com.touhou.gallery.model.User;
import com.touhou.gallery.service.CurrentUserService;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/characters")
public class CharacterController {
    private final CharacterMapper characterMapper;
    private final CurrentUserService currentUserService;

    public CharacterController(CharacterMapper characterMapper, CurrentUserService currentUserService) {
        this.characterMapper = characterMapper;
        this.currentUserService = currentUserService;
    }

    @GetMapping
    public ApiResponse<List<CharacterItem>> list(Authentication authentication) {
        User user = currentUserService.require(authentication);
        return ApiResponse.ok(characterMapper.findAllForUser(user.getId()));
    }

    @GetMapping("/{id}")
    public ApiResponse<CharacterItem> detail(@PathVariable Long id, Authentication authentication) {
        User user = currentUserService.require(authentication);
        CharacterItem item = characterMapper.findByIdForUser(id, user.getId());
        if (item == null) {
            throw new BusinessException(HttpStatus.NOT_FOUND, "人物不存在");
        }
        return ApiResponse.ok(item);
    }

    @GetMapping("/favorites")
    public ApiResponse<List<CharacterItem>> favorites(Authentication authentication) {
        User user = currentUserService.require(authentication);
        return ApiResponse.ok(characterMapper.findFavorites(user.getId()));
    }

    @PostMapping("/{id}/favorite")
    public ApiResponse<Void> favorite(@PathVariable Long id, Authentication authentication) {
        User user = currentUserService.require(authentication);
        if (characterMapper.findByIdForUser(id, user.getId()) == null) {
            throw new BusinessException(HttpStatus.NOT_FOUND, "人物不存在");
        }
        characterMapper.addFavorite(user.getId(), id);
        return ApiResponse.ok("收藏成功", null);
    }

    @DeleteMapping("/{id}/favorite")
    public ApiResponse<Void> unfavorite(@PathVariable Long id, Authentication authentication) {
        User user = currentUserService.require(authentication);
        characterMapper.removeFavorite(user.getId(), id);
        return ApiResponse.ok("已取消收藏", null);
    }
}

