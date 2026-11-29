package com.javaLearn1.model;

public class StaticMain {
    public static void main(String[] args) {
        StaticVeriable staticVeriable = new StaticVeriable();

        String user = StaticVeriable.userId;
        System.out.println(user + " userId");


        StaticMethodTest.staticMethodTest();
    }
}
