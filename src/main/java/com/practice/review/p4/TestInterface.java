package com.practice.review.p4;

import java.util.ArrayList;
public class TestInterface {
    public static void main(String[] args) {
        ArrayList<Calculator> computer = new ArrayList<>();

        Multiplication m1 = new Multiplication();
        Addition a1 = new Addition();

        computer.add(a1);
        computer.add(m1);

        for (Calculator c : computer) {
            System.out.println(c.compute(10, 20));
        }
    }
}
