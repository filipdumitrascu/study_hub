package com.studyhub.backend.service.dto;

import java.util.UUID;

// Response DTO = what backend sends
public class UserProfileDto {
    private UUID id;
    private String bio;
    private String avatarUrl;
    private String university;
    private Integer year;
    private String username;
    private String email;

    public UserProfileDto() {
    }

    public UserProfileDto(UUID id, String bio, String avatarUrl, String university, Integer year, String username, String email) {
        this.id = id;
        this.bio = bio;
        this.avatarUrl = avatarUrl;
        this.university = university;
        this.year = year;
        this.username = username;
        this.email = email;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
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

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
