package com.example.libraryapi.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;

@Entity
@Table(name = "books")
public class Book {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @NotBlank(message = "Title is required")
    private String title;
    @NotBlank(message = "Author is required")
    private String author;
    private Integer yearBook;
    private String description;
    // Конструктор по умолчанию (обязателен для JPA)
    public Book() {
    }
    // Конструктор с параметрами
    public Book(String title, String author, Integer yearBook) {
        this.title = title;
        this.author = author;
        this.yearBook = yearBook;
    }
    // Getters и Setters
    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public String getTitle() {
        return title;
    }
    public void setTitle(String title) {
        this.title = title;
    }
    public String getAuthor() {
        return author;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setAuthor(String author) {
        this.author = author;
    }
    public Integer getYearBook() {
        return yearBook;
    }
    public void setYearBook(Integer yearBook) {
        this.yearBook = yearBook;
    }
}