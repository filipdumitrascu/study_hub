package com.studyhub.backend.service.dto;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

// Request DTO = what backend receives
public class CreateTaskDto {
    private String title;
    private String description;
    private LocalDateTime deadline;
    private int priority;
    private UUID subjectId;
    private List<String> tagNames;

    public String getTitle() { return title; }
    public CreateTaskDto setTitle(String title) { this.title = title; return this; }

    public String getDescription() { return description; }
    public CreateTaskDto setDescription(String description) { this.description = description; return this; }

    public LocalDateTime getDeadline() { return deadline; }
    public CreateTaskDto setDeadline(LocalDateTime deadline) { this.deadline = deadline; return this; }

    public int getPriority() { return priority; }
    public CreateTaskDto setPriority(int priority) { this.priority = priority; return this; }

    public UUID getSubjectId() { return subjectId; }
    public CreateTaskDto setSubjectId(UUID subjectId) { this.subjectId = subjectId; return this; }

    public List<String> getTagNames() { return tagNames; }
    public CreateTaskDto setTagNames(List<String> tagNames) { this.tagNames = tagNames; return this; }
}
