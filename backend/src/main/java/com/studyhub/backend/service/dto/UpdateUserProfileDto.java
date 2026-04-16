package com.studyhub.backend.service.dto;

// Request DTO = what backend receives
public class UpdateUserProfileDto {
    private String bio;
    private String avatarUrl;
    private String university;
    private Integer year;

    public UpdateUserProfileDto() {
    }

    public UpdateUserProfileDto(String bio, String avatarUrl, String university, Integer year) {
        this.bio = bio;
        this.avatarUrl = avatarUrl;
        this.university = university;
        this.year = year;
    }

    public String getBio() {
        return bio;
    }

    public void setBio(String bio) {
        this.bio = bio;
    }

    public String getAvatarUrl() {
        return avatarUrl;
    }

    public void setAvatarUrl(String avatarUrl) {
        this.avatarUrl = avatarUrl;
    }

    public String getUniversity() {
        return university;
    }

    public void setUniversity(String university) {
        this.university = university;
    }

    public Integer getYear() {
        return year;
    }

    public void setYear(Integer year) {
        this.year = year;
    }
}
