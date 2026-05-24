package com.example.shop.controller;

import com.example.shop.TestSecurityConfig;
import com.example.shop.entity.Category;
import com.example.shop.repository.CategoryRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@Import(TestSecurityConfig.class)
class CategoryControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private CategoryRepository categoryRepository;

    @Autowired
    private ObjectMapper objectMapper;

    @BeforeEach
    void setUp() {
        categoryRepository.deleteAll();
    }

    @Test
    void testCreateCategory() throws Exception {
        Category category = new Category();
        category.setName("Electronics");

        mockMvc.perform(post("/api/categories")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(category)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Electronics"));
    }

    @Test
    void testGetAllCategories() throws Exception {
        Category category = new Category();
        category.setName("Books");
        categoryRepository.save(category);

        mockMvc.perform(get("/api/categories"))
                .andExpect(status().isOk());
    }

    @Test
    void testGetCategoryById() throws Exception {
        Category category = new Category();
        category.setName("Clothing");
        Category saved = categoryRepository.save(category);

        mockMvc.perform(get("/api/categories/" + saved.getId()))
                .andExpect(status().isOk());
    }

    @Test
    void testUpdateCategory() throws Exception {
        Category category = new Category();
        category.setName("Old");
        Category saved = categoryRepository.save(category);

        saved.setName("New");
        mockMvc.perform(put("/api/categories/" + saved.getId())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(saved)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("New"));
    }

    @Test
    void testDeleteCategory() throws Exception {
        Category category = new Category();
        category.setName("To Delete");
        Category saved = categoryRepository.save(category);

        mockMvc.perform(delete("/api/categories/" + saved.getId()))
                .andExpect(status().isOk());
    }
}