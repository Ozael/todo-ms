package dev.ozael.task_service.controller;

import dev.ozael.task_service.dto.TaskCreateDTO;
import dev.ozael.task_service.dto.TaskResponseDTO;
import dev.ozael.task_service.service.TaskService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/tasks")
@RequiredArgsConstructor
public class TaskController {

    private final TaskService taskService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public TaskResponseDTO create(@RequestBody @Valid TaskCreateDTO dto) {
        return taskService.create(dto);
    }

    @GetMapping("/user/{userId}")
    public List<TaskResponseDTO> findByUser(@PathVariable UUID userId) {
        return taskService.findByUserId(userId);
    }
}
