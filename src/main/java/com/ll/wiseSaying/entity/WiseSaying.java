package com.ll.wiseSaying.entity;

public class WiseSaying {

    private int id;
    private String content;
    private String author;

    @Override
    public String toString() {
        return id+" / "+author+" / "+content;
    }

    public String toJson(){
        return "{\"id\":"+id+", \"content\" : \""+content+"\", \"author\" : \""+author+"\"}";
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
}
