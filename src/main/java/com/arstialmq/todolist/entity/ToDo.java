package com.arstialmq.todolist.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Size;

import java.util.UUID;

@Entity
public class ToDoList {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private Long id;

    @Size(min = 3, max = 50)
    private String tittle;

    @Size(max = 255)
    private String description;

    @Embedded
    private Time time;

    public ToDoList(Long id, String tittle, String description, String createAt, String updateAt) {
        this.id = id;
        this.tittle = tittle;
        this.description = description;
    }

    public ToDoList() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTittle() {
        return tittle;
    }

    public void setTittle(String tittle) {
        this.tittle = tittle;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

}
