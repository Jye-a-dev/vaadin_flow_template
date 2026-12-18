package com.example.app.features.example.types;

import java.time.Instant;
import java.util.UUID;

public record TaskItem(UUID id, String title, TaskStatus status, Instant createdAt) {}
