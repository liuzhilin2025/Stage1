package com.practice.week3.discountTest;

public class FullReductionDiscount implements Discount{
    @Override
    public double apply(double originalPrice) {
        double threshold = 100;
        double reduction = 20;
        if (originalPrice >= threshold) {
            return originalPrice - reduction;
        } else {
            return originalPrice;
        }
    }
}
