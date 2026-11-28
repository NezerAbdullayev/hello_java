package com.javaLearn1.model;

import java.util.Random;

public class RandomMethod {
    public static void main(String[] args) {
        Random randomEl = new Random();
        boolean randomB = randomEl.nextBoolean();
        System.out.println(randomB);
        int randomI = randomEl.nextInt(100);

        System.out.println(randomI);
    }
}
