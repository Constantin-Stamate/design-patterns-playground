package com.playground.resources.designpatterns.creational.builder.implementation;

public final class HtmlEmailBuilder extends EmailBuilder {

    @Override
    public void buildTo() {
        email.setTo("user@example.com");
    }

    @Override
    public void buildSubject() {
        email.setSubject("Hello (HTML)");
    }

    @Override
    public void buildBody() {
        email.setBody("<b>This is a simulated email (HTML)</b>");
        email.setHtml(true);
    }
}