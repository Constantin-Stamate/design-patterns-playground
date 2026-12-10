package com.playground.resources.designpatterns.creational.builder.implementation;

public abstract class EmailBuilder {

    protected EmailMessage email = new EmailMessage();

    public EmailMessage getEmail() {
        return email;
    }

    public abstract void buildTo();

    public abstract void buildSubject();

    public abstract void buildBody();
}