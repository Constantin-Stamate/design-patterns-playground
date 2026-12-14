package com.playground.resources.designpatterns.creational.prototype.implementation;

public class PrototypePatternDemo {

    public static void main(String[] args) {
        PDFReader original = new PDFReader();
        original.read();

        System.out.println("Original:");
        original.getDocumentInfo().print();

        System.out.println("\n--- Shallow Copy ---");

        PDFReader shallow = original.shallowCopy();

        original.getDocumentInfo().setAuthor("Changed Author");

        System.out.println("Shallow copy reflects change:");
        shallow.getDocumentInfo().print();

        System.out.println("\n--- Deep Copy ---");

        PDFReader deep = original.deepCopy();

        original.getDocumentInfo().setAuthor("Changed Again");

        System.out.println("Deep copy remains unchanged:");
        deep.getDocumentInfo().print();
    }
}