package com.playground.resources.designpatterns.creational.prototype.implementation;

import java.time.Instant;

public class PDFReader implements DocumentPrototype, Cloneable {

    private DocumentInfo documentInfo;
    private Instant readDate;

    public PDFReader() {
        documentInfo = new DocumentInfo("EMPTY", "N/A", "N/A");
    }

    public DocumentInfo getDocumentInfo() {
        return documentInfo;
    }

    public void setDocumentInfo(DocumentInfo documentInfo) {
        this.documentInfo = documentInfo;
    }

    public Instant getReadDate() {
        return readDate;
    }

    public void setReadDate(Instant readDate) {
        this.readDate = readDate;
    }

    public void read() {
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return;
        }

        readDate = Instant.now();
        documentInfo = new DocumentInfo("NEW_PDF", "A1", "C1");
    }

    @Override
    public PDFReader shallowCopy() {
        try {
            return (PDFReader) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new IllegalStateException("Cloning failed.", e);
        }
    }

    @Override
    public PDFReader deepCopy() {
        PDFReader copy = shallowCopy();
        copy.documentInfo = new DocumentInfo(documentInfo);
        return copy;
    }
}