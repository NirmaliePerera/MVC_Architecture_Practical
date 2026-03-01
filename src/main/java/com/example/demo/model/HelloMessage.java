package com.example.demo.model;

public class HelloMessage {

    private String title;
    private String content;

    public HelloMessage(String title, String content) {
        this.title = title;
        this.content = content;
    }

    public String getTitle() {
        return title;
    }

    public String getContent() {
        return content;
    }
}
