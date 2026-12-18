package com.example.app.features.example.schemas;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class TaskFormData {

  @NotBlank(message = "Task title is required")
  @Size(min = 2, max = 120, message = "Title must be between 2 and 120 characters")
  private String title = "";

  public String getTitle() {
    return title;
  }

  public void setTitle(String title) {
    this.title = title;
  }
}
