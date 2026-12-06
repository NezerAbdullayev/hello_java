package com.javaLearn1.model;

public class A extends B {
    public int aVeraible;
    public int aVeraible2;


    public A() {
        System.out.println("A constructor");
    }

    public A(int aVeraible, int aVeraible2) {
        super();
        this.aVeraible = aVeraible;
        this.aVeraible2 = aVeraible2;
    }

    public void AMethod() {
        System.out.println("A method");
        super.bMethod();
    }
}
