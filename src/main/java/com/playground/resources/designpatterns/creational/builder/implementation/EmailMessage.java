package com.playground.resources.designpatterns.creational.builder.implementation;

public final class EmailMessage {

    private String to = "";
    private String subject = "";
    private String body = "";
    private boolean isHtml;

    public void setTo(String to) {
        this.to = to;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    public void setBody(String body) {
        this.body = body;
    }

    public void setHtml(boolean html) {
        this.isHtml = html;
    }

    public void send() {
        System.out.println("=== SEND ===");
        System.out.println("To:      " + to);
        System.out.println("Subject: " + subject);
        System.out.println("Body:    " + body);
        System.out.println("IsHtml:  " + isHtml);
        System.out.println("========================\n");
    }
}