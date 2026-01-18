package com.taskApi.gestionTareas.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter @Setter
public class TaskResponseDTO {
    
    private Long id;
    private String title;
    private String description;
    private Boolean completed;
    private String priority;

}
