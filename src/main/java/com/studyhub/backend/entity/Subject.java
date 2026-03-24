package com.studyhub.backend.entity;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "subject", schema = "project")
public class Subject {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id")
    private UUID id;

    @Column(name = "name", nullable = false)
    private String name;

    @Column(name = "description")
    private String description;

    @Column(name = "semester")
    private Integer semester;

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt = LocalDateTime.now();

    @ManyToMany(mappedBy = "subjects", fetch = FetchType.LAZY)
    private List<User> users = new ArrayList<>();

    @OneToMany(mappedBy = "subject", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private List<Task> tasks = new ArrayList<>();

    // --- Getters and Setters (fluent style) ---

    public UUID getId() {
        return id;
    }

    public Subject setId(UUID id) {
        this.id = id;
        return this;
    }

    public String getName() {
        return name;
    }

    public Subject setName(String name) {
        this.name = name;
        return this;
    }

    public String getDescription() {
        return description;
    }

    public Subject setDescription(String description) {
        this.description = description;
        return this;
    }

    public Integer getSemester() {
        return semester;
    }

    public Subject setSemester(Integer semester) {
        this.semester = semester;
        return this;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public Subject setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public List<User> getUsers() {
        return users;
    }

    public Subject setUsers(List<User> users) {
        this.users = users;
        return this;
    }

    public List<Task> getTasks() {
        return tasks;
    }

    public Subject setTasks(List<Task> tasks) {
        this.tasks = tasks;
        return this;
    }
}
