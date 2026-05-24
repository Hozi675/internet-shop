package com.example.shop.controller;

import com.example.shop.TestSecurityConfig;
import com.example.shop.entity.Role;
import com.example.shop.repository.RoleRepository;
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
class RoleControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private RoleRepository roleRepository;

    @Autowired
    private ObjectMapper objectMapper;

    @BeforeEach
    void setUp() {
        roleRepository.deleteAll();
    }

    @Test
    void testCreateRole() throws Exception {
        Role role = new Role();
        role.setName("MANAGER");

        mockMvc.perform(post("/api/roles")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(role)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("MANAGER"));
    }

    @Test
    void testGetAllRoles() throws Exception {
        mockMvc.perform(get("/api/roles"))
                .andExpect(status().isOk());
    }

    @Test
    void testGetRoleById() throws Exception {
        Role role = new Role();
        role.setName("TEST");
        Role saved = roleRepository.save(role);

        mockMvc.perform(get("/api/roles/" + saved.getId()))
                .andExpect(status().isOk());
    }

    @Test
    void testUpdateRole() throws Exception {
        Role role = new Role();
        role.setName("OLD");
        Role saved = roleRepository.save(role);

        saved.setName("NEW");
        mockMvc.perform(put("/api/roles/" + saved.getId())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(saved)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("NEW"));
    }

    @Test
    void testDeleteRole() throws Exception {
        Role role = new Role();
        role.setName("DELETE");
        Role saved = roleRepository.save(role);

        mockMvc.perform(delete("/api/roles/" + saved.getId()))
                .andExpect(status().isOk());
    }
}