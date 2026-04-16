package com.studyhub.backend.service.dto;

// Request DTO = what backend receives
public class CreateSubjectDto {
    private String name;
    private String description;
    private Integer semester;

    public CreateSubjectDto() {
    }

    public CreateSubjectDto(String name, String description, Integer semester) {
        this.name = name;
        this.description = description;
        this.semester = semester;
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
}
