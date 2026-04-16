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

    public UpdateTaskDto() {
    }

    public UpdateTaskDto(String title, String description, LocalDateTime deadline, Boolean completed, Integer priority, List<String> tagNames) {
        this.title = title;
        this.description = description;
        this.deadline = deadline;
        this.completed = completed;
        this.priority = priority;
        this.tagNames = tagNames;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public LocalDateTime getDeadline() {
        return deadline;
    }

    public void setDeadline(LocalDateTime deadline) {
        this.deadline = deadline;
    }

    public Boolean getCompleted() {
        return completed;
    }

    public void setCompleted(Boolean completed) {
        this.completed = completed;
    }

    public Integer getPriority() {
        return priority;
    }

    public void setPriority(Integer priority) {
        this.priority = priority;
    }

    public List<String> getTagNames() {
        return tagNames;
    }

    public void setTagNames(List<String> tagNames) {
        this.tagNames = tagNames;
    }
}
