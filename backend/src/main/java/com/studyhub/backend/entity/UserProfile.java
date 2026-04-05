package com.studyhub.backend.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

import java.util.UUID;

@Entity
@Table(name = "user_profile", schema = "project")
public class UserProfile {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id")
    private UUID id;

    @Column(name = "bio")
    private String bio;

    @Column(name = "avatar_url")
    private String avatarUrl;

    @Column(name = "university")
    private String university;

    @Column(name = "year")
    private Integer year;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", referencedColumnName = "id", nullable = false, unique = true)
    private User user;

    // Getters and Setters (with fluent style)
    public UUID getId() {
        return id;
    }

    public UserProfile setId(UUID id) {
        this.id = id;
        return this;
    }

    public String getBio() {
        return bio;
    }

    public UserProfile setBio(String bio) {
        this.bio = bio;
        return this;
    }

    public String getAvatarUrl() {
        return avatarUrl;
    }

    public UserProfile setAvatarUrl(String avatarUrl) {
        this.avatarUrl = avatarUrl;
        return this;
    }

    public String getUniversity() {
        return university;
    }

    public UserProfile setUniversity(String university) {
        this.university = university;
        return this;
    }

    public Integer getYear() {
        return year;
    }

    public UserProfile setYear(Integer year) {
        this.year = year;
        return this;
    }

    public User getUser() {
        return user;
    }

    public UserProfile setUser(User user) {
        this.user = user;
        return this;
    }
}
