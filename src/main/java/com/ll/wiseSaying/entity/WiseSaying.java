package com.ll.wiseSaying.entity;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class WiseSaying {

    private int id;
    private String content;
    private String author;
    private LocalDateTime createDate;

    public LocalDateTime getCreateDate() {
        return createDate;
    }

    public void setCreateDate(LocalDateTime createDate) {
        this.createDate = createDate;
    }

    public LocalDateTime getModifyDate() {
        return modifyDate;
    }

    public void setModifyDate(LocalDateTime modifyDate) {
        this.modifyDate = modifyDate;
    }

    private LocalDateTime modifyDate;

    @Override
    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd H:mm:ss");
        return String.format("%d / %s / %s / %s / %s",
                id, author, content, createDate.format(formatter), modifyDate.format(formatter));
    }

    public String toJson(){
        DateTimeFormatter formatter =DateTimeFormatter.ofPattern("yyyy-MM-dd H:mm:ss");
        return """
                {
                    "id" : %d,
                    "content" : "%s",
                    "author": "%s",
                    "createDate": "%s",
                    "modifyDate": "%s"
                }
                """.formatted(id, content,author, createDate.format(formatter), modifyDate.format(formatter));

    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public WiseSaying(int id, String content, String author) {
        this.id = id;
        this.content = content;
        this.author = author;
    }

    public WiseSaying(int id, String content, String author, LocalDateTime createDate, LocalDateTime modifyDate) {
        this.id = id;
        this.content = content;
        this.author = author;
        this.createDate = createDate;
        this.modifyDate = modifyDate;
    }
}
