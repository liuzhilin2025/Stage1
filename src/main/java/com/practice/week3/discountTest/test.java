package com.practice.week3.discountTest;

public class test {
    public static void main(String[] args) {
        Discount N = new NoDiscount();
        Discount F = new FullReductionDiscount();
        Discount P = new PercentageDiscount();

        System.out.println("原价：" + 150.0 + "元");
        System.out.println("无折扣 ->" + N.apply(150));
        System.out.println("八折 -> " + P.apply(150));
        System.out.println("满100减20 -> " + F.apply(150));
    }
}
