package com.studyhub.backend.service.dto;

// Request DTO = what backend receives
public class UpdateUserProfileDto {
    private String bio;
    private String avatarUrl;
    private String university;
    private Integer year;

    public String getBio() { return bio; }
    public UpdateUserProfileDto setBio(String bio) { this.bio = bio; return this; }

    public String getAvatarUrl() { return avatarUrl; }
    public UpdateUserProfileDto setAvatarUrl(String avatarUrl) { this.avatarUrl = avatarUrl; return this; }

    public String getUniversity() { return university; }
    public UpdateUserProfileDto setUniversity(String university) { this.university = university; return this; }

    public Integer getYear() { return year; }
    public UpdateUserProfileDto setYear(Integer year) { this.year = year; return this; }
}
