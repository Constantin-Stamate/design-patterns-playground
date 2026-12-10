package com.playground.resources.designpatterns.creational.builder.implementation;

public final class EmailService {

    public void construct(EmailBuilder builder) {
        builder.buildTo();
        builder.buildSubject();
        builder.buildBody();
    }
}