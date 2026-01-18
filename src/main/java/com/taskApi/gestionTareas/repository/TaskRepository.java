package com.taskApi.gestionTareas.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.taskApi.gestionTareas.models.Task;

@Repository
public interface TaskRepository extends JpaRepository <Task, Long>{

}
