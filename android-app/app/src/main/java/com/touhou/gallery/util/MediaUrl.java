package com.touhou.gallery.util;

import com.touhou.gallery.BuildConfig;

public final class MediaUrl {
    private MediaUrl() {}

    public static String resolve(String value) {
        if (value == null || value.isEmpty()) return "";
        if (value.startsWith("http://") || value.startsWith("https://")) return value;
        String base = BuildConfig.API_BASE_URL.endsWith("/")
                ? BuildConfig.API_BASE_URL.substring(0, BuildConfig.API_BASE_URL.length() - 1)
                : BuildConfig.API_BASE_URL;
        return base + (value.startsWith("/") ? value : "/" + value);
    }
}

