package com.javaLearn1.model;

public class StaticMain {
    public static void main(String[] args) {
//        StaticVeriable staticVeriable = new StaticVeriable();
//
//        String user = StaticVeriable.userId;
//        System.out.println(user + " userId");
//
//
//        StaticMethodTest.staticMethodTest();
//
//        StaticOOP staticOOP = new StaticOOP();
//        staticOOP.name = "Nazar";
//        StaticOOP.email = "@nazaer";
//        System.out.println(staticOOP.name);
//        System.out.println(StaticOOP.email);
//
//        StaticOOP staticOOP2 = new StaticOOP();
//        System.out.println(staticOOP2.name);
//        System.out.println(staticOOP2.email);

//        extends
//        DogeT dogeT = new DogeT();
//        dogeT.setAge(2);
//        System.out.println(dogeT.getAge() + " new");
//        System.out.println(dogeT.getSort());
//        ProtectedClass protectedClass = new ProtectedClass();
//        protectedClass.protectedMethod();

        //constractor chain
//        A>B>C   evvelce koke gedecekdir C Constractoru calisacaq daha sonra B daha sonra c olacadir
//         C => Super clas adlanir burada
        A constractorA = new A(5, 10);
        constractorA.AMethod();
        constractorA.bMethod();
    }
}
