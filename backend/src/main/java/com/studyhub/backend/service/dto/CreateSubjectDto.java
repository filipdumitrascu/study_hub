package com.studyhub.backend.service.dto;

// Request DTO = what backend receives
public class CreateSubjectDto {
    private String name;
    private String description;
    private Integer semester;

    public String getName() {
        return name;
    }

    public CreateSubjectDto setName(String name) {
        this.name = name;
        return this;
    }

    public String getDescription() {
        return description;
    }

    public CreateSubjectDto setDescription(String description) {
        this.description = description;
        return this;
    }

    public Integer getSemester() {
        return semester;
    }

    public CreateSubjectDto setSemester(Integer semester) {
        this.semester = semester;
        return this;
    }
}
