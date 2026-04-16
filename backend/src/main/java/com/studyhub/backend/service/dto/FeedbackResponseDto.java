package com.studyhub.backend.service.dto;

import java.time.LocalDateTime;
import java.util.UUID;

// Response DTO = what backend sends
public class FeedbackResponseDto {
    private UUID id;
    private int rating;
    private String category;
    private boolean anonymous;
    private String message;
    private LocalDateTime createdAt;
    private String username;

    public FeedbackResponseDto() {
    }

    public FeedbackResponseDto(UUID id, int rating, String category, boolean anonymous, String message, LocalDateTime createdAt, String username) {
        this.id = id;
        this.rating = rating;
        this.category = category;
        this.anonymous = anonymous;
        this.message = message;
        this.createdAt = createdAt;
        this.username = username;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public int getRating() {
        return rating;
    }

    public void setRating(int rating) {
        this.rating = rating;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public boolean isAnonymous() {
        return anonymous;
    }

    public void setAnonymous(boolean anonymous) {
        this.anonymous = anonymous;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }
}
