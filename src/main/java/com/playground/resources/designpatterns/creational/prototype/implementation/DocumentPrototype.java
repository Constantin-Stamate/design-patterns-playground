package com.playground.resources.designpatterns.creational.prototype.implementation;

public interface DocumentPrototype {

    DocumentPrototype shallowCopy();

    DocumentPrototype deepCopy();
}