package com.studyhub.backend.service.dto;

import java.util.UUID;

// Request DTO = what backend receives
public class TagDto {
    private UUID id;
    private String name;
    private String color;

    public UUID getId() { return id; }
    public TagDto setId(UUID id) { this.id = id; return this; }

    public String getName() { return name; }
    public TagDto setName(String name) { this.name = name; return this; }

    public String getColor() { return color; }
    public TagDto setColor(String color) { this.color = color; return this; }
}
