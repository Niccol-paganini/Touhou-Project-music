package com.touhou.gallery;

import com.touhou.gallery.security.JwtService;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class JwtServiceTest {
    @Test
    void createsAndParsesToken() {
        JwtService service = new JwtService(
                "test-secret-must-be-at-least-32-bytes-long", 3600);
        String token = service.createToken(7L, "demo");
        assertThat(service.parse(token).getSubject()).isEqualTo("demo");
        assertThat(((Number) service.parse(token).get("uid")).longValue()).isEqualTo(7L);
    }
}

