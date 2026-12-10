package com.playground.resources.designpatterns.creational.builder.implementation;

public final class SimpleTextEmailBuilder extends EmailBuilder {

    @Override
    public void buildTo() {
        email.setTo("user@example.com");
    }

    @Override
    public void buildSubject() {
        email.setSubject("Hello");
    }

    @Override
    public void buildBody() {
        email.setBody("This is a simulated email (TEXT)");
        email.setHtml(false);
    }
}