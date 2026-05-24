package com.example.shop.repository;

import com.example.shop.entity.User;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class UserRepositoryTest {

    @Autowired
    private UserRepository userRepository;

    @Test
    void testSaveUser() {
        User user = new User();
        user.setEmail("test@example.com");
        user.setPassword("123456");
        user.setName("Test User");

        User saved = userRepository.save(user);

        assertThat(saved.getId()).isNotNull();
        assertThat(saved.getEmail()).isEqualTo("test@example.com");
    }

    @Test
    void testFindByEmail() {
        User user = new User();
        user.setEmail("find@example.com");
        user.setPassword("123456");
        user.setName("Find User");
        userRepository.save(user);

        var found = userRepository.findByEmail("find@example.com");

        assertThat(found).isPresent();
        assertThat(found.get().getEmail()).isEqualTo("find@example.com");
    }

    @Test
    void testDeleteUser() {
        User user = new User();
        user.setEmail("delete@example.com");
        user.setPassword("123456");
        User saved = userRepository.save(user);

        userRepository.deleteById(saved.getId());

        var found = userRepository.findById(saved.getId());
        assertThat(found).isEmpty();
    }
}