package dev.ozael.task_service.service;

import dev.ozael.task_service.dto.TaskCreateDTO;
import dev.ozael.task_service.dto.TaskResponseDTO;

import java.util.List;
import java.util.UUID;

public interface TaskService {

    TaskResponseDTO create(TaskCreateDTO dto);

    List<TaskResponseDTO> findByUserId(UUID userId);
}
