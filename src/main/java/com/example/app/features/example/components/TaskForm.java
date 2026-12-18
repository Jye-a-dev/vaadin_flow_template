package com.example.app.features.example.components;

import com.example.app.features.example.schemas.TaskFormData;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.data.binder.BeanValidationBinder;
import com.vaadin.flow.data.binder.Binder;
import java.util.function.Consumer;

public class TaskForm extends Div {

  private final TextField title = new TextField();
  private final Binder<TaskFormData> binder = new BeanValidationBinder<>(TaskFormData.class);

  public TaskForm(Consumer<TaskFormData> onSubmit) {
    addClassNames("flex", "w-full", "flex-col", "gap-3", "sm:flex-row", "sm:items-start");

    title.setPlaceholder("Add a task...");
    title.setAriaLabel("Task title");
    title.addClassNames("w-full", "sm:flex-1");

    Button submit = new Button("Add task");
    submit.addThemeVariants(ButtonVariant.LUMO_PRIMARY);
    submit.addClassNames("shrink-0");

    binder.forField(title).bind("title");
    binder.setBean(new TaskFormData());

    submit.addClickListener(event -> {
      TaskFormData draft = new TaskFormData();
      if (binder.writeBeanIfValid(draft)) {
        onSubmit.accept(draft);
        binder.setBean(new TaskFormData());
      }
    });

    add(title, submit);
  }
}
