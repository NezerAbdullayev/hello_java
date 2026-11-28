package com.javaLearn1.model;

public class Person {
    private String name;
    private int age;
    private String address;
    private String email;

    public Person() {}

//    public Person(String name, int age, String address, String email) {
//        this.name = name;
//        this.age = age;
//        this.address = address;
//        this.email = email;
//    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }
    public void setAge(int age) {
        if(age>=18){
            this.age=age;
        }
        else{
            System.out.println("Age is less than 18");
        }
    }
}
