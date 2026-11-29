package com.javaLearn1.model;

public class StaticVeriable {
    //    veriable case
    private String name;
    public String email;
    public static String userId = "nezer_1231";
    private static String userName = "nezer_1231";

    //    methods
    public String name() {
        return name;
    }

    public void name(String name) {
        this.name = name;
    }

    public void email(String email) {
        this.email = email;
    }

    public String getEmail() {
        return email;
    }
}
