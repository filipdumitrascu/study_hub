package com.studyhub.backend.service.dto;

import java.time.LocalDateTime;
import java.util.List;

// Request DTO = what backend receives
public class UpdateTaskDto {
    private String title;
    private String description;
    private LocalDateTime deadline;
    private Boolean completed;
    private Integer priority;
    private List<String> tagNames;

    public String getTitle() { return title; }
    public UpdateTaskDto setTitle(String title) { this.title = title; return this; }

    public String getDescription() { return description; }
    public UpdateTaskDto setDescription(String description) { this.description = description; return this; }

    public LocalDateTime getDeadline() { return deadline; }
    public UpdateTaskDto setDeadline(LocalDateTime deadline) { this.deadline = deadline; return this; }

    public Boolean getCompleted() { return completed; }
    public UpdateTaskDto setCompleted(Boolean completed) { this.completed = completed; return this; }

    public Integer getPriority() { return priority; }
    public UpdateTaskDto setPriority(Integer priority) { this.priority = priority; return this; }

    public List<String> getTagNames() { return tagNames; }
    public UpdateTaskDto setTagNames(List<String> tagNames) { this.tagNames = tagNames; return this; }
}
