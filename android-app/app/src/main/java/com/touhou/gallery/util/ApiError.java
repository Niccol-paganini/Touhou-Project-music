package com.touhou.gallery.util;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import java.io.IOException;

import retrofit2.Response;

public final class ApiError {
    private ApiError() {}

    public static String message(Response<?> response) {
        if (response.errorBody() != null) {
            try {
                JsonObject object = JsonParser.parseString(response.errorBody().string()).getAsJsonObject();
                if (object.has("message")) {
                    return object.get("message").getAsString();
                }
            } catch (IOException | RuntimeException ignored) {
                // Return the stable fallback below.
            }
        }
        return "请求失败（" + response.code() + "）";
    }
}

