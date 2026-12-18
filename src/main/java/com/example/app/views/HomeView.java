package com.example.app.views;

import com.example.app.components.ui.SectionCard;
import com.example.app.features.example.components.TaskForm;
import com.example.app.features.example.components.TaskList;
import com.example.app.features.example.services.TaskService;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.Paragraph;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;

@Route(value = "", layout = MainLayout.class)
@PageTitle("Tasks | Vaadin Flow 25 Template")
public class HomeView extends Div {

  private final TaskService taskService;
  private final TaskList taskList;

  public HomeView(TaskService taskService) {
    this.taskService = taskService;

    addClassNames("mx-auto", "flex", "w-full", "max-w-3xl", "flex-col", "gap-6", "p-6");

    Paragraph intro =
        new Paragraph("Vaadin Flow 25.4 + Spring Boot 4.2 + Java 21 + Aura + Tailwind CSS v4.");
    intro.addClassNames("text-sm", "text-slate-600", "dark:text-slate-400");

    this.taskList =
        new TaskList(
            id -> {
              taskService.toggleStatus(id);
              refresh();
            },
            id -> {
              taskService.deleteTask(id);
              refresh();
            });

    TaskForm taskForm =
        new TaskForm(formData -> {
          taskService.createTask(formData);
          refresh();
        });

    add(intro, new SectionCard("Example Tasks", taskForm, taskList));
    refresh();
  }

  private void refresh() {
    taskList.setItems(taskService.listTasks());
  }
}
