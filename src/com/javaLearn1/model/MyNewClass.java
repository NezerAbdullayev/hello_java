package com.javaLearn1.model;

public class MyNewClass {

    public static void main(String[] args) {
        Person person = new Person();
//    person.
//      person.getName();
//      System.out.println(person.getName());
//    Person person1=new Person("Nazar",25,"ewewe","dw");
        person.setName("Nazar");
        person.setAge(12);
        String name = person.getName();
        System.out.println(name);

    }


}
