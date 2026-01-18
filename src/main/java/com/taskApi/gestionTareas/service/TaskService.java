package com.taskApi.gestionTareas.service;

import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Service;
import com.taskApi.gestionTareas.dto.TaskCreateDTO;
import com.taskApi.gestionTareas.dto.TaskResponseDTO;
import com.taskApi.gestionTareas.dto.TaskUpdateDTO;
import com.taskApi.gestionTareas.enums.TaskPro;
import com.taskApi.gestionTareas.models.Task;
import com.taskApi.gestionTareas.repository.TaskRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class TaskService {

    private final TaskRepository taskRepository;

    public void create(TaskCreateDTO taskDTO) {

        if (taskDTO.getTitle().isEmpty() || taskDTO.getTitle() == null) {
            throw new RuntimeException(
                "el nombre es requerido"
            );
        }
        if (taskDTO.getDescription().isEmpty() || taskDTO.getDescription() == null) {
            throw new RuntimeException(
                "La descripcion es requerido"
            );
        }

        Task task = new Task();
        task.setTitle(taskDTO.getTitle());
        task.setDescription(taskDTO.getDescription());
        task.setCompleted(false);
        task.setPriority(TaskPro.MEDIA);

        taskRepository.save(task);
    }

    public void delete(Long id) {

        Task task = taskRepository.findById(id)
        .orElseThrow(() -> new RuntimeException("tarea con id " + id + " no fue encontrada"));

        taskRepository.delete(task);
    }


    public List<TaskResponseDTO> getAllTasks() {
        
        List<Task> taskList = taskRepository.findAll();
        List<TaskResponseDTO> data = new ArrayList<>();

        if (taskList.isEmpty()) {
            throw new RuntimeException(
                "No hay productos encontrados"
            ); 
        }

        for (Task task : taskList) {
            TaskResponseDTO dto = new TaskResponseDTO(
                task.getId(),
                task.getTitle(),
                task.getDescription(),
                task.getCompleted(),
                task.getPriority().name()
            );
            data.add(dto);
        }

        return data;
    }

    public TaskResponseDTO getTaskById(Long id) {
        
        Task task = taskRepository.findById(id).orElseThrow(
            () -> new RuntimeException("La tarea con id " + id + " no fue encontrada")
        );

        TaskResponseDTO response = new TaskResponseDTO();
        response.setId(task.getId());
        response.setTitle(task.getTitle());
        response.setDescription(task.getDescription());
        response.setCompleted(task.getCompleted());
        response.setPriority(task.getPriority().name());

        return response;
    }

    public TaskUpdateDTO update(TaskUpdateDTO taskUpdate) {

        Task task = taskRepository.findById(taskUpdate.getId()).orElseThrow(
            () -> new RuntimeException("La tarea con id " + taskUpdate.getId() + " no fue encontrada")
        );

        task.setTitle(taskUpdate.getTitle());
        task.setCompleted(taskUpdate.getCompleted());
        if (taskUpdate.getPriority() != null) {
            switch (taskUpdate.getPriority().toUpperCase()) {
                case "BAJA":
                    task.setPriority(TaskPro.BAJA);
                    break;
                case "MEDIA":
                    task.setPriority(TaskPro.MEDIA);
                    break;
                case "ALTA":
                    task.setPriority(TaskPro.ALTA);
                    break;
                default:
                    throw new RuntimeException("Prioridad inválida. Debe ser BAJA, MEDIA o ALTA");
            }
        }
        taskRepository.save(task);

        TaskUpdateDTO response = new TaskUpdateDTO();
        response.setTitle(task.getTitle());
        response.setCompleted(task.getCompleted());
        System.out.println(task.getPriority().name());
        response.setPriority(task.getPriority().name());

        return response;
    }

}