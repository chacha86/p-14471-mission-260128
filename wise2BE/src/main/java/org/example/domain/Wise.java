package org.example.domain;

public class Wise {
    private Long id;
    private String author;
    private String content;

    // Constructor
    public Wise(Long id, String author, String content) {
        this.id = id;
        this.author = author;
        this.content = content;
    }

    // Getters
    public String getAuthor() {
        return this.author;
    }

    public String getContent() {
        return this.content;
    }

    public Long getId() {
        return this.id;
    }

    // Setters
    public void setContent(String content) {
        this.content = content;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    @Override
    public String toString() {
        return id + " / " + author + " / " + content;
    }
}
