package com.touhou.gallery.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record RegisterRequest(
        @NotBlank(message = "账号不能为空")
        @Pattern(regexp = "^[A-Za-z0-9_]{4,16}$", message = "账号须为4-16位字母、数字或下划线")
        String username,
        @NotBlank(message = "昵称不能为空")
        @Size(max = 20, message = "昵称不能超过20个字符")
        String nickname,
        @NotBlank(message = "密码不能为空")
        @Size(min = 6, max = 32, message = "密码长度须为6-32位")
        String password) {
}

