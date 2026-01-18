package com.taskApi.gestionTareas.controller;

import org.springframework.web.bind.annotation.RestController;

import com.taskApi.gestionTareas.dto.TaskCreateDTO;
import com.taskApi.gestionTareas.dto.TaskResponseDTO;
import com.taskApi.gestionTareas.dto.TaskUpdateDTO;
import com.taskApi.gestionTareas.service.TaskService;

import lombok.RequiredArgsConstructor;

import java.util.List;
import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.PutMapping;


@RestController
@RequestMapping("/api/tasks")
@RequiredArgsConstructor
public class TaskController {

    private final TaskService taskService;

    @GetMapping("/all")
    public ResponseEntity<?> getAllTask(){

        try {
            List<TaskResponseDTO> tasks = taskService.getAllTasks();
            return ResponseEntity.ok(tasks);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(
                Map.of("message", e.getMessage())
            );
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getTaskById(@PathVariable Long id) {
        try {
            TaskResponseDTO task = taskService.getTaskById(id);
            return ResponseEntity.ok(task);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(
                Map.of("message", e.getMessage())
            );
        }
    }

    @PostMapping
    public ResponseEntity<Map<String, String>> create(@RequestBody TaskCreateDTO taskDTO) {
        try {
            taskService.create(taskDTO);
            return ResponseEntity.status(HttpStatus.CREATED).body(
                Map.of("message", "Tarea creada con exito.")
        );
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(
                Map.of("message", e.getMessage())
            );
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, String>> delete(@PathVariable Long id) {
        try {
            taskService.delete(id);
            return ResponseEntity.ok(
                Map.of("message", "Tarea borrada")
            );
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(
                Map.of("message", e.getMessage())
            );
        }
    }

    @PutMapping("/update")
    public ResponseEntity<?> updateTask(@RequestBody TaskUpdateDTO dto) {
        try {
            TaskUpdateDTO taskUpdate = taskService.update(dto);
            return ResponseEntity.ok(taskUpdate);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(
                Map.of("message", e.getMessage())
            );
        }
    }
}
