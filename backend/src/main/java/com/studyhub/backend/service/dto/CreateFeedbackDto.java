package com.studyhub.backend.service.dto;

// Request DTO = what backend receives
public class CreateFeedbackDto {
    private int rating;
    private String category;
    private boolean anonymous;
    private String message;

    public CreateFeedbackDto() {
    }

    public CreateFeedbackDto(int rating, String category, boolean anonymous, String message) {
        this.rating = rating;
        this.category = category;
        this.anonymous = anonymous;
        this.message = message;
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
}
