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

    public CreateTaskDto() {
    }

    public CreateTaskDto(String title, String description, LocalDateTime deadline, int priority, UUID subjectId, List<String> tagNames) {
        this.title = title;
        this.description = description;
        this.deadline = deadline;
        this.priority = priority;
        this.subjectId = subjectId;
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

    public int getPriority() {
        return priority;
    }

    public void setPriority(int priority) {
        this.priority = priority;
    }

    public UUID getSubjectId() {
        return subjectId;
    }

    public void setSubjectId(UUID subjectId) {
        this.subjectId = subjectId;
    }

    public List<String> getTagNames() {
        return tagNames;
    }

    public void setTagNames(List<String> tagNames) {
        this.tagNames = tagNames;
    }
}
