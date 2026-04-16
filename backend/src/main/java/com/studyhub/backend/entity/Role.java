package com.studyhub.backend.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "roles", schema = "project")
@SequenceGenerator(name = "roles_seq", sequenceName = "project.roles_seq", allocationSize = 1)
public class Role {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "roles_seq")
    @Column(name = "id")
    private Integer id;

    @Column(name = "name")
    private String name;

    public Role() {
    }

    public Role(Integer id, String name) {
        this.id = id;
        this.name = name;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
