package dev.ozael.user_service.controller;

import dev.ozael.user_service.dto.UserCreateDTO;
import dev.ozael.user_service.dto.UserResponseDTO;
import dev.ozael.user_service.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.net.URI;
import java.util.UUID;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @PostMapping
    public ResponseEntity<UserResponseDTO> create(
            @RequestBody @Valid UserCreateDTO dto) {

        UserResponseDTO created = userService.create(dto);

        URI location = URI.create("/users/" + created.getId());

        return ResponseEntity
                .created(location)
                .body(created);
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserResponseDTO> findById(@PathVariable UUID id) {

        UserResponseDTO user = userService.findById(id);

        return ResponseEntity.ok(user);
    }
}
