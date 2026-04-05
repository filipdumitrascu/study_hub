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

    public UUID getId() { return id; }
    public UserProfileDto setId(UUID id) { this.id = id; return this; }

    public String getBio() { return bio; }
    public UserProfileDto setBio(String bio) { this.bio = bio; return this; }

    public String getAvatarUrl() { return avatarUrl; }
    public UserProfileDto setAvatarUrl(String avatarUrl) { this.avatarUrl = avatarUrl; return this; }

    public String getUniversity() { return university; }
    public UserProfileDto setUniversity(String university) { this.university = university; return this; }

    public Integer getYear() { return year; }
    public UserProfileDto setYear(Integer year) { this.year = year; return this; }

    public String getUsername() { return username; }
    public UserProfileDto setUsername(String username) { this.username = username; return this; }

    public String getEmail() { return email; }
    public UserProfileDto setEmail(String email) { this.email = email; return this; }
}
