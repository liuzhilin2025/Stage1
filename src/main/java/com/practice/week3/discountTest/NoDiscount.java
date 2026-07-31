package com.practice.week3.discountTest;

public class NoDiscount implements Discount{
    @Override
    public double apply(double originalPrice) {
        return originalPrice;
    }
}
