package org.example;

public class Zap {
    private long id;
    private String text;


    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

    public Zap() {
    }

    public Zap(long id, String text) {
        this.id = id;
        this.text = text;
    }
}
