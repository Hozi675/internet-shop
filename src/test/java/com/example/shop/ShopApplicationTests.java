package com.example.shop;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;

@SpringBootTest
@Import(TestSecurityConfig.class)
class ShopApplicationTests {

    @Test
    void contextLoads() {
        System.out.println("Application context loaded!");
    }
}