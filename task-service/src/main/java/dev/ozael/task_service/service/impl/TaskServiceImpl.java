package dev.ozael.task_service.service.impl;

import dev.ozael.task_service.client.UserClient;
import dev.ozael.task_service.dto.TaskCreateDTO;
import dev.ozael.task_service.dto.TaskResponseDTO;
import dev.ozael.task_service.entity.Task;
import dev.ozael.task_service.exception.InvalidUserException;
import dev.ozael.task_service.repository.TaskRepository;
import dev.ozael.task_service.service.TaskService;
import feign.FeignException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class TaskServiceImpl implements TaskService {

        private final TaskRepository taskRepository;
        private final UserClient userClient;

        @Override
        @Transactional
        public TaskResponseDTO create(TaskCreateDTO dto) {

                try {
                        userClient.validateUserExists(dto.getUserId());
                } catch (FeignException.NotFound ex) {
                        throw new InvalidUserException("User does not exist");
                }

                Task task = Task.builder()
                                .title(dto.getTitle())
                                .description(dto.getDescription())
                                .userId(dto.getUserId())
                                .build();

                task = taskRepository.save(task);

                return TaskResponseDTO.builder()
                                .id(task.getId())
                                .title(task.getTitle())
                                .description(task.getDescription())
                                .completed(task.isCompleted())
                                .userId(task.getUserId())
                                .createdAt(task.getCreatedAt())
                                .build();
        }

        @Override
        @Transactional(readOnly = true)
        public List<TaskResponseDTO> findByUserId(UUID userId) {

                return taskRepository.findByUserId(userId)
                                .stream()
                                .map(task -> TaskResponseDTO.builder()
                                                .id(task.getId())
                                                .title(task.getTitle())
                                                .description(task.getDescription())
                                                .completed(task.isCompleted())
                                                .userId(task.getUserId())
                                                .createdAt(task.getCreatedAt())
                                                .build())
                                .toList();
        }
}
