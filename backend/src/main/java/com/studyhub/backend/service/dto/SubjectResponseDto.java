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

    public UUID getId() {
        return id;
    }

    public SubjectResponseDto setId(UUID id) {
        this.id = id;
        return this;
    }

    public String getName() {
        return name;
    }

    public SubjectResponseDto setName(String name) {
        this.name = name;
        return this;
    }

    public String getDescription() {
        return description;
    }

    public SubjectResponseDto setDescription(String description) {
        this.description = description;
        return this;
    }

    public Integer getSemester() {
        return semester;
    }

    public SubjectResponseDto setSemester(Integer semester) {
        this.semester = semester;
        return this;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public SubjectResponseDto setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public int getTaskCount() {
        return taskCount;
    }

    public SubjectResponseDto setTaskCount(int taskCount) {
        this.taskCount = taskCount;
        return this;
    }
}
