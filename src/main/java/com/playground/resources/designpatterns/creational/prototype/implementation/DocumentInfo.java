package com.playground.resources.designpatterns.creational.prototype.implementation;

public class DocumentInfo {

    private String title;
    private String author;
    private String content;

    public DocumentInfo(String title, String author, String content) {
        this.title = title;
        this.author = author;
        this.content = content;
    }

    public DocumentInfo(DocumentInfo other) {
        this.title = other.title;
        this.author = other.author;
        this.content = other.content;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public void print() {
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Content: " + content);
    }
}