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

    public UUID getId() { return id; }
    public FeedbackResponseDto setId(UUID id) { this.id = id; return this; }

    public int getRating() { return rating; }
    public FeedbackResponseDto setRating(int rating) { this.rating = rating; return this; }

    public String getCategory() { return category; }
    public FeedbackResponseDto setCategory(String category) { this.category = category; return this; }

    public boolean isAnonymous() { return anonymous; }
    public FeedbackResponseDto setAnonymous(boolean anonymous) { this.anonymous = anonymous; return this; }

    public String getMessage() { return message; }
    public FeedbackResponseDto setMessage(String message) { this.message = message; return this; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public FeedbackResponseDto setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; return this; }

    public String getUsername() { return username; }
    public FeedbackResponseDto setUsername(String username) { this.username = username; return this; }
}
