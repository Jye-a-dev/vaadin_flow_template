package com.example.app.features.example.services;

import com.example.app.features.example.api.TaskRepository;
import com.example.app.features.example.schemas.TaskFormData;
import com.example.app.features.example.types.TaskItem;
import com.example.app.features.example.types.TaskStatus;
import jakarta.validation.Valid;
import java.time.Instant;
import java.util.List;
import java.util.UUID;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

@Service
@Validated
public class TaskService {

  private final TaskRepository repository;

  public TaskService(TaskRepository repository) {
    this.repository = repository;
  }

  public List<TaskItem> listTasks() {
    return repository.findAll();
  }

  public TaskItem createTask(@Valid TaskFormData formData) {
    TaskItem item =
        new TaskItem(UUID.randomUUID(), formData.getTitle().trim(), TaskStatus.TODO, Instant.now());
    return repository.save(item);
  }

  public void toggleStatus(UUID id) {
    repository
        .findById(id)
        .ifPresent(item -> {
          TaskStatus next = item.status() == TaskStatus.DONE ? TaskStatus.TODO : TaskStatus.DONE;
          repository.save(new TaskItem(item.id(), item.title(), next, item.createdAt()));
        });
  }

  public void deleteTask(UUID id) {
    repository.deleteById(id);
  }
}
