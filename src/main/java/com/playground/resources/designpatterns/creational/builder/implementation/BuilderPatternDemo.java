package com.playground.resources.designpatterns.creational.builder.implementation;

public class BuilderPatternDemo {

    public static void main(String[] args) {
        EmailService director = new EmailService();

        EmailBuilder firstBuilder = new SimpleTextEmailBuilder();
        director.construct(firstBuilder);
        firstBuilder.getEmail().send();

        EmailBuilder secondBuilder = new HtmlEmailBuilder();
        director.construct(secondBuilder);
        secondBuilder.getEmail().send();
    }
}