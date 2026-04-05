package com.studyhub.backend.service.dto;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

// Response DTO = what backend sends
public class TaskResponseDto {
    private UUID id;
    private String title;
    private String description;
    private LocalDateTime deadline;
    private boolean completed;
    private int priority;
    private LocalDateTime createdAt;
    private UUID subjectId;
    private String subjectName;
    private List<TagDto> tags;

    public UUID getId() { return id; }
    public TaskResponseDto setId(UUID id) { this.id = id; return this; }

    public String getTitle() { return title; }
    public TaskResponseDto setTitle(String title) { this.title = title; return this; }

    public String getDescription() { return description; }
    public TaskResponseDto setDescription(String description) { this.description = description; return this; }

    public LocalDateTime getDeadline() { return deadline; }
    public TaskResponseDto setDeadline(LocalDateTime deadline) { this.deadline = deadline; return this; }

    public boolean isCompleted() { return completed; }
    public TaskResponseDto setCompleted(boolean completed) { this.completed = completed; return this; }

    public int getPriority() { return priority; }
    public TaskResponseDto setPriority(int priority) { this.priority = priority; return this; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public TaskResponseDto setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; return this; }

    public UUID getSubjectId() { return subjectId; }
    public TaskResponseDto setSubjectId(UUID subjectId) { this.subjectId = subjectId; return this; }

    public String getSubjectName() { return subjectName; }
    public TaskResponseDto setSubjectName(String subjectName) { this.subjectName = subjectName; return this; }

    public List<TagDto> getTags() { return tags; }
    public TaskResponseDto setTags(List<TagDto> tags) { this.tags = tags; return this; }
}
