package com.javaLearn1.model;

public class StaticMethodTest {
    public int frontend = 26;
    public static String user = "Java";

    public String getName() {
        return user;
    }

    static String staticMethodTest() {
        System.out.println("staticMethodTest");
        return user;
    }

    public String getUserName() {
        System.out.println(frontend);
        return user;
    }


}
