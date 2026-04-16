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

    public TaskResponseDto() {
    }

    public TaskResponseDto(UUID id, String title, String description, LocalDateTime deadline, boolean completed, int priority, LocalDateTime createdAt, UUID subjectId, String subjectName, List<TagDto> tags) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.deadline = deadline;
        this.completed = completed;
        this.priority = priority;
        this.createdAt = createdAt;
        this.subjectId = subjectId;
        this.subjectName = subjectName;
        this.tags = tags;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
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

    public boolean isCompleted() {
        return completed;
    }

    public void setCompleted(boolean completed) {
        this.completed = completed;
    }

    public int getPriority() {
        return priority;
    }

    public void setPriority(int priority) {
        this.priority = priority;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public UUID getSubjectId() {
        return subjectId;
    }

    public void setSubjectId(UUID subjectId) {
        this.subjectId = subjectId;
    }

    public String getSubjectName() {
        return subjectName;
    }

    public void setSubjectName(String subjectName) {
        this.subjectName = subjectName;
    }

    public List<TagDto> getTags() {
        return tags;
    }

    public void setTags(List<TagDto> tags) {
        this.tags = tags;
    }
}
