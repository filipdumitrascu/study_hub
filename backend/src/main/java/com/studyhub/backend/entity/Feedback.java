package com.studyhub.backend.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "feedback", schema = "project")
public class Feedback {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id")
    private UUID id;

    @Column(name = "rating", nullable = false)
    private int rating;

    @Column(name = "category", nullable = false)
    private String category;

    @Column(name = "anonymous", nullable = false)
    private boolean anonymous = false;

    @Column(name = "message")
    private String message;

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt = LocalDateTime.now();

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    // Getters and Setters (with fluent style)
    public UUID getId() {
        return id;
    }

    public Feedback setId(UUID id) {
        this.id = id;
        return this;
    }

    public int getRating() {
        return rating;
    }

    public Feedback setRating(int rating) {
        this.rating = rating;
        return this;
    }

    public String getCategory() {
        return category;
    }

    public Feedback setCategory(String category) {
        this.category = category;
        return this;
    }

    public boolean isAnonymous() {
        return anonymous;
    }

    public Feedback setAnonymous(boolean anonymous) {
        this.anonymous = anonymous;
        return this;
    }

    public String getMessage() {
        return message;
    }

    public Feedback setMessage(String message) {
        this.message = message;
        return this;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public Feedback setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public User getUser() {
        return user;
    }

    public Feedback setUser(User user) {
        this.user = user;
        return this;
    }
}
