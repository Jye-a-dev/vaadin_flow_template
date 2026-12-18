package com.example.app.features.example.services;

import static org.assertj.core.api.Assertions.assertThat;

import com.example.app.features.example.api.TaskRepository;
import com.example.app.features.example.schemas.TaskFormData;
import com.example.app.features.example.types.TaskItem;
import com.example.app.features.example.types.TaskStatus;
import org.junit.jupiter.api.Test;

class TaskServiceTest {

  @Test
  void createsTogglesAndDeletesTask() {
    TaskService service = new TaskService(new TaskRepository());
    int initialCount = service.listTasks().size();

    TaskFormData form = new TaskFormData();
    form.setTitle("Write integration test");
    TaskItem created = service.createTask(form);

    assertThat(service.listTasks()).hasSize(initialCount + 1);
    assertThat(created.status()).isEqualTo(TaskStatus.TODO);

    service.toggleStatus(created.id());
    assertThat(service.listTasks().stream().filter(t -> t.id().equals(created.id())).findFirst())
        .isPresent()
        .get()
        .extracting(TaskItem::status)
        .isEqualTo(TaskStatus.DONE);

    service.deleteTask(created.id());
    assertThat(service.listTasks()).hasSize(initialCount);
  }
}
