package org.example.famousSaying.entity;

import java.util.LinkedHashMap;
import java.util.Map;

public class FamousSaying {
    private int id;
    private String content;
    private String author;

    public FamousSaying(int id, String content, String author) {
        this.id = id;
        this.content = content;
        this.author = author;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getId() {
        return id;
    }

    public String getAuthor() {
        return author;
    }

    public String getContent() {
        return content;
    }

    public void update(String content, String author) {
        this.content = content;
        this.author = author;
    }

    public boolean isNew() {
        return this.id == 0;
    }

    public Map<String, Object> toMap() {
        Map<String, Object> map = new LinkedHashMap<>();
        map.put("id", id);
        map.put("content", content);
        map.put("author", author);
        return map;
    }

    public static FamousSaying fromMap(Map<String, Object> map) {
        int id = (int) map.get("id");
        String content = map.get("content").toString();
        String author = map.get("author").toString();

        return new FamousSaying(id, content, author);
    }
}
