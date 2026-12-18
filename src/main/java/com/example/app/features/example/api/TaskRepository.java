package com.example.app.features.example.api;

import com.example.app.features.example.types.TaskItem;
import com.example.app.features.example.types.TaskStatus;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.CopyOnWriteArrayList;
import org.springframework.stereotype.Repository;

/** In-memory adapter mirroring an external API client boundary. */
@Repository
public class TaskRepository {

  private final List<TaskItem> store =
      new CopyOnWriteArrayList<>(
          List.of(
              new TaskItem(
                  UUID.randomUUID(),
                  "Verify Vaadin 25 Aura theme and Tailwind CSS v4",
                  TaskStatus.DONE,
                  Instant.now()),
              new TaskItem(
                  UUID.randomUUID(),
                  "Connect backend endpoints via API_BASE_URL",
                  TaskStatus.TODO,
                  Instant.now())));

  public List<TaskItem> findAll() {
    return new ArrayList<>(store);
  }

  public TaskItem save(TaskItem item) {
    store.removeIf(existing -> existing.id().equals(item.id()));
    store.add(item);
    return item;
  }

  public Optional<TaskItem> findById(UUID id) {
    return store.stream().filter(item -> item.id().equals(id)).findFirst();
  }

  public void deleteById(UUID id) {
    store.removeIf(item -> item.id().equals(id));
  }
}
