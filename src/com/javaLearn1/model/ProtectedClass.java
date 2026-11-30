package com.javaLearn1.model;

public class ProtectedClass extends PersonT {
    public void protectedMethod() {
        name = "protectedMethod new name ";
        System.out.println(name);
    }
}
