package dev.ozael.user_service.service;

import dev.ozael.user_service.config.AbstractIntegrationTest;
import dev.ozael.user_service.dto.UserCreateDTO;
import dev.ozael.user_service.exception.BusinessException;
import dev.ozael.user_service.exception.ResourceNotFoundException;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

import static org.assertj.core.api.Assertions.*;

class UserServiceIT extends AbstractIntegrationTest {

    @Autowired
    private UserService userService;

    @Test
    void shouldCreateUserSuccessfully() {

        UserCreateDTO dto = UserCreateDTO.builder()
                .name("John Doe")
                .email("john.doe@email.com")
                .password("password123")
                .build();

        var response = userService.create(dto);

        assertThat(response.getId()).isNotNull();
        assertThat(response.getEmail()).isEqualTo(dto.getEmail());
        assertThat(response.isActive()).isTrue();
        assertThat(response.getCreatedAt()).isNotNull();
    }

    @Test
    void shouldNotAllowDuplicateEmail() {

        UserCreateDTO dto = UserCreateDTO.builder()
                .name("John Doe")
                .email("duplicate@email.com")
                .password("password123")
                .build();

        userService.create(dto);

        assertThatThrownBy(() -> userService.create(dto))
                .isInstanceOf(BusinessException.class)
                .hasMessage("Email already registered");
    }

    @Test
    void shouldFindUserById() {

        UserCreateDTO dto = UserCreateDTO.builder()
                .name("Jane Doe")
                .email("jane@email.com")
                .password("password123")
                .build();

        var created = userService.create(dto);

        var found = userService.findById(created.getId());

        assertThat(found.getId()).isEqualTo(created.getId());
        assertThat(found.getEmail()).isEqualTo(dto.getEmail());
    }

    @Test
    void shouldThrowExceptionWhenUserNotFound() {

        assertThatThrownBy(() -> userService.findById(java.util.UUID.randomUUID()))
                .isInstanceOf(ResourceNotFoundException.class)
                .hasMessage("User not found");
    }
}
