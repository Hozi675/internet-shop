package com.example.shop.security;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
class JwtUtilTest {

    @Autowired
    private JwtUtil jwtUtil;

    @Test
    void testGenerateToken() {
        String token = jwtUtil.generateToken("test@example.com");
        assertThat(token).isNotNull();
        assertThat(token).isNotEmpty();
    }

    @Test
    void testExtractUsername() {
        String token = jwtUtil.generateToken("user@example.com");
        String username = jwtUtil.extractUsername(token);
        assertThat(username).isEqualTo("user@example.com");
    }

    @Test
    void testValidateToken_valid() {
        String token = jwtUtil.generateToken("valid@example.com");
        boolean isValid = jwtUtil.validateToken(token);
        assertThat(isValid).isTrue();
    }

    @Test
    void testValidateToken_invalid() {
        boolean isValid = jwtUtil.validateToken("invalid.token.string");
        assertThat(isValid).isFalse();
    }
}