package com.codsoft.quoteapp;

public class Quote {
    private int id;
    private String text;
    private String author;
    private String date;
    private boolean isFavorite;

    public Quote() {
    }

    public Quote(int id, String text, String author, String date, boolean isFavorite) {
        this.id = id;
        this.text = text;
        this.author = author;
        this.date = date;
        this.isFavorite = isFavorite;
    }

    public Quote(String text, String author) {
        this.text = text;
        this.author = author;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public boolean isFavorite() {
        return isFavorite;
    }

    public void setFavorite(boolean favorite) {
        this.isFavorite = favorite;
    }
}
