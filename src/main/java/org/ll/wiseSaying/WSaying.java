package org.ll.wiseSaying;

public class WSaying {
    private int id;
    private String  author;
    private String content;

    public WSaying(int id,String author,String content){
        this.id=id;
        this.content=content;
        this.author=author;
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

    public void setAuthor(String author) {
        this.author = author;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String toJson() {
        return "{"
                + "\"id\":" + id + ","
                + "\"content\":\"" + content + "\","
                + "\"author\":\"" + author + "\""
                + "}\n";
    }


}
