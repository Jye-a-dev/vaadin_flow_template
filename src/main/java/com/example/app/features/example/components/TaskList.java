package com.example.app.features.example.components;

import com.example.app.features.example.types.TaskItem;
import com.example.app.features.example.types.TaskStatus;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.checkbox.Checkbox;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.Span;
import java.util.List;
import java.util.UUID;
import java.util.function.Consumer;

public class TaskList extends Div {

  private final Consumer<UUID> onToggle;
  private final Consumer<UUID> onDelete;

  public TaskList(Consumer<UUID> onToggle, Consumer<UUID> onDelete) {
    this.onToggle = onToggle;
    this.onDelete = onDelete;
    addClassNames("flex", "flex-col", "divide-y", "divide-slate-200", "dark:divide-slate-800");
  }

  public void setItems(List<TaskItem> items) {
    removeAll();
    if (items.isEmpty()) {
      Span empty = new Span("No tasks yet.");
      empty.addClassNames("py-4", "text-sm", "text-slate-500");
      add(empty);
      return;
    }

    for (TaskItem item : items) {
      Div row = new Div();
      row.addClassNames("flex", "items-center", "justify-between", "gap-3", "py-3");

      Checkbox checkbox = new Checkbox(item.title(), item.status() == TaskStatus.DONE);
      if (item.status() == TaskStatus.DONE) {
        checkbox.addClassNames("line-through", "opacity-70");
      }
      checkbox.addValueChangeListener(event -> onToggle.accept(item.id()));

      Span badge = new Span(item.status().getLabel());
      badge.addClassNames(
          "rounded-full",
          "px-2.5",
          "py-0.5",
          "text-xs",
          "font-medium",
          item.status() == TaskStatus.DONE
              ? "bg-emerald-100 text-emerald-800 dark:bg-emerald-950 dark:text-emerald-300"
              : "bg-amber-100 text-amber-800 dark:bg-amber-950 dark:text-amber-300");

      Button delete = new Button("Delete", event -> onDelete.accept(item.id()));
      delete.addThemeVariants(ButtonVariant.LUMO_TERTIARY_INLINE, ButtonVariant.LUMO_ERROR);

      Div actions = new Div(badge, delete);
      actions.addClassNames("flex", "items-center", "gap-3");

      row.add(checkbox, actions);
      add(row);
    }
  }
}
