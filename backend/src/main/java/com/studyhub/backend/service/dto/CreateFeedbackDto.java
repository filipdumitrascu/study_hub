package com.studyhub.backend.service.dto;

import java.time.LocalDateTime;
import java.util.UUID;

// Request DTO = what backend receives
public class CreateFeedbackDto {
    private int rating;
    private String category;
    private boolean anonymous;
    private String message;

    public int getRating() { return rating; }
    public CreateFeedbackDto setRating(int rating) { this.rating = rating; return this; }

    public String getCategory() { return category; }
    public CreateFeedbackDto setCategory(String category) { this.category = category; return this; }

    public boolean isAnonymous() { return anonymous; }
    public CreateFeedbackDto setAnonymous(boolean anonymous) { this.anonymous = anonymous; return this; }

    public String getMessage() { return message; }
    public CreateFeedbackDto setMessage(String message) { this.message = message; return this; }
}
