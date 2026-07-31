package com.practice.week3.discountTest;

public class PercentageDiscount implements Discount{
    @Override
    public double apply(double originalPrice) {
        return originalPrice * 0.8;
    }
}
