package org.example.domain.wiseSaying.entity;

//import lombok.Getter;
//import lombok.Setter;
//
//@Getter
//@Setter
public class WiseSaying {
    private int id;
    private String content;
    private String author;

    /* 생성자 */
    public WiseSaying(int id, String content, String author) {
        this.id = id;
        this.content = content;
        this.author = author;
    }

    /* get, set */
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
}
