package dev.ozael.user_service.service;

import dev.ozael.user_service.dto.UserCreateDTO;
import dev.ozael.user_service.dto.UserResponseDTO;

import java.util.UUID;

public interface UserService {

    UserResponseDTO create(UserCreateDTO dto);

    UserResponseDTO findById(UUID id);
}
