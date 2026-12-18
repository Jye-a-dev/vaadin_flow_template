package com.example.app.features.example.types;

public enum TaskStatus {
  TODO("Todo"),
  DONE("Done");

  private final String label;

  TaskStatus(String label) {
    this.label = label;
  }

  public String getLabel() {
    return label;
  }
}
