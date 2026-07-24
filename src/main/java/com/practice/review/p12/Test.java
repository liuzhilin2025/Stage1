package com.practice.review.p12;

import java.util.ArrayList;

public class Test {
    public static void main(String[] args) {
        ArrayList<Payable> fees = new ArrayList<>();
        SUV s = new SUV("SUV");
        Car c = new Car("Car");
        Motorcycle m = new Motorcycle("Motorcycle");

        fees.add(s);
        fees.add(c);
        fees.add(m);

        for (Payable p : fees) {
            System.out.println(p.getName() + " 每小时收费：" + p.calculateFee(3) + "元。");
        }
    }
}
