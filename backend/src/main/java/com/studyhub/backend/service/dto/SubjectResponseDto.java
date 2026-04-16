package com.studyhub.backend.service.dto;

import java.time.LocalDateTime;
import java.util.UUID;

// Response DTO = what backend sends
public class SubjectResponseDto {
    private UUID id;
    private String name;
    private String description;
    private Integer semester;
    private LocalDateTime createdAt;
    private int taskCount;

    public SubjectResponseDto() {
    }

    public SubjectResponseDto(UUID id, String name, String description, Integer semester, LocalDateTime createdAt, int taskCount) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.semester = semester;
        this.createdAt = createdAt;
        this.taskCount = taskCount;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Integer getSemester() {
        return semester;
    }

    public void setSemester(Integer semester) {
        this.semester = semester;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public int getTaskCount() {
        return taskCount;
    }

    public void setTaskCount(int taskCount) {
        this.taskCount = taskCount;
    }
}
