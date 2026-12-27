package com.example.twitterapp.dto;

public class TweetDto {
    private String text;
    private String createdAt;

    public TweetDto(String text, String createdAt) {
        this.text = text;
        this.createdAt = createdAt;
    }

    public String getText() {
        return text;
    }

    public String getCreatedAt() {
        return createdAt;
    }
}